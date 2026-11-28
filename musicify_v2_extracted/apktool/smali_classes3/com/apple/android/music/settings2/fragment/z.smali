.class public final synthetic Lcom/apple/android/music/settings2/fragment/z;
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
    iput p2, p0, Lcom/apple/android/music/settings2/fragment/z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/fragment/z;->c:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/z;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/settings2/fragment/z;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 11
    .line 12
    check-cast v1, Lw0/n4;

    .line 13
    .line 14
    invoke-virtual {v1}, Lw0/n4;->d()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    check-cast v0, Loi/a;

    .line 21
    .line 22
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 29
    .line 30
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 31
    .line 32
    check-cast v0, Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v1, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 40
    .line 41
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 42
    .line 43
    const-string p0, "value"

    .line 44
    .line 45
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast v1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$e;->a:[I

    .line 54
    .line 55
    check-cast v0, LSa/H;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    aget p0, p0, v0

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    const/4 v2, 0x2

    .line 65
    if-eq p0, v0, :cond_2

    .line 66
    .line 67
    if-ne p0, v2, :cond_1

    .line 68
    .line 69
    sget-object p0, Lja/B;->a:Lja/B;

    .line 70
    .line 71
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    sget-object v0, Lja/B;->m:LO2/e$a;

    .line 76
    .line 77
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    new-instance p0, Lai/n;

    .line 82
    .line 83
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 84
    .line 85
    .line 86
    throw p0

    .line 87
    :cond_2
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    const/4 p1, 0x0

    .line 104
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    new-instance v0, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v3, "itfe="

    .line 111
    .line 112
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string p1, ";path=/;domain=.apple.com"

    .line 119
    .line 120
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    const-wide/16 v3, -0x1

    .line 128
    .line 129
    invoke-interface {p0, p1, v3, v4}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->reset()V

    .line 141
    .line 142
    .line 143
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 148
    .line 149
    sget-object p1, LXj/b;->b:LXj/b;

    .line 150
    .line 151
    invoke-static {p0, p1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    new-instance p1, Lcom/apple/android/music/utils/l;

    .line 160
    .line 161
    const/4 v0, 0x0

    .line 162
    invoke-direct {p1, v2, v0}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 163
    .line 164
    .line 165
    const/4 v2, 0x3

    .line 166
    invoke-static {p0, v0, v0, p1, v2}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 167
    .line 168
    .line 169
    :goto_0
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->dismissTextInputDialog()V

    .line 174
    .line 175
    .line 176
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0

    .line 179
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
