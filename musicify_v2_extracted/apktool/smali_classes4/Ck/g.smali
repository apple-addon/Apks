.class public final synthetic LCk/g;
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

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LCk/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LCk/g;->b:Ljava/lang/Object;

    iput-object p4, p0, LCk/g;->c:Ljava/lang/Object;

    iput-object p1, p0, LCk/g;->e:Ljava/lang/Object;

    iput-object p2, p0, LCk/g;->f:Ljava/lang/Object;

    iput-object p5, p0, LCk/g;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/radio2/w;Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;LR7/a;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LCk/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCk/g;->b:Ljava/lang/Object;

    iput-object p2, p0, LCk/g;->c:Ljava/lang/Object;

    iput-object p3, p0, LCk/g;->d:Ljava/lang/Object;

    iput-object p4, p0, LCk/g;->e:Ljava/lang/Object;

    iput-object p5, p0, LCk/g;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LCk/g;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LCk/g;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LCk/g;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, LCk/g;->f:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    iget-object v5, p0, LCk/g;->b:Ljava/lang/Object;

    .line 11
    .line 12
    iget p0, p0, LCk/g;->a:I

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 18
    .line 19
    check-cast v5, Lcom/apple/android/music/radio2/w;

    .line 20
    .line 21
    invoke-virtual {v5}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    instance-of v6, p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 29
    .line 30
    if-eqz v6, :cond_0

    .line 31
    .line 32
    check-cast p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object p0, v4

    .line 36
    :goto_0
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainContentActivity;->b()Landroidx/navigation/fragment/NavHostFragment;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object p0, v4

    .line 50
    :goto_1
    const-string v6, "RADIO"

    .line 51
    .line 52
    invoke-static {p0, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    move-object v4, v3

    .line 59
    check-cast v4, LR7/a;

    .line 60
    .line 61
    :cond_2
    iget-object p0, v5, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 62
    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/radio2/x;

    .line 66
    .line 67
    invoke-direct {v3, v5}, Lcom/apple/android/music/radio2/x;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v3}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object p0, v5, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 74
    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    check-cast v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    check-cast v1, Ljava/util/Map;

    .line 80
    .line 81
    check-cast v0, Ljava/util/List;

    .line 82
    .line 83
    invoke-virtual {p0, v0, v2, v1, v4}, Lcom/airbnb/epoxy/Typed4EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_0
    check-cast v0, Lz0/t0;

    .line 90
    .line 91
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, LQ/b;

    .line 96
    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    new-instance v0, LCk/i$b;

    .line 100
    .line 101
    check-cast v3, LQ/k;

    .line 102
    .line 103
    invoke-direct {v0, v3, p0, v4}, LCk/i$b;-><init>(LQ/k;LQ/b;Lkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x3

    .line 107
    check-cast v1, LNj/G;

    .line 108
    .line 109
    invoke-static {v1, v4, v4, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 110
    .line 111
    .line 112
    :cond_5
    check-cast v2, Lz0/t0;

    .line 113
    .line 114
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-eqz p0, :cond_6

    .line 125
    .line 126
    check-cast v5, Loi/a;

    .line 127
    .line 128
    invoke-interface {v5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    :cond_6
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 132
    .line 133
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
