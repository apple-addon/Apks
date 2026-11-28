.class public final synthetic Lcom/apple/android/music/player2/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lai/f;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lai/f;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/player2/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player2/x;->b:Lai/f;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/player2/x;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/player2/x;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/player2/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player2/x;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LSb/i5;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player2/x;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player2/x;->b:Lai/f;

    .line 23
    .line 24
    check-cast p0, Loi/l;

    .line 25
    .line 26
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/player2/x;->d:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getId()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lcom/apple/android/music/player2/x;->b:Lai/f;

    .line 45
    .line 46
    check-cast v1, Loi/p;

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/player2/x;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Lcom/apple/android/music/player2/m;

    .line 51
    .line 52
    invoke-interface {v1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
