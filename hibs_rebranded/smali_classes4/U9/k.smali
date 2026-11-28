.class public interface abstract annotation LU9/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LU9/k;
        distanceType = .enum LU9/z;->a:LU9/z;
        flags = .subannotation LU9/j;
        .end subannotation
        indexingSearchCount = 0x0L
        neighborsPerNode = 0x0L
        reparationBacklinkProbability = 1.0f
        vectorCacheHintSizeKB = 0x0L
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->FIELD:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract dimensions()J
.end method

.method public abstract distanceType()LU9/z;
.end method

.method public abstract flags()LU9/j;
.end method

.method public abstract indexingSearchCount()J
.end method

.method public abstract neighborsPerNode()J
.end method

.method public abstract reparationBacklinkProbability()F
.end method

.method public abstract vectorCacheHintSizeKB()J
.end method
