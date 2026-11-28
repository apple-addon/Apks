.class public final LTc/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRc/A1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LRc/A1;"
    }
.end annotation


# instance fields
.field public final a:LRc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/q<",
            "LTc/p<",
            "+TE;>;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRc/q;)V
    .locals 0
    .param p1    # LRc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/q<",
            "-",
            "LTc/p<",
            "+TE;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTc/E;->a:LRc/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public f(LZc/S;I)V
    .locals 1
    .param p1    # LZc/S;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZc/S<",
            "*>;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LTc/E;->a:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LRc/q;->f(LZc/S;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
