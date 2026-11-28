.class public final LI9/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI9/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI9/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget p2, p0, LI9/l;->a:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    iget-object p0, p0, LI9/l;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ll0/b1;

    .line 13
    .line 14
    iget-object p0, p0, Ll0/b1;->m0:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    array-length v0, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, p2

    .line 36
    :goto_0
    if-lez v0, :cond_5

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    aget-object p1, p1, p2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move-object p1, v0

    .line 51
    :goto_1
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    move-object v0, p1

    .line 56
    check-cast v0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 57
    .line 58
    :cond_2
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;->getPlaylistItems()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_4

    .line 65
    .line 66
    array-length p1, p1

    .line 67
    const/4 v0, 0x1

    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    move p2, v0

    .line 71
    :cond_3
    xor-int/2addr p2, v0

    .line 72
    :cond_4
    iget-object p0, p0, LI9/l;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p0, Lkotlin/jvm/internal/B;

    .line 75
    .line 76
    iput-boolean p2, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 77
    .line 78
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
