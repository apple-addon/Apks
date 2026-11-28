.class public final LJ4/D;
.super LZf/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LJ4/B;",
        ">",
        "LZf/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final h:Landroid/os/Handler;

.field public j:LJ4/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public k:Z


# direct methods
.method public constructor <init>(Landroid/os/Looper;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LZf/b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/D;->h:Landroid/os/Handler;

    .line 10
    .line 11
    return-void
.end method
