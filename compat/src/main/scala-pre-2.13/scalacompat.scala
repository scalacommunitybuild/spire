package spire.scalacompat

import scala.annotation.unchecked.uncheckedOverride

trait ScalaOrderingWrapperCompat[A] extends scala.math.Ordering[A] {
  @uncheckedOverride def min[U <: A](x:U, y:U): U = if (lt(x, y)) x else y
  @uncheckedOverride def max[U <: A](x:U, y:U): U = if (gt(x, y)) x else y
}

trait BuilderCompat[-A, +To] extends scala.collection.mutable.Builder[A, To] {
  def addOne(elem: A): this.type
  def +=(elem: A): this.type = addOne(elem)
}

trait IterableLikeCompat[A, Repr] extends spire.scalacompat.IterableLike[A, Repr]
