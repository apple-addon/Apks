.class public final Lcom/apple/android/music/AppleMusicApplication$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lv6/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/AppleMusicApplication;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/AppleMusicApplication;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AppleMusicApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/AppleMusicApplication$d;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    return-void
.end method

.method public static e(ILjava/util/List;)Lzh/m;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    invoke-static {p0, v1, v2}, LF9/o;->h(IJ)LM6/d;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/medialibrary/library/a;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    sget-object p1, LWh/a;->c:LOh/f;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_1
    new-instance p0, Ljava/lang/Throwable;

    .line 63
    .line 64
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 65
    .line 66
    const-string p1, "AppleMusicApplication : convertQueryResultsToBaseContentItems: MediaLibrary is null"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method


# virtual methods
.method public final a(Lcom/apple/android/medialibrary/results/l;)V
    .locals 1

    .line 1
    const-string p0, "svQueryResults"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, LWh/a;->c:LOh/f;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance p1, Lcom/apple/android/music/AppleMusicApplication$d$a;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p1, v0}, LSh/b;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lzh/m;->b(Lzh/o;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/library/a;->l0(Z)Lzh/m;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LG4/E;

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    invoke-direct {v1, p0, v2}, LG4/E;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 21
    .line 22
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    :goto_0
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication$d;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final c(J)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 4
    .line 5
    new-instance v2, LM6/d;

    .line 6
    .line 7
    invoke-direct {v2, v0, v1, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/Throwable;

    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    const-string v1, "AppleMusicApplication : redownloadContainerIfNeeded: MediaLibrary is null"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, LJ4/X2;

    .line 46
    .line 47
    invoke-direct {v1, p0, p1, p2}, LJ4/X2;-><init>(Ljava/lang/Object;J)V

    .line 48
    .line 49
    .line 50
    new-instance p1, LG4/A;

    .line 51
    .line 52
    const/4 p2, 0x5

    .line 53
    invoke-direct {p1, p2}, LG4/A;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication$d;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final d(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/AppleMusicApplication$d;->e(ILjava/util/List;)Lzh/m;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Lcom/apple/android/music/G;

    .line 15
    .line 16
    invoke-direct {v0, p2, p3, p4, p5}, Lcom/apple/android/music/G;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V

    .line 17
    .line 18
    .line 19
    new-instance p2, Lcom/apple/android/music/common/D0;

    .line 20
    .line 21
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1, v0, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication$d;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method
