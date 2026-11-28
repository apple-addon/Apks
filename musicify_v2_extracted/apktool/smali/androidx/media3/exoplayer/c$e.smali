.class public final Landroidx/media3/exoplayer/c$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LI3/S;

.field public final synthetic c:Landroidx/media3/exoplayer/c;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/c;Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/c$e;->c:Landroidx/media3/exoplayer/c;

    .line 5
    .line 6
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Landroidx/media3/exoplayer/c$e;->a:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    new-instance v0, LI3/S;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LI3/S;-><init>(Landroidx/media3/exoplayer/c$e;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Landroidx/media3/exoplayer/c$e;->b:LI3/S;

    .line 19
    .line 20
    iget-object p0, p1, Landroidx/media3/exoplayer/c;->v:LC3/Q;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iget-object p1, p1, Landroidx/media3/exoplayer/c;->t:Landroid/os/Looper;

    .line 24
    .line 25
    invoke-virtual {p0, p1, v1}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance p1, LI3/T;

    .line 30
    .line 31
    invoke-direct {p1, p0}, LI3/T;-><init>(LC3/t;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p2, p1, v0}, LI3/P;->a(Landroid/content/Context;LI3/T;LI3/S;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
