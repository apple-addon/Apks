.class public final Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "",
        "code",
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
.field public static final synthetic f:I


# instance fields
.field public final d:Lz0/C0;

.field public final e:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->d:Lz0/C0;

    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->e:Lz0/C0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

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
    const/4 p1, 0x1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->x1(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, "getViewLifecycleOwner(...)"

    .line 18
    .line 19
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance p2, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$b;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 13

    .line 1
    const v0, -0x6a90ca1a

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
    const v2, 0x5e4642ca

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
    new-instance v2, LSa/U;

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    invoke-direct {v2, v4}, LSa/U;-><init>(I)V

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
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->d:Lz0/C0;

    .line 47
    .line 48
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 53
    .line 54
    const v4, 0x7f140178

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    iget-object v4, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->e:Lz0/C0;

    .line 62
    .line 63
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    const v4, 0x7f140787

    .line 74
    .line 75
    .line 76
    invoke-static {p1, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    const/4 v6, 0x1

    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    check-cast v8, Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-lez v8, :cond_1

    .line 94
    .line 95
    move v8, v6

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    move v8, v0

    .line 98
    :goto_0
    const v9, 0x5e467c75

    .line 99
    .line 100
    .line 101
    invoke-interface {p1, v9}, Lz0/n;->P(I)V

    .line 102
    .line 103
    .line 104
    invoke-interface {p1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    and-int/lit8 v10, p2, 0xe

    .line 109
    .line 110
    xor-int/lit8 v10, v10, 0x6

    .line 111
    .line 112
    const/4 v11, 0x4

    .line 113
    if-le v10, v11, :cond_2

    .line 114
    .line 115
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v10

    .line 119
    if-nez v10, :cond_3

    .line 120
    .line 121
    :cond_2
    and-int/lit8 p2, p2, 0x6

    .line 122
    .line 123
    if-ne p2, v11, :cond_4

    .line 124
    .line 125
    :cond_3
    move v0, v6

    .line 126
    :cond_4
    or-int p2, v9, v0

    .line 127
    .line 128
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    or-int/2addr p2, v0

    .line 133
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-nez p2, :cond_5

    .line 138
    .line 139
    if-ne v0, v3, :cond_6

    .line 140
    .line 141
    :cond_5
    new-instance v0, Lb9/V;

    .line 142
    .line 143
    invoke-direct {v0, p0, v2, v1}, Lb9/V;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Lz0/t0;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_6
    check-cast v0, Loi/a;

    .line 150
    .line 151
    invoke-interface {p1}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    move p2, v8

    .line 155
    new-instance v8, La9/i;

    .line 156
    .line 157
    invoke-direct {v8, v4, p2, v0}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 158
    .line 159
    .line 160
    new-instance p2, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;

    .line 161
    .line 162
    invoke-direct {p2, p0, v2, v1}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Lz0/t0;)V

    .line 163
    .line 164
    .line 165
    const p0, 0x2e712c00

    .line 166
    .line 167
    .line 168
    invoke-static {p0, v6, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 169
    .line 170
    .line 171
    move-result-object v9

    .line 172
    const/16 v12, 0x12

    .line 173
    .line 174
    const/4 v6, 0x0

    .line 175
    const/high16 v11, 0x30000

    .line 176
    .line 177
    move-object v10, p1

    .line 178
    invoke-static/range {v5 .. v12}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v10}, Lz0/n;->J()V

    .line 182
    .line 183
    .line 184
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
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->x1(Z)V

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
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->x1(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final x1(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->e:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final y1(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->e:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :cond_1
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->x1(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "getViewLifecycleOwner(...)"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$c;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$c;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x3

    .line 47
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 48
    .line 49
    .line 50
    return-void
.end method
