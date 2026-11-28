.class public final synthetic LSb/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSb/K;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/K;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSb/K;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LSb/K;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LSb/K;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LSb/K;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p0, Ly7/H$a;

    .line 12
    .line 13
    check-cast v2, LD7/h;

    .line 14
    .line 15
    iget-object v0, v2, LD7/h;->a:LD7/s;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Ly7/H$a;-><init>(LD7/s;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Loi/l;

    .line 21
    .line 22
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast v1, Ldb/g;

    .line 29
    .line 30
    iget-object p0, v1, Ldb/g;->a:Ljava/lang/String;

    .line 31
    .line 32
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 33
    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v2, "toggleFollow rejected for "

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p0, " httpStatusCode="

    .line 51
    .line 52
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_1
    check-cast v2, Loi/a;

    .line 64
    .line 65
    check-cast v1, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 66
    .line 67
    invoke-static {v1, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->f(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;)Lkotlin/Unit;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_2
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 73
    .line 74
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->removePinItemFromCache(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_3
    check-cast v1, LX/d;

    .line 89
    .line 90
    invoke-virtual {v1}, LX/U;->c()Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-eqz p0, :cond_1

    .line 95
    .line 96
    new-instance p0, LX/y;

    .line 97
    .line 98
    invoke-direct {p0, v1, v0}, LX/y;-><init>(LX/d;Lkotlin/coroutines/Continuation;)V

    .line 99
    .line 100
    .line 101
    const/4 v1, 0x3

    .line 102
    check-cast v2, LNj/G;

    .line 103
    .line 104
    invoke-static {v2, v0, v0, p0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 105
    .line 106
    .line 107
    const/4 p0, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_1
    const/4 p0, 0x0

    .line 110
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :pswitch_4
    check-cast v2, LSb/P;

    .line 116
    .line 117
    invoke-virtual {v2}, LSb/P;->a()I

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    check-cast v1, Loi/l;

    .line 126
    .line 127
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
