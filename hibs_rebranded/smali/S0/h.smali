.class public interface abstract annotation LS0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lbc/e;
    value = .enum Lbc/a;->b:Lbc/a;
.end annotation

.annotation runtime Lbc/f;
    allowedTargets = {}
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LS0/h;
        enums = .enum LS0/h$a;->c:LS0/h$a;
        uuid = .enum LS0/h$a;->c:LS0/h$a;
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS0/h$a;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {}
.end annotation


# virtual methods
.method public abstract enums()LS0/h$a;
.end method

.method public abstract uuid()LS0/h$a;
.end method
