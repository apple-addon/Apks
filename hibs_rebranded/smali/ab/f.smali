.class public interface abstract annotation Lab/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lab/f;
        bearerFormat = ""
        description = ""
        extensions = {}
        flows = .subannotation Lab/b;
        .end subannotation
        in = .enum LSa/d;->b:LSa/d;
        name = ""
        openIdConnectUrl = ""
        scheme = ""
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Inherited;
.end annotation

.annotation runtime Ljava/lang/annotation/Repeatable;
    value = Lab/g;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract bearerFormat()Ljava/lang/String;
.end method

.method public abstract description()Ljava/lang/String;
.end method

.method public abstract extensions()[LTa/a;
.end method

.method public abstract flows()Lab/b;
.end method

.method public abstract in()LSa/d;
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract openIdConnectUrl()Ljava/lang/String;
.end method

.method public abstract scheme()Ljava/lang/String;
.end method

.method public abstract type()LSa/e;
.end method
