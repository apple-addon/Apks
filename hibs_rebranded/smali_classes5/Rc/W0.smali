.class public final LRc/W0;
.super LRc/c0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LRc/c0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final d:Ljc/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljc/d<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljc/g;Lyc/p;)V
    .locals 1
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/g;",
            "Lyc/p<",
            "-",
            "LRc/T;",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LRc/c0;-><init>(Ljc/g;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2, p0, p0}, Llc/b;->c(Lyc/p;Ljava/lang/Object;Ljc/d;)Ljc/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LRc/W0;->d:Ljc/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public f1()V
    .locals 1

    .line 1
    iget-object v0, p0, LRc/W0;->d:Ljc/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lad/a;->c(Ljc/d;Ljc/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
