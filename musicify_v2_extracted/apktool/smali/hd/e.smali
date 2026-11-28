.class public interface abstract annotation Lhd/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lhd/e;
        creatorVisibility = .enum Lhd/e$b;->DEFAULT:Lhd/e$b;
        fieldVisibility = .enum Lhd/e$b;->DEFAULT:Lhd/e$b;
        getterVisibility = .enum Lhd/e$b;->DEFAULT:Lhd/e$b;
        isGetterVisibility = .enum Lhd/e$b;->DEFAULT:Lhd/e$b;
        setterVisibility = .enum Lhd/e$b;->DEFAULT:Lhd/e$b;
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhd/e$b;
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


# virtual methods
.method public abstract creatorVisibility()Lhd/e$b;
.end method

.method public abstract fieldVisibility()Lhd/e$b;
.end method

.method public abstract getterVisibility()Lhd/e$b;
.end method

.method public abstract isGetterVisibility()Lhd/e$b;
.end method

.method public abstract setterVisibility()Lhd/e$b;
.end method
