.class public final synthetic LJ3/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lx2/q;
.implements LDh/e;
.implements Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LJ3/F;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;IJJ)V
    .locals 0

    .line 2
    const/4 p1, 0x0

    iput p1, p0, LJ3/F;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V
    .locals 0

    .line 3
    const/4 p1, 0x5

    iput p1, p0, LJ3/F;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(IIII)I
    .locals 0

    .line 1
    mul-int/2addr p0, p1

    .line 2
    div-int/2addr p0, p2

    .line 3
    add-int/2addr p0, p3

    .line 4
    return p0
.end method

.method public static b()J
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public static c(IILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int/2addr v0, p0

    .line 6
    invoke-virtual {p2, p1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public createExtractors()[Lcom/google/android/exoplayer2/extractor/Extractor;
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/exoplayer2/extractor/mp3/Mp3Extractor;->a()[Lcom/google/android/exoplayer2/extractor/Extractor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x207

    .line 3
    .line 4
    const-string v2, "v"

    .line 5
    .line 6
    iget p0, p0, LJ3/F;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 12
    .line 13
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const v2, 0x7f050007

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    iget-object p0, p2, Lx2/V;->a:Lx2/V$k;

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lx2/V$k;->h(I)Ln2/b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v2, "getInsetsIgnoringVisibility(...)"

    .line 36
    .line 37
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    .line 42
    const/16 v3, 0x22

    .line 43
    .line 44
    if-lt v2, v3, :cond_0

    .line 45
    .line 46
    new-instance v2, Lx2/V$c;

    .line 47
    .line 48
    invoke-direct {v2}, Lx2/V$c;-><init>()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance v2, Lx2/V$b;

    .line 53
    .line 54
    invoke-direct {v2}, Lx2/V$b;-><init>()V

    .line 55
    .line 56
    .line 57
    :goto_0
    iget v3, p0, Ln2/b;->c:I

    .line 58
    .line 59
    iget v4, p0, Ln2/b;->a:I

    .line 60
    .line 61
    iget p0, p0, Ln2/b;->b:I

    .line 62
    .line 63
    invoke-static {v4, p0, v3, v0}, Ln2/b;->a(IIII)Ln2/b;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v2, v1, p0}, Lx2/V$b;->h(ILn2/b;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Lx2/V$a;->b()Lx2/V;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string v0, "build(...)"

    .line 75
    .line 76
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1, p0}, Lx2/E;->g(Landroid/view/View;Lx2/V;)Lx2/V;

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    invoke-static {p1, p2}, Lx2/E;->g(Landroid/view/View;Lx2/V;)Lx2/V;

    .line 84
    .line 85
    .line 86
    :goto_1
    return-object p2

    .line 87
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 88
    .line 89
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object p0, p2, Lx2/V;->a:Lx2/V$k;

    .line 93
    .line 94
    invoke-virtual {p0, v1}, Lx2/V$k;->g(I)Ln2/b;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    const-string v1, "getInsets(...)"

    .line 99
    .line 100
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget v1, p0, Ln2/b;->a:I

    .line 104
    .line 105
    iget p0, p0, Ln2/b;->c:I

    .line 106
    .line 107
    invoke-virtual {p1, v1, v0, p0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 108
    .line 109
    .line 110
    return-object p2

    .line 111
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
