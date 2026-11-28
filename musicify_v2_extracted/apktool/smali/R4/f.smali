.class public final synthetic LR4/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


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
    iput p5, p0, LR4/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR4/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LR4/f;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LR4/f;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LR4/f;->e:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LR4/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/S;

    .line 7
    .line 8
    const-string v0, "$this$DisposableEffect"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LR4/f;->e:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lz0/t0;

    .line 16
    .line 17
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p0, Ly7/N;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 39
    iget-object v1, p0, LR4/f;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    iget-object v1, p0, LR4/f;->c:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Ljava/lang/String;

    .line 58
    .line 59
    :cond_2
    new-instance v2, Lb0/R1;

    .line 60
    .line 61
    const/4 v3, 0x4

    .line 62
    invoke-direct {v2, p1, v3}, Lb0/R1;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, LR4/f;->d:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, Landroidx/lifecycle/C;

    .line 68
    .line 69
    invoke-static {v0, v1, p0, v2}, Ly7/O;->b(Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroidx/lifecycle/C;Loi/p;)LF7/z;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance p1, Ly7/L;

    .line 74
    .line 75
    invoke-direct {p1, p0}, Ly7/L;-><init>(LF7/z;)V

    .line 76
    .line 77
    .line 78
    move-object p0, p1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    new-instance p0, Ly7/M;

    .line 81
    .line 82
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    :goto_1
    return-object p0

    .line 86
    :pswitch_0
    iget-object v0, p0, LR4/f;->e:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Loi/a;

    .line 89
    .line 90
    check-cast p1, Ljava/lang/String;

    .line 91
    .line 92
    iget-object v1, p0, LR4/f;->b:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 95
    .line 96
    iget-object v2, p0, LR4/f;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 99
    .line 100
    iget-object p0, p0, LR4/f;->d:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 103
    .line 104
    invoke-static {v1, v2, p0, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Ljava/lang/String;)Lkotlin/Unit;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0

    .line 109
    :pswitch_1
    check-cast p1, LO4/s;

    .line 110
    .line 111
    const-string v0, "it"

    .line 112
    .line 113
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const/4 v0, 0x1

    .line 117
    iget-object v1, p0, LR4/f;->b:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v1, Lkotlin/jvm/internal/B;

    .line 120
    .line 121
    iput-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 122
    .line 123
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 124
    .line 125
    iget-object v1, p0, LR4/f;->c:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v1, LR4/m;

    .line 128
    .line 129
    iget-object v2, p0, LR4/f;->d:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v2, LO4/G;

    .line 132
    .line 133
    iget-object p0, p0, LR4/f;->e:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p0, Landroid/os/Bundle;

    .line 136
    .line 137
    invoke-virtual {v1, v2, p0, p1, v0}, LR4/m;->a(LO4/G;Landroid/os/Bundle;LO4/s;Ljava/util/List;)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
