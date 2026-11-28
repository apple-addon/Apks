.class public final synthetic Lcb/H0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcb/H0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcb/H0;->b:Ljava/lang/Object;

    iput-object p1, p0, Lcb/H0;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, Lcb/H0;->a:I

    iput-object p1, p0, Lcb/H0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcb/H0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcb/H0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcb/H0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 9
    .line 10
    iget-object p0, p0, Lcb/H0;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v0, p0, v1}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->access$playTracks(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;Ljava/util/List;Z)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    new-instance v0, Lq0/M;

    .line 22
    .line 23
    iget-object v1, p0, Lcb/H0;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Lq0/N;

    .line 26
    .line 27
    iget-object p0, p0, Lcb/H0;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Loi/l;

    .line 30
    .line 31
    invoke-direct {v0, v1, p0}, Lq0/M;-><init>(Lq0/N;Loi/l;)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :pswitch_1
    iget-object v0, p0, Lcb/H0;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Loi/a;

    .line 38
    .line 39
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lcb/H0;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Loi/a;

    .line 45
    .line 46
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_2
    iget-object v0, p0, Lcb/H0;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Loi/l;

    .line 55
    .line 56
    iget-object p0, p0, Lcb/H0;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_3
    iget-object v0, p0, Lcb/H0;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lab/c;

    .line 69
    .line 70
    if-eqz v0, :cond_0

    .line 71
    .line 72
    iget-object p0, p0, Lcb/H0;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p0, Loi/l;

    .line 75
    .line 76
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
