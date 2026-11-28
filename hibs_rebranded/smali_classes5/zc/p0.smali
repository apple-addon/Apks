.class public interface abstract annotation Lzc/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation build Lac/h0;
    version = "1.6"
.end annotation

.annotation runtime Lbc/e;
    value = .enum Lbc/a;->b:Lbc/a;
.end annotation

.annotation runtime Lbc/f;
    allowedTargets = {
        .enum Lbc/b;->a:Lbc/b;
    }
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lzc/p0;
        b = {}
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract b()[Ljava/lang/String;
    .annotation build Lxc/h;
        name = "b"
    .end annotation
.end method
