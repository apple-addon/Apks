.class public final synthetic LG8/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LW0/i;
.implements LDh/g;
.implements Lcom/google/android/exoplayer2/util/Predicate;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(JLG8/x;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput p1, p0, LG8/l;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LG8/l;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LG8/l;->a:I

    iput-object p1, p0, LG8/l;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget v0, p0, LG8/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LG8/l;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->d(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 17
    .line 18
    const-string v0, "error"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 35
    .line 36
    if-ne p1, v0, :cond_0

    .line 37
    .line 38
    iget-object p0, p0, LG8/l;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LG8/x;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    new-instance v0, LC8/h;

    .line 46
    .line 47
    sget-object v1, LC8/h$a;->ON_COLLECTIONS_DOWNLOADING_REFRESH:LC8/h$a;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    const/16 v5, 0xe

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-direct/range {v0 .. v5}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, LG8/x;->a:LXh/b;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 2
    .line 3
    iget-object p0, p0, LG8/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object p0, p1, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    :cond_0
    if-eqz p0, :cond_4

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :catch_0
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/apple/android/music/common/K;

    .line 34
    .line 35
    iget-wide v1, v0, Lcom/apple/android/music/common/K;->g:J

    .line 36
    .line 37
    invoke-static {v1, v2}, Li7/a;->i(J)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    iget-wide v1, v0, Lcom/apple/android/music/common/K;->g:J

    .line 44
    .line 45
    invoke-static {v1, v2}, Li7/a;->f(J)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, v0, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/O;->g(Lcom/apple/android/music/common/K;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget v1, v0, Lcom/apple/android/music/common/K;->c:I

    .line 56
    .line 57
    const/4 v2, 0x4

    .line 58
    if-eq v1, v2, :cond_3

    .line 59
    .line 60
    iget-wide v1, v0, Lcom/apple/android/music/common/K;->a:J

    .line 61
    .line 62
    invoke-static {v1, v2}, Li7/a;->i(J)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-wide v1, v0, Lcom/apple/android/music/common/K;->a:J

    .line 69
    .line 70
    invoke-static {v1, v2}, Li7/a;->f(J)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, v0, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/O;->g(Lcom/apple/android/music/common/K;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    :try_start_0
    sget-object v1, Li7/j;->INSTANCE:Li7/j;

    .line 81
    .line 82
    iget-wide v2, v0, Lcom/apple/android/music/common/K;->a:J

    .line 83
    .line 84
    invoke-virtual {v1, v2, v3}, Li7/j;->p(J)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_1

    .line 89
    .line 90
    invoke-static {v1}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    iput-object v1, v0, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/O;->g(Lcom/apple/android/music/common/K;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    return-object p1
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LG8/l;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/exoplayer2/util/Predicate;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->b(Lcom/google/android/exoplayer2/util/Predicate;Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public h(D)D
    .locals 1

    .line 1
    sget-object v0, LW0/e;->a:[F

    .line 2
    .line 3
    iget-object p0, p0, LG8/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LW0/p;

    .line 6
    .line 7
    invoke-static {p0, p1, p2}, LW0/e;->d(LW0/p;D)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LG8/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lz3/E;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaybackParametersChanged(Lz3/E;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
