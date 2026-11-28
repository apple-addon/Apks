.class public final synthetic LSa/c0;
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
    iput p2, p0, LSa/c0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/c0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSa/c0;->c:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget-object v0, p0, LSa/c0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LSa/c0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSa/c0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 11
    .line 12
    move-object v3, v1

    .line 13
    check-cast v3, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 14
    .line 15
    invoke-virtual {v3}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->y1()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_8

    .line 20
    .line 21
    iget-object p0, v3, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->d:Lz0/C0;

    .line 22
    .line 23
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->x1()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const/4 v0, 0x0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    const-string v1, "key_intent_inline_contact_pwd"

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    move-object v5, p0

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object v5, v0

    .line 57
    :goto_0
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    sget-object v1, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    move-object v6, p0

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    move-object v6, v0

    .line 72
    :goto_1
    if-eqz v4, :cond_9

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-nez p0, :cond_3

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    if-eqz v5, :cond_9

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    if-eqz v6, :cond_9

    .line 91
    .line 92
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-nez p0, :cond_5

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const-string v1, "key_intent_has_asktobuy_enabled"

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    const/4 v7, 0x1

    .line 107
    if-eqz p0, :cond_6

    .line 108
    .line 109
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-ne p0, v7, :cond_6

    .line 114
    .line 115
    move v8, v7

    .line 116
    goto :goto_2

    .line 117
    :cond_6
    move v8, v2

    .line 118
    :goto_2
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-eqz p0, :cond_7

    .line 123
    .line 124
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    if-ne p0, v7, :cond_7

    .line 129
    .line 130
    move v2, v7

    .line 131
    :cond_7
    invoke-virtual {v3, v7}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->z1(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    const-string v1, "getViewLifecycleOwner(...)"

    .line 139
    .line 140
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    move v7, v2

    .line 148
    new-instance v2, Lb9/f0;

    .line 149
    .line 150
    const/4 v9, 0x0

    .line 151
    invoke-direct/range {v2 .. v9}, Lb9/f0;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V

    .line 152
    .line 153
    .line 154
    const/4 v1, 0x3

    .line 155
    invoke-static {p0, v0, v0, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_8
    check-cast v0, Lz0/t0;

    .line 160
    .line 161
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    check-cast p0, Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v3, p0}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->A1(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :cond_9
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0

    .line 173
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 174
    .line 175
    check-cast v1, Loi/l;

    .line 176
    .line 177
    invoke-static {v1, v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->q(Loi/l;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    return-object p0

    .line 182
    nop

    .line 183
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
