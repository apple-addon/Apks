.class public interface abstract annotation Lab/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lab/b;
        authorizationCode = .subannotation Lab/a;
        .end subannotation
        clientCredentials = .subannotation Lab/a;
        .end subannotation
        extensions = {}
        implicit = .subannotation Lab/a;
        .end subannotation
        password = .subannotation Lab/a;
        .end subannotation
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Inherited;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {}
.end annotation


# virtual methods
.method public abstract authorizationCode()Lab/a;
.end method

.method public abstract clientCredentials()Lab/a;
.end method

.method public abstract extensions()[LTa/a;
.end method

.method public abstract implicit()Lab/a;
.end method

.method public abstract password()Lab/a;
.end method
