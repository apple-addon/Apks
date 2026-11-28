.class public interface abstract annotation LQa/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LQa/c;
        extensions = {}
        externalDocs = .subannotation LQa/a;
        .end subannotation
        info = .subannotation LVa/b;
        .end subannotation
        security = {}
        servers = {}
        tags = {}
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Inherited;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->PACKAGE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract extensions()[LTa/a;
.end method

.method public abstract externalDocs()LQa/a;
.end method

.method public abstract info()LVa/b;
.end method

.method public abstract security()[Lab/d;
.end method

.method public abstract servers()[Lbb/a;
.end method

.method public abstract tags()[Lcb/a;
.end method
