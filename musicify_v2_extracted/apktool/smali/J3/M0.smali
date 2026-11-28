.class public final synthetic LJ3/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ3/O0;

.field public final synthetic b:Landroid/media/metrics/PlaybackErrorEvent;


# direct methods
.method public synthetic constructor <init>(LJ3/O0;Landroid/media/metrics/PlaybackErrorEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/M0;->a:LJ3/O0;

    .line 5
    .line 6
    iput-object p2, p0, LJ3/M0;->b:Landroid/media/metrics/PlaybackErrorEvent;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/M0;->b:Landroid/media/metrics/PlaybackErrorEvent;

    .line 2
    .line 3
    iget-object p0, p0, LJ3/M0;->a:LJ3/O0;

    .line 4
    .line 5
    iget-object p0, p0, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 6
    .line 7
    invoke-static {p0, v0}, LJ3/w0;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
