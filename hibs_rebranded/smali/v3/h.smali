.class public interface abstract annotation Lv3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lv3/h;
        creatorVisibility = .enum Lv3/h$c;->f:Lv3/h$c;
        fieldVisibility = .enum Lv3/h$c;->f:Lv3/h$c;
        getterVisibility = .enum Lv3/h$c;->f:Lv3/h$c;
        isGetterVisibility = .enum Lv3/h$c;->f:Lv3/h$c;
        setterVisibility = .enum Lv3/h$c;->f:Lv3/h$c;
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv3/h$b;,
        Lv3/h$c;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lv3/a;
.end annotation


# virtual methods
.method public abstract creatorVisibility()Lv3/h$c;
.end method

.method public abstract fieldVisibility()Lv3/h$c;
.end method

.method public abstract getterVisibility()Lv3/h$c;
.end method

.method public abstract isGetterVisibility()Lv3/h$c;
.end method

.method public abstract setterVisibility()Lv3/h$c;
.end method
