.class public final Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "",
        "password",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic e:I


# instance fields
.field public final d:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->d:Lz0/C0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final A1(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->d:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->x1()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x1

    .line 30
    invoke-virtual {p0, v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->z1(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "getViewLifecycleOwner(...)"

    .line 38
    .line 39
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-direct {v2, p0, v0, p1, v3}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x3

    .line 53
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_0
    return-void
.end method

.method public final e1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lb9/Z;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Le/i;->m0()Le/y;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, LCk/i0;

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    invoke-direct {v0, p0, v1}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1, p2, v0}, LL0/a;->f(Le/y;Landroidx/lifecycle/C;Loi/l;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x79c7aad0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v1, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const v2, 0x5002ed65

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 21
    .line 22
    if-ne v2, v3, :cond_0

    .line 23
    .line 24
    new-instance v2, LRb/i;

    .line 25
    .line 26
    const/4 v4, 0x3

    .line 27
    invoke-direct {v2, v4}, LRb/i;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    check-cast v2, Loi/a;

    .line 34
    .line 35
    invoke-interface {p1}, Lz0/n;->J()V

    .line 36
    .line 37
    .line 38
    const/16 v4, 0x30

    .line 39
    .line 40
    invoke-static {v1, v2, p1, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lz0/t0;

    .line 45
    .line 46
    const v2, 0x7f140178

    .line 47
    .line 48
    .line 49
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->d:Lz0/C0;

    .line 54
    .line 55
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->y1()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    const v2, 0x7f140374

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const v2, 0x7f140787

    .line 76
    .line 77
    .line 78
    :goto_0
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const v5, 0x500313d3

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    and-int/lit8 v5, p2, 0xe

    .line 89
    .line 90
    xor-int/lit8 v5, v5, 0x6

    .line 91
    .line 92
    const/4 v7, 0x1

    .line 93
    const/4 v8, 0x4

    .line 94
    if-le v5, v8, :cond_2

    .line 95
    .line 96
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_3

    .line 101
    .line 102
    :cond_2
    and-int/lit8 p2, p2, 0x6

    .line 103
    .line 104
    if-ne p2, v8, :cond_4

    .line 105
    .line 106
    :cond_3
    move v0, v7

    .line 107
    :cond_4
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    or-int/2addr p2, v0

    .line 112
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-nez p2, :cond_5

    .line 117
    .line 118
    if-ne v0, v3, :cond_6

    .line 119
    .line 120
    :cond_5
    new-instance v0, LSa/c0;

    .line 121
    .line 122
    const/4 p2, 0x1

    .line 123
    invoke-direct {v0, p0, p2, v1}, LSa/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_6
    check-cast v0, Loi/a;

    .line 130
    .line 131
    invoke-interface {p1}, Lz0/n;->J()V

    .line 132
    .line 133
    .line 134
    move p2, v7

    .line 135
    new-instance v7, La9/i;

    .line 136
    .line 137
    invoke-direct {v7, v2, p2, v0}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 138
    .line 139
    .line 140
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;

    .line 141
    .line 142
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Lz0/t0;)V

    .line 143
    .line 144
    .line 145
    const p0, 0x5fd7914a

    .line 146
    .line 147
    .line 148
    invoke-static {p0, p2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    const/16 v11, 0x12

    .line 153
    .line 154
    const/4 v5, 0x0

    .line 155
    const/high16 v10, 0x30000

    .line 156
    .line 157
    move-object v9, p1

    .line 158
    invoke-static/range {v4 .. v11}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v9}, Lz0/n;->J()V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->z1(Z)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->z1(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final x1()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const-string v0, "key_intent_invitee_emailid"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final y1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string v1, "key_is_icloud_enter_password_confirm_activity"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne p0, v1, :cond_0

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    return v0
.end method

.method public final z1(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->d:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
