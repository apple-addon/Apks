.class public abstract LW3/o;
.super LO3/v;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(LG3/x;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO3/v;-><init>(LG3/x;)V

    return-void
.end method

.method public constructor <init>(LO3/s;)V
    .locals 0

    .line 2
    invoke-virtual {p1}, LO3/s;->getMetadata()LG3/x;

    move-result-object p1

    invoke-direct {p0, p1}, LO3/v;-><init>(LG3/x;)V

    return-void
.end method

.method public constructor <init>(LW3/o;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LO3/v;-><init>(LO3/v;)V

    return-void
.end method


# virtual methods
.method public abstract c()LG3/y;
.end method

.method public abstract g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation
.end method

.method public abstract getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract h(LQ3/l;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public abstract k(LV3/v;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public l(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LW3/o;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LW3/o;->g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    return-object v0
.end method

.method public abstract m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
