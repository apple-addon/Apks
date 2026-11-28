.class public final LK3/x$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Landroid/media/AudioTrack;

.field public final b:LK3/x$a;

.field public final c:Landroid/os/Handler;

.field public d:LK3/y;


# direct methods
.method public constructor <init>(Landroid/media/AudioTrack;LK3/x$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/x$b;->a:Landroid/media/AudioTrack;

    .line 5
    .line 6
    iput-object p2, p0, LK3/x$b;->b:LK3/x$a;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-static {p2}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, LK3/x$b;->c:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, LK3/y;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LK3/y;-><init>(LK3/x$b;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LK3/x$b;->d:LK3/y;

    .line 21
    .line 22
    invoke-virtual {p1, v0, p2}, Landroid/media/AudioTrack;->addOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;Landroid/os/Handler;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
