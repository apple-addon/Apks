.class public interface abstract annotation Lpc/p$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lbc/e;
    value = .enum Lbc/a;->a:Lbc/a;
.end annotation

.annotation runtime Lbc/f;
    allowedTargets = {
        .enum Lbc/b;->a:Lbc/b;,
        .enum Lbc/b;->i:Lbc/b;,
        .enum Lbc/b;->d:Lbc/b;,
        .enum Lbc/b;->h:Lbc/b;,
        .enum Lbc/b;->o:Lbc/b;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lpc/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "a"
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lzc/o0;
.end annotation


# virtual methods
.method public abstract value()[Lpc/p;
.end method
