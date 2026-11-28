.class public final synthetic LI/y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LI/y0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/y0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI/y0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LI/y0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 11
    .line 12
    iget-object v0, p0, LI/y0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lxa/b;

    .line 15
    .line 16
    iget-object p0, p0, LI/y0;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Landroidx/paging/e0$c;

    .line 19
    .line 20
    invoke-virtual {v0, p0, p1}, Lxa/b;->j(Landroidx/paging/e0$c;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_0
    check-cast p1, Landroid/app/PendingIntent;

    .line 27
    .line 28
    const-string v0, "result"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LI/y0;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lh/c;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    :try_start_0
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v2, "pendingIntent.intentSender"

    .line 45
    .line 46
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lh/j;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-direct {v2, p1, v1, v3, v3}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2, v1}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    iget-object p0, p0, LI/y0;->c:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, Lcom/apple/android/music/utils/y;

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 64
    .line 65
    if-eqz p0, :cond_1

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 74
    .line 75
    iget-object v0, p0, LI/y0;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 78
    .line 79
    iget-object p0, p0, LI/y0;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, Landroidx/lifecycle/H;

    .line 82
    .line 83
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->c(Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :pswitch_2
    check-cast p1, Lo5/a;

    .line 89
    .line 90
    const-string v0, "_connection"

    .line 91
    .line 92
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, LI/y0;->b:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v0, LU5/u;

    .line 98
    .line 99
    iget-object v0, v0, LU5/u;->b:LU5/u$a;

    .line 100
    .line 101
    iget-object p0, p0, LI/y0;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, LU5/s;

    .line 104
    .line 105
    invoke-virtual {v0, p1, p0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_3
    check-cast p1, Lz0/S;

    .line 112
    .line 113
    sget-object p1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 114
    .line 115
    new-instance v0, LI/C0$e;

    .line 116
    .line 117
    iget-object v1, p0, LI/y0;->c:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v1, LI/C0;

    .line 120
    .line 121
    const/4 v2, 0x0

    .line 122
    invoke-direct {v0, v1, v2}, LI/C0$e;-><init>(LI/C0;Lkotlin/coroutines/Continuation;)V

    .line 123
    .line 124
    .line 125
    const/4 v1, 0x1

    .line 126
    iget-object p0, p0, LI/y0;->b:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p0, LNj/G;

    .line 129
    .line 130
    invoke-static {p0, v2, p1, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 131
    .line 132
    .line 133
    new-instance p0, LI/C0$f;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 136
    .line 137
    .line 138
    return-object p0

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
