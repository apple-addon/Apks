.class public final LK3/x$d$a;
.super Landroid/media/AudioTrack$StreamEventCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK3/x$d;-><init>(LK3/x;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LK3/x$d;


# direct methods
.method public constructor <init>(LK3/x$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK3/x$d$a;->a:LK3/x$d;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/AudioTrack$StreamEventCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDataRequest(Landroid/media/AudioTrack;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/x$d$a;->a:LK3/x$d;

    .line 2
    .line 3
    iget-object p0, p0, LK3/x$d;->c:LK3/x;

    .line 4
    .line 5
    iget-object p0, p0, LK3/x;->j:LC3/w;

    .line 6
    .line 7
    new-instance p1, LCg/a;

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    invoke-direct {p1, p2}, LCg/a;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const/4 p2, -0x1

    .line 14
    invoke-virtual {p0, p2, p1}, LC3/w;->f(ILC3/w$a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onPresentationEnded(Landroid/media/AudioTrack;)V
    .locals 1

    .line 1
    iget-object p0, p0, LK3/x$d$a;->a:LK3/x$d;

    .line 2
    .line 3
    iget-object p0, p0, LK3/x$d;->c:LK3/x;

    .line 4
    .line 5
    iget-object p0, p0, LK3/x;->j:LC3/w;

    .line 6
    .line 7
    new-instance p1, LG4/A;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-direct {p1, v0}, LG4/A;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    invoke-virtual {p0, v0, p1}, LC3/w;->f(ILC3/w$a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onTearDown(Landroid/media/AudioTrack;)V
    .locals 1

    .line 1
    iget-object p0, p0, LK3/x$d$a;->a:LK3/x$d;

    .line 2
    .line 3
    iget-object p0, p0, LK3/x$d;->c:LK3/x;

    .line 4
    .line 5
    iget-object p0, p0, LK3/x;->j:LC3/w;

    .line 6
    .line 7
    new-instance p1, LCg/a;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-direct {p1, v0}, LCg/a;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    invoke-virtual {p0, v0, p1}, LC3/w;->f(ILC3/w$a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
