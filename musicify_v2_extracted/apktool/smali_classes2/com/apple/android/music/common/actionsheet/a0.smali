.class public final synthetic Lcom/apple/android/music/common/actionsheet/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/io/Serializable;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/actionsheet/a0;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/a0;->b:Ljava/io/Serializable;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/a0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/a0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 12

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/actionsheet/a0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v4, p1

    .line 7
    check-cast v4, Lq7/c;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    check-cast v5, Lq7/a;

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/a0;->b:Ljava/io/Serializable;

    .line 13
    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/a0;->c:Ljava/lang/Object;

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/a0;->d:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v3, p0

    .line 25
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    move v6, p3

    .line 28
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->h(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/c;Lq7/a;I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    move v6, p3

    .line 33
    move-object v9, p1

    .line 34
    check-cast v9, Lcom/apple/android/music/s0;

    .line 35
    .line 36
    move-object v10, p2

    .line 37
    check-cast v10, Lcom/airbnb/epoxy/l$a;

    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/a0;->b:Ljava/io/Serializable;

    .line 40
    .line 41
    check-cast p1, Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 42
    .line 43
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/a0;->c:Ljava/lang/Object;

    .line 44
    .line 45
    move-object v7, p2

    .line 46
    check-cast v7, Lcom/apple/android/music/playback/SleepTimer;

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/a0;->d:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v8, p0

    .line 51
    check-cast v8, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;

    .line 52
    .line 53
    move v11, v6

    .line 54
    move-object v6, p1

    .line 55
    invoke-static/range {v6 .. v11}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->a(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
