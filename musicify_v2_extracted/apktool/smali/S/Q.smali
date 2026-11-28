.class public final synthetic LS/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LS/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/Q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LS/Q;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LS/Q;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lxc/d;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    .line 12
    const-string p0, "it"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    iput p0, v0, Lxc/d;->d:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    sget-object p0, Lwc/b$b;->INITIALIZED:Lwc/b$b;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Lxc/d;->g(Lwc/b$b;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast p1, LO1/h;

    .line 37
    .line 38
    sget-object p0, Lp1/o0;->h:Lz0/E1;

    .line 39
    .line 40
    check-cast v0, Lm0/i;

    .line 41
    .line 42
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, LO1/c;

    .line 47
    .line 48
    iget-wide v1, p1, LO1/h;->a:J

    .line 49
    .line 50
    invoke-static {v1, v2}, LO1/h;->c(J)F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-interface {p0, v1}, LO1/c;->x0(F)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iget-wide v2, p1, LO1/h;->a:J

    .line 59
    .line 60
    invoke-static {v2, v3}, LO1/h;->b(J)F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    invoke-interface {p0, p1}, LO1/c;->x0(F)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    int-to-long v1, v1

    .line 69
    const/16 p1, 0x20

    .line 70
    .line 71
    shl-long/2addr v1, p1

    .line 72
    int-to-long p0, p0

    .line 73
    const-wide v3, 0xffffffffL

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    and-long/2addr p0, v3

    .line 79
    or-long/2addr p0, v1

    .line 80
    new-instance v1, LO1/l;

    .line 81
    .line 82
    invoke-direct {v1, p0, p1}, LO1/l;-><init>(J)V

    .line 83
    .line 84
    .line 85
    iget-object p0, v0, Lm0/i;->W:Lz0/C0;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_1
    check-cast v0, Loi/l;

    .line 94
    .line 95
    check-cast p1, LO1/l;

    .line 96
    .line 97
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->h(Loi/l;LO1/l;)Lkotlin/Unit;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :pswitch_2
    check-cast p1, Landroidx/databinding/ViewDataBinding;

    .line 103
    .line 104
    const-string p0, "$this$splitIntoCharacters"

    .line 105
    .line 106
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v0, Lcom/apple/android/music/player/A;

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-static {p1}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    sget p1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 126
    .line 127
    check-cast v0, Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Ljava/util/Map$Entry;

    .line 134
    .line 135
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 141
    .line 142
    const-string p0, "storeConfig"

    .line 143
    .line 144
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    check-cast v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 148
    .line 149
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->H:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->o1()V

    .line 152
    .line 153
    .line 154
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_5
    check-cast p1, Lm1/y0$a;

    .line 158
    .line 159
    check-cast v0, LB0/c;

    .line 160
    .line 161
    iget-object p0, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 162
    .line 163
    iget p1, v0, LB0/c;->c:I

    .line 164
    .line 165
    const/4 v0, 0x0

    .line 166
    :goto_1
    if-ge v0, p1, :cond_0

    .line 167
    .line 168
    aget-object v1, p0, v0

    .line 169
    .line 170
    check-cast v1, Lm1/b0;

    .line 171
    .line 172
    invoke-interface {v1}, Lm1/b0;->n()V

    .line 173
    .line 174
    .line 175
    add-int/lit8 v0, v0, 0x1

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
