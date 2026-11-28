.class public final Lcom/apple/android/music/common/views/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# instance fields
.field public final synthetic a:LJ4/x;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(LJ4/x;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/k;->a:LJ4/x;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/k;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onTimelineChanged(Lz3/M;I)V
    .locals 3

    .line 1
    const-string p2, "timeline"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lz3/M;->o()I

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/common/views/k;->a:LJ4/x;

    .line 13
    .line 14
    invoke-virtual {p1}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    iget-object p1, p1, LJ4/B;->a:Lz3/M$d;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {p2, v2, p1, v0, v1}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p1, p1, Lz3/M$d;->c:Lz3/w;

    .line 28
    .line 29
    const-string p2, "getMediaItemAt(...)"

    .line 30
    .line 31
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p1, Lz3/w;->d:Lz3/y;

    .line 35
    .line 36
    iget-object p2, p2, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 37
    .line 38
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/common/views/k;->b:LNj/l;

    .line 42
    .line 43
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method
