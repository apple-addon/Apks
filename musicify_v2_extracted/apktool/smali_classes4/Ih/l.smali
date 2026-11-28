.class public final LIh/l;
.super Lzh/c;
.source "MusicApp"

# interfaces
.implements LTh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/c<",
        "TT;>;",
        "LTh/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/l;->b:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LIh/l;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lzh/f;)V
    .locals 1

    .line 1
    new-instance v0, LQh/e;

    .line 2
    .line 3
    iget-object p0, p0, LIh/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, LQh/e;-><init>(Lzh/f;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
