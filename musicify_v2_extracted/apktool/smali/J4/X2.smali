.class public final synthetic LJ4/X2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;
.implements LDh/e;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/X2;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iput-wide p2, p0, LJ4/X2;->a:J

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "results"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LJ4/X2;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication$d;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-wide v0, p0, LJ4/X2;->a:J

    .line 35
    .line 36
    const-wide/16 v2, 0x0

    .line 37
    .line 38
    cmp-long p0, v0, v2

    .line 39
    .line 40
    if-lez p0, :cond_0

    .line 41
    .line 42
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    filled-new-array {p0}, [Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const/4 v0, 0x4

    .line 55
    invoke-static {v0, p0}, Lcom/apple/android/music/AppleMusicApplication$d;->e(ILjava/util/List;)Lzh/m;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    new-instance v0, LI3/J;

    .line 60
    .line 61
    const/4 v1, 0x2

    .line 62
    invoke-direct {v0, p1, v1}, LI3/J;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p0, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    iget-object p1, p1, Lcom/apple/android/music/AppleMusicApplication$d;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 79
    .line 80
    iget-object p1, p1, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 81
    .line 82
    invoke-virtual {p1, p0}, LAh/a;->c(LAh/b;)Z

    .line 83
    .line 84
    .line 85
    :cond_0
    return-void
.end method

.method public f(LJ4/q2$e;)V
    .locals 2

    .line 1
    iget-object p1, p0, LJ4/X2;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LJ4/a3;

    .line 4
    .line 5
    iget-object p1, p1, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    iget-wide v0, p0, LJ4/X2;->a:J

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1}, LJ4/n4;->seekTo(J)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
