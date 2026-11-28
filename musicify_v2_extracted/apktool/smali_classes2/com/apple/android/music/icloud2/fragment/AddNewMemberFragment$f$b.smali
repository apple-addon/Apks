.class public final Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;->a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;

    .line 3
    .line 4
    sget v1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;->a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;->b:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz p1, :cond_4

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ne v1, v0, :cond_4

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->getAccountType()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget-object v4, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;->U18:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f$b;->c:Ljava/lang/String;

    .line 28
    .line 29
    const-string v5, "key_intent_invitee_emailid"

    .line 30
    .line 31
    if-eq v1, v4, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->getAccountType()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v4, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;->EDU_18:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 38
    .line 39
    if-ne v1, v4, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->z1()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    new-instance v7, LVb/B;

    .line 53
    .line 54
    invoke-direct {v7, v2, v0}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v4, 0x0

    .line 60
    const/16 v9, 0xac

    .line 61
    .line 62
    invoke-static/range {v2 .. v9}, Lb9/d0;->x1(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;LI/s0;Loi/l;LI/x0;I)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :cond_1
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    new-instance p1, Lkotlin/Pair;

    .line 72
    .line 73
    invoke-direct {p1, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    new-instance v1, Lkotlin/Pair;

    .line 79
    .line 80
    const-string v3, "key_intent_has_asktobuy_enabled"

    .line 81
    .line 82
    invoke-direct {v1, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sget-object v0, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->z1()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v3, Lkotlin/Pair;

    .line 92
    .line 93
    invoke-direct {v3, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    filled-new-array {p1, v1, v3}, [Lkotlin/Pair;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    if-eqz p0, :cond_2

    .line 105
    .line 106
    const-string p1, "key_intent_contact_display_name"

    .line 107
    .line 108
    invoke-virtual {v8, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    const/4 v9, 0x0

    .line 114
    const/4 v10, 0x0

    .line 115
    const v7, 0x7f0a03d0

    .line 116
    .line 117
    .line 118
    const/16 v11, 0xc

    .line 119
    .line 120
    invoke-static/range {v6 .. v11}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_3
    :goto_0
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 129
    .line 130
    new-instance v4, Lkotlin/Pair;

    .line 131
    .line 132
    const-string v6, "intent_key_family_invitee_under18"

    .line 133
    .line 134
    invoke-direct {v4, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    new-instance v1, Lkotlin/Pair;

    .line 138
    .line 139
    invoke-direct {v1, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly()Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    new-instance v3, Lkotlin/Pair;

    .line 151
    .line 152
    const-string v5, "intent_key_send_invitation_only"

    .line 153
    .line 154
    invoke-direct {v3, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    new-instance p1, Lkotlin/Pair;

    .line 158
    .line 159
    const-string v5, "intent_key_family_invitee_username"

    .line 160
    .line 161
    invoke-direct {p1, v5, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    sget-object p0, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->z1()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    new-instance v5, Lkotlin/Pair;

    .line 171
    .line 172
    invoke-direct {v5, p0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    filled-new-array {v4, v1, v3, p1, v5}, [Lkotlin/Pair;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    const v1, 0x7f0a03c1

    .line 184
    .line 185
    .line 186
    const/16 v5, 0xc

    .line 187
    .line 188
    const/4 v3, 0x0

    .line 189
    const/4 v4, 0x0

    .line 190
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->z1()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    new-instance v7, LU5/e;

    .line 199
    .line 200
    invoke-direct {v7, v2, v0}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 201
    .line 202
    .line 203
    const/4 v4, 0x0

    .line 204
    const/16 v9, 0xac

    .line 205
    .line 206
    const/4 v6, 0x0

    .line 207
    const/4 v8, 0x0

    .line 208
    invoke-static/range {v2 .. v9}, Lb9/d0;->x1(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;LI/s0;Loi/l;LI/x0;I)V

    .line 209
    .line 210
    .line 211
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0
.end method
