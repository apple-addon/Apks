.class public interface abstract annotation Lf/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lbc/c;
.end annotation

.annotation runtime Lbc/e;
    value = .enum Lbc/a;->b:Lbc/a;
.end annotation

.annotation runtime Lbc/f;
    allowedTargets = {
        .enum Lbc/b;->i:Lbc/b;,
        .enum Lbc/b;->j:Lbc/b;,
        .enum Lbc/b;->k:Lbc/b;,
        .enum Lbc/b;->b:Lbc/b;,
        .enum Lbc/b;->a:Lbc/b;,
        .enum Lbc/b;->h:Lbc/b;
    }
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lf/p;
        message = ""
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract api()I
.end method

.method public abstract message()Ljava/lang/String;
.end method
