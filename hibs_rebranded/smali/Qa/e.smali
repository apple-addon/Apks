.class public interface abstract annotation LQa/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LQa/e;
        allowEmptyValue = false
        allowReserved = false
        array = .subannotation LXa/a;
        .end subannotation
        content = {}
        deprecated = false
        description = ""
        example = ""
        examples = {}
        explode = .enum LSa/a;->a:LSa/a;
        extensions = {}
        hidden = false
        in = .enum LSa/b;->b:LSa/b;
        name = ""
        required = false
        schema = .subannotation LXa/f;
        .end subannotation
        style = .enum LSa/c;->b:LSa/c;
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Inherited;
.end annotation

.annotation runtime Ljava/lang/annotation/Repeatable;
    value = LQa/f;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->PARAMETER:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->FIELD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract allowEmptyValue()Z
.end method

.method public abstract allowReserved()Z
.end method

.method public abstract array()LXa/a;
.end method

.method public abstract content()[LXa/b;
.end method

.method public abstract deprecated()Z
.end method

.method public abstract description()Ljava/lang/String;
.end method

.method public abstract example()Ljava/lang/String;
.end method

.method public abstract examples()[LXa/e;
.end method

.method public abstract explode()LSa/a;
.end method

.method public abstract extensions()[LTa/a;
.end method

.method public abstract hidden()Z
.end method

.method public abstract in()LSa/b;
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract required()Z
.end method

.method public abstract schema()LXa/f;
.end method

.method public abstract style()LSa/c;
.end method
