.class public interface abstract annotation LXa/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LXa/b;
        array = .subannotation LXa/a;
        .end subannotation
        encoding = {}
        examples = {}
        extensions = {}
        mediaType = ""
        schema = .subannotation LXa/f;
        .end subannotation
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Inherited;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract array()LXa/a;
.end method

.method public abstract encoding()[LXa/d;
.end method

.method public abstract examples()[LXa/e;
.end method

.method public abstract extensions()[LTa/a;
.end method

.method public abstract mediaType()Ljava/lang/String;
.end method

.method public abstract schema()LXa/f;
.end method
