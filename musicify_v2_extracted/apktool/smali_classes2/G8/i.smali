.class public final synthetic LG8/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LW0/i;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/d0;
.implements Lcom/google/android/exoplayer2/util/Predicate;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG8/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG8/i;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, LG8/i;->a:I

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Throwable;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/utils/f;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/utils/f;->a:Landroid/content/Context;

    .line 13
    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-string p0, ""

    .line 42
    .line 43
    :goto_0
    invoke-static {}, LA/b;->g()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Llb/b;->k()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v0, "Error when checking for app update with locale "

    .line 60
    .line 61
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p0}, Ldc/c;->b(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void

    .line 75
    :pswitch_0
    const-string v0, "it"

    .line 76
    .line 77
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string p1, "addDownloadableItem query operation resulted in ERROR "

    .line 81
    .line 82
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, LG8/x;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/16 v0, 0xc8

    .line 18
    .line 19
    if-le p0, v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    sub-int/2addr p0, v0

    .line 26
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-interface {p1, p0, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :cond_0
    invoke-static {p1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    check-cast p1, Ljava/util/List;

    .line 41
    .line 42
    new-instance p0, LIh/j;

    .line 43
    .line 44
    check-cast p1, Ljava/util/List;

    .line 45
    .line 46
    invoke-direct {p0, p1}, LIh/j;-><init>(Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/widget/CompoundButton;ZI)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 8
    .line 9
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->p(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->a(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public h(D)D
    .locals 2

    .line 1
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LW0/p;

    .line 4
    .line 5
    iget-wide v0, p0, LW0/p;->e:D

    .line 6
    .line 7
    cmpl-double v0, p1, v0

    .line 8
    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, LW0/p;->b:D

    .line 12
    .line 13
    mul-double/2addr v0, p1

    .line 14
    iget-wide p1, p0, LW0/p;->c:D

    .line 15
    .line 16
    add-double/2addr v0, p1

    .line 17
    iget-wide p0, p0, LW0/p;->a:D

    .line 18
    .line 19
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->pow(DD)D

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_0
    iget-wide v0, p0, LW0/p;->d:D

    .line 25
    .line 26
    mul-double/2addr v0, p1

    .line 27
    return-wide v0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LG8/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/m4;->l:Lz3/W;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onVideoSizeChanged(Lz3/W;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
