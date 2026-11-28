.class public final synthetic LK/k0;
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
    iput p2, p0, LK/k0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK/k0;->c:Ljava/lang/Object;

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
    .locals 11

    .line 1
    const/4 v0, 0x3

    .line 2
    iget-object v1, p0, LK/k0;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LK/k0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LK/k0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/widget/TextView;->getTextSize()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    check-cast v1, Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :pswitch_0
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 33
    .line 34
    check-cast v1, Lz0/t0;

    .line 35
    .line 36
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;

    .line 41
    .line 42
    move-object v3, v2

    .line 43
    check-cast v3, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$d;->a:[I

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    aget p0, v1, p0

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    if-eq p0, v1, :cond_1

    .line 58
    .line 59
    const/4 v0, 0x2

    .line 60
    if-ne p0, v0, :cond_0

    .line 61
    .line 62
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v8, 0x0

    .line 72
    const v5, 0x7f0a03cf

    .line 73
    .line 74
    .line 75
    const/16 v9, 0xc

    .line 76
    .line 77
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_0
    new-instance p0, Lai/n;

    .line 82
    .line 83
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 84
    .line 85
    .line 86
    throw p0

    .line 87
    :cond_1
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const/4 v2, 0x0

    .line 92
    if-eqz p0, :cond_2

    .line 93
    .line 94
    const-string v4, "key_intent_invitee_emailid"

    .line 95
    .line 96
    invoke-virtual {p0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    move-object v4, p0

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    move-object v4, v2

    .line 103
    :goto_0
    if-nez v4, :cond_3

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    const/4 v5, 0x0

    .line 111
    if-eqz p0, :cond_4

    .line 112
    .line 113
    const-string v6, "key_intent_has_asktobuy_enabled"

    .line 114
    .line 115
    invoke-virtual {p0, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-ne p0, v1, :cond_4

    .line 120
    .line 121
    move v5, v1

    .line 122
    :cond_4
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_5

    .line 127
    .line 128
    sget-object v1, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    :cond_5
    move-object v6, v2

    .line 135
    new-instance v7, LI/s0;

    .line 136
    .line 137
    invoke-direct {v7, v3, v0}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    new-instance v8, LI/t0;

    .line 141
    .line 142
    invoke-direct {v8, v3, v0}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 143
    .line 144
    .line 145
    new-instance v9, LI/x0;

    .line 146
    .line 147
    invoke-direct {v9, v3, v0}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 148
    .line 149
    .line 150
    const/16 v10, 0xc

    .line 151
    .line 152
    invoke-static/range {v3 .. v10}, Lb9/d0;->x1(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;LI/s0;Loi/l;LI/x0;I)V

    .line 153
    .line 154
    .line 155
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0

    .line 158
    :pswitch_1
    sget-object p0, Lm1/x0;->a:Lz0/T;

    .line 159
    .line 160
    check-cast v1, LK/l0;

    .line 161
    .line 162
    invoke-static {v1, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast v2, Lkotlin/jvm/internal/F;

    .line 167
    .line 168
    iput-object p0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 169
    .line 170
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0

    .line 173
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
