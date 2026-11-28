.class public final synthetic LW/u;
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
    iput p2, p0, LW/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LW/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LW/u;->c:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LW/u;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LW/u;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LW/u;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lz0/S;

    .line 11
    .line 12
    const-string p0, "$this$DisposableEffect"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Loa/e;

    .line 18
    .line 19
    check-cast v1, Lz0/t0;

    .line 20
    .line 21
    invoke-direct {p0, v1}, Loa/e;-><init>(Lz0/t0;)V

    .line 22
    .line 23
    .line 24
    check-cast v0, Landroidx/lifecycle/C;

    .line 25
    .line 26
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Loa/f$e;

    .line 34
    .line 35
    invoke-direct {p1, v0, p0}, Loa/f$e;-><init>(Landroidx/lifecycle/C;Loa/e;)V

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_0
    check-cast p1, Lmh/o;

    .line 40
    .line 41
    const-string p0, "$this$hazeEffect"

    .line 42
    .line 43
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lla/b;->a:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p1}, Lmh/o;->G1()V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Lmh/o;->J0()V

    .line 52
    .line 53
    .line 54
    check-cast v0, Lmh/p;

    .line 55
    .line 56
    invoke-interface {p1, v0}, Lmh/o;->j1(Lmh/p;)V

    .line 57
    .line 58
    .line 59
    check-cast v1, LV0/d0;

    .line 60
    .line 61
    const-string p0, "brush"

    .line 62
    .line 63
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, Lmh/q$a;

    .line 67
    .line 68
    invoke-direct {p0, v1}, Lmh/q$a;-><init>(LV0/v;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p1, p0}, Lmh/o;->l0(Lmh/q$a;)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 78
    .line 79
    const-string p0, "it"

    .line 80
    .line 81
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    check-cast v1, Lz0/t0;

    .line 85
    .line 86
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    check-cast v0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const/4 p1, 0x1

    .line 96
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setHasProfileChanged(Z)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_2
    check-cast p1, LY5/b$b$b;

    .line 103
    .line 104
    const-string p0, "error"

    .line 105
    .line 106
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p1, LY5/b$b$b;->b:Li6/e;

    .line 110
    .line 111
    iget-object p0, p0, Li6/e;->c:Ljava/lang/Throwable;

    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    check-cast v1, Lz0/t0;

    .line 117
    .line 118
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    check-cast p0, Ljava/lang/String;

    .line 123
    .line 124
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 125
    .line 126
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {v0}, Lcom/apple/android/music/common/N;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    if-nez p0, :cond_0

    .line 145
    .line 146
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    if-nez p0, :cond_0

    .line 151
    .line 152
    sget-object p0, Li7/j;->INSTANCE:Li7/j;

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Li7/j;->v(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :pswitch_3
    check-cast p1, LI/c;

    .line 161
    .line 162
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Ljava/lang/Number;

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    check-cast v0, LY0/e;

    .line 173
    .line 174
    invoke-virtual {v0, p0}, LY0/e;->h(F)V

    .line 175
    .line 176
    .line 177
    check-cast v1, LW/s;

    .line 178
    .line 179
    iget-object p0, v1, LW/s;->c:LN5/P;

    .line 180
    .line 181
    invoke-virtual {p0}, LN5/P;->invoke()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
