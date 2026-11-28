.class public final Lcom/apple/android/music/sdk/SDKLandingFragment$c$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/sdk/SDKLandingFragment$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/sdk/SDKLandingFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/sdk/SDKLandingFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment$c$a$a;->a:Lcom/apple/android/music/sdk/SDKLandingFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/sdk/SDKLandingFragment$c$a$a;->a:Lcom/apple/android/music/sdk/SDKLandingFragment;

    .line 4
    .line 5
    iget-object p2, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 6
    .line 7
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    const/4 p2, -0x1

    .line 11
    iget-object v0, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 12
    .line 13
    if-eqz v0, :cond_5

    .line 14
    .line 15
    sget-object p1, Lcom/apple/android/music/sdk/SDKLandingFragment$a;->a:[I

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    aget p1, p1, v0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    if-eq p1, v0, :cond_4

    .line 25
    .line 26
    const/4 p2, 0x2

    .line 27
    const/4 v0, 0x0

    .line 28
    if-eq p1, p2, :cond_3

    .line 29
    .line 30
    const/4 p2, 0x3

    .line 31
    if-eq p1, p2, :cond_2

    .line 32
    .line 33
    const/4 p2, 0x4

    .line 34
    if-ne p1, p2, :cond_1

    .line 35
    .line 36
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {p2}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    sget-object p1, LCa/d;->USER_CANCELLED:LCa/d;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sget-object p1, LCa/d;->TOKEN_FETCH_ERROR:LCa/d;

    .line 57
    .line 58
    :goto_0
    invoke-static {p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->e1(LCa/d;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->d1(ILandroid/content/Intent;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :cond_1
    new-instance p0, Lai/n;

    .line 68
    .line 69
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_2
    sget-object p1, LCa/d;->USER_CANCELLED:LCa/d;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->e1(LCa/d;)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->d1(ILandroid/content/Intent;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_3
    sget-object p1, LCa/d;->NO_SUBSCRIPTION:LCa/d;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->e1(LCa/d;)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->d1(ILandroid/content/Intent;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    sget-object p1, LCa/d;->TOKEN_FETCH_ERROR:LCa/d;

    .line 95
    .line 96
    invoke-static {p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->e1(LCa/d;)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->d1(ILandroid/content/Intent;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    iget-object v0, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 105
    .line 106
    if-eqz v0, :cond_6

    .line 107
    .line 108
    new-instance p1, Landroid/content/Intent;

    .line 109
    .line 110
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v1, "music_user_token"

    .line 114
    .line 115
    iget-object v2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$c;->a:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 118
    .line 119
    .line 120
    iget-object v0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$c;->b:Ljava/lang/String;

    .line 121
    .line 122
    const-string v1, "music_storefront"

    .line 123
    .line 124
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 125
    .line 126
    .line 127
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0}, Llb/b;->k()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v1, "apple_music_storefront"

    .line 136
    .line 137
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/sdk/SDKLandingFragment;->d1(ILandroid/content/Intent;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_6
    iget-boolean p1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 145
    .line 146
    if-eqz p1, :cond_7

    .line 147
    .line 148
    iget-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->c:Ljava/lang/String;

    .line 149
    .line 150
    new-instance p2, Lkotlin/Pair;

    .line 151
    .line 152
    const-string v0, "sdk_app_name"

    .line 153
    .line 154
    invoke-direct {p2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->d:Ljava/lang/String;

    .line 158
    .line 159
    new-instance v0, Lkotlin/Pair;

    .line 160
    .line 161
    const-string v1, "sdk_app_package"

    .line 162
    .line 163
    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    filled-new-array {p2, v0}, [Lkotlin/Pair;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-static {p1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    new-instance v0, LO4/L;

    .line 179
    .line 180
    const/4 v4, 0x0

    .line 181
    const/4 v5, 0x0

    .line 182
    const/4 v1, 0x1

    .line 183
    const/4 v2, 0x0

    .line 184
    const/4 v3, -0x1

    .line 185
    move v6, v3

    .line 186
    move v7, v3

    .line 187
    move v8, v3

    .line 188
    move v9, v3

    .line 189
    invoke-direct/range {v0 .. v9}, LO4/L;-><init>(ZZIZZIIII)V

    .line 190
    .line 191
    .line 192
    const p2, 0x7f0a096f

    .line 193
    .line 194
    .line 195
    const/4 v1, 0x0

    .line 196
    invoke-virtual {p0, p2, p1, v0, v1}, LO4/w;->e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 197
    .line 198
    .line 199
    :cond_7
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0
.end method
