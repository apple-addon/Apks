.class public interface abstract annotation Lcom/auraudio/music/media/api/annation/RequestMapping;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {}
        value = "/"
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract method()[Lcom/auraudio/music/media/api/annation/RequestMethod;
.end method

.method public abstract value()Ljava/lang/String;
.end method
