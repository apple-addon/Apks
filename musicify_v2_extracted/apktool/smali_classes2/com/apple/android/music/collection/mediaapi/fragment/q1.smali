.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->e:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->d:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->b:Ljava/lang/Object;

    .line 9
    .line 10
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q1;->a:I

    .line 11
    .line 12
    packed-switch p0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast v4, Loi/a;

    .line 16
    .line 17
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    check-cast v3, Lcom/apple/android/music/common/t0;

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    check-cast v0, Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v3, v1, v0, p0, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    check-cast v4, Lp1/a1;

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    invoke-interface {v4}, Lp1/a1;->b()V

    .line 40
    .line 41
    .line 42
    :cond_1
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 43
    .line 44
    move-object v4, v3

    .line 45
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 46
    .line 47
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 48
    .line 49
    .line 50
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/C1;

    .line 51
    .line 52
    invoke-direct {p0, v4, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/C1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    check-cast v1, LNj/G;

    .line 56
    .line 57
    const/4 v3, 0x3

    .line 58
    invoke-static {v1, v2, v2, p0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/B1;

    .line 63
    .line 64
    check-cast v0, Loi/l;

    .line 65
    .line 66
    invoke-direct {v5, v0, p0, v4, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/B1;-><init>(Loi/l;LNj/J0;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1, v2, v2, v5, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 70
    .line 71
    .line 72
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 73
    .line 74
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v10, 0x0

    .line 78
    const/4 v7, 0x0

    .line 79
    const-string v8, "Next"

    .line 80
    .line 81
    const/16 v11, 0x1ec

    .line 82
    .line 83
    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
