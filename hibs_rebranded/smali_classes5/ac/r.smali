.class public interface abstract annotation Lac/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation build Lac/d0;
    level = .enum Lac/d0$a;->b:Lac/d0$a;
.end annotation

.annotation build Lac/h0;
    version = "1.3"
.end annotation

.annotation runtime Lbc/c;
.end annotation

.annotation runtime Lbc/e;
    value = .enum Lbc/a;->b:Lbc/a;
.end annotation

.annotation runtime Lbc/f;
    allowedTargets = {
        .enum Lbc/b;->a:Lbc/b;,
        .enum Lbc/b;->b:Lbc/b;,
        .enum Lbc/b;->d:Lbc/b;,
        .enum Lbc/b;->e:Lbc/b;,
        .enum Lbc/b;->f:Lbc/b;,
        .enum Lbc/b;->g:Lbc/b;,
        .enum Lbc/b;->h:Lbc/b;,
        .enum Lbc/b;->i:Lbc/b;,
        .enum Lbc/b;->j:Lbc/b;,
        .enum Lbc/b;->k:Lbc/b;,
        .enum Lbc/b;->o:Lbc/b;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->FIELD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->PARAMETER:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->LOCAL_VARIABLE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation
