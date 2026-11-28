.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0007\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;",
        "Lb9/b;",
        "<init>",
        "()V",
        "",
        "password",
        "confirmPassword",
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
.field public final e:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb9/b;-><init>()V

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
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->e:Lz0/C0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final s1(Lz0/n;I)V
    .locals 13

    .line 1
    const v0, -0x67a23ebc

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
    const v2, -0x6602cc43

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
    new-instance v2, LUa/S;

    .line 25
    .line 26
    const/4 v4, 0x3

    .line 27
    invoke-direct {v2, v4}, LUa/S;-><init>(I)V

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
    new-array v2, v0, [Ljava/lang/Object;

    .line 47
    .line 48
    const v5, -0x6602c363

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    if-ne v5, v3, :cond_1

    .line 59
    .line 60
    new-instance v5, Lb9/o;

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    invoke-direct {v5, v6}, Lb9/o;-><init>(I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    check-cast v5, Loi/a;

    .line 70
    .line 71
    invoke-interface {p1}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    invoke-static {v2, v5, p1, v4}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Lz0/t0;

    .line 79
    .line 80
    const v4, 0x7f14016f

    .line 81
    .line 82
    .line 83
    invoke-static {p1, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    iget-object v4, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->e:Lz0/C0;

    .line 88
    .line 89
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    const v4, 0x7f140787

    .line 100
    .line 101
    .line 102
    invoke-static {p1, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    const v6, -0x6602a6b4

    .line 107
    .line 108
    .line 109
    invoke-interface {p1, v6}, Lz0/n;->P(I)V

    .line 110
    .line 111
    .line 112
    and-int/lit8 v6, p2, 0xe

    .line 113
    .line 114
    xor-int/lit8 v6, v6, 0x6

    .line 115
    .line 116
    const/4 v8, 0x1

    .line 117
    const/4 v9, 0x4

    .line 118
    if-le v6, v9, :cond_2

    .line 119
    .line 120
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-nez v6, :cond_3

    .line 125
    .line 126
    :cond_2
    and-int/lit8 p2, p2, 0x6

    .line 127
    .line 128
    if-ne p2, v9, :cond_4

    .line 129
    .line 130
    :cond_3
    move v0, v8

    .line 131
    :cond_4
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    or-int/2addr p2, v0

    .line 136
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    or-int/2addr p2, v0

    .line 141
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-nez p2, :cond_5

    .line 146
    .line 147
    if-ne v0, v3, :cond_6

    .line 148
    .line 149
    :cond_5
    new-instance v0, Lb9/p;

    .line 150
    .line 151
    invoke-direct {v0, p0, v1, v2}, Lb9/p;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;Lz0/t0;Lz0/t0;)V

    .line 152
    .line 153
    .line 154
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    check-cast v0, Loi/a;

    .line 158
    .line 159
    invoke-interface {p1}, Lz0/n;->J()V

    .line 160
    .line 161
    .line 162
    move p0, v8

    .line 163
    new-instance v8, La9/i;

    .line 164
    .line 165
    invoke-direct {v8, v4, p0, v0}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 166
    .line 167
    .line 168
    new-instance p2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment$a;

    .line 169
    .line 170
    invoke-direct {p2, v1, v2}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment$a;-><init>(Lz0/t0;Lz0/t0;)V

    .line 171
    .line 172
    .line 173
    const v0, -0x2bfdfe22

    .line 174
    .line 175
    .line 176
    invoke-static {v0, p0, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    const/16 v12, 0x12

    .line 181
    .line 182
    const/4 v6, 0x0

    .line 183
    const/high16 v11, 0x30000

    .line 184
    .line 185
    move-object v10, p1

    .line 186
    invoke-static/range {v5 .. v12}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v10}, Lz0/n;->J()V

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->e:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
