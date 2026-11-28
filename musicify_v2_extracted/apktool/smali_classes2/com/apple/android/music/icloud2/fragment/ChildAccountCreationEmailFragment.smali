.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;",
        "Lb9/b;",
        "<init>",
        "()V",
        "",
        "localPart",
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
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->e:Lz0/C0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final s1(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x1dd2afce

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
    const v2, 0x70603464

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
    new-instance v2, LSa/G;

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-direct {v2, v4}, LSa/G;-><init>(I)V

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
    const v2, 0x7f140169

    .line 47
    .line 48
    .line 49
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->e:Lz0/C0;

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
    const v2, 0x7f140787

    .line 66
    .line 67
    .line 68
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const v5, 0x706050e3

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 76
    .line 77
    .line 78
    and-int/lit8 v5, p2, 0xe

    .line 79
    .line 80
    xor-int/lit8 v5, v5, 0x6

    .line 81
    .line 82
    const/4 v7, 0x1

    .line 83
    const/4 v8, 0x4

    .line 84
    if-le v5, v8, :cond_1

    .line 85
    .line 86
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-nez v5, :cond_2

    .line 91
    .line 92
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 93
    .line 94
    if-ne p2, v8, :cond_3

    .line 95
    .line 96
    :cond_2
    move v0, v7

    .line 97
    :cond_3
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    or-int/2addr p2, v0

    .line 102
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-nez p2, :cond_4

    .line 107
    .line 108
    if-ne v0, v3, :cond_5

    .line 109
    .line 110
    :cond_4
    new-instance v0, Lb9/i;

    .line 111
    .line 112
    const/4 p2, 0x0

    .line 113
    invoke-direct {v0, p0, p2, v1}, Lb9/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    check-cast v0, Loi/a;

    .line 120
    .line 121
    invoke-interface {p1}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    move p2, v7

    .line 125
    new-instance v7, La9/i;

    .line 126
    .line 127
    invoke-direct {v7, v2, p2, v0}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 128
    .line 129
    .line 130
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment$a;

    .line 131
    .line 132
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;Lz0/t0;)V

    .line 133
    .line 134
    .line 135
    const p0, -0x443373b4

    .line 136
    .line 137
    .line 138
    invoke-static {p0, p2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    const/16 v11, 0x12

    .line 143
    .line 144
    const/4 v5, 0x0

    .line 145
    const/high16 v10, 0x30000

    .line 146
    .line 147
    move-object v9, p1

    .line 148
    invoke-static/range {v4 .. v11}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v9}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 3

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
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->e:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    move-object v0, p1

    .line 18
    check-cast v0, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/apple/android/music/common/viewmodel/a$g;->b:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    :cond_0
    const p1, 0x7f1404b6

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const v0, 0x7f1404b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, LBa/k0;

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-direct {v1, v2}, LBa/k0;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1, v0, v1}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final z1(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-string v1, "@icloud.com"

    .line 17
    .line 18
    invoke-static {p1, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v1, LZ8/a;

    .line 23
    .line 24
    sget-object v2, LZ8/a$c;->ICLOUD_EMAIL:LZ8/a$c;

    .line 25
    .line 26
    invoke-direct {v1, v2}, LZ8/a;-><init>(LZ8/a$c;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1}, LZ8/a;->a(Ljava/lang/String;)LZ8/a$b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    const/4 v1, -0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object v2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment$b;->a:[I

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    aget v1, v2, v1

    .line 44
    .line 45
    :goto_0
    const/4 v2, 0x1

    .line 46
    if-eq v1, v2, :cond_3

    .line 47
    .line 48
    const/4 p1, 0x2

    .line 49
    if-eq v1, p1, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    const p1, 0x7f1404c0

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const v0, 0x7f1404bf

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, LBa/k0;

    .line 67
    .line 68
    const/4 v2, 0x1

    .line 69
    invoke-direct {v1, v2}, LBa/k0;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1, v0, v1}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    iput-object p1, v1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

    .line 83
    .line 84
    :cond_4
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-nez p1, :cond_5

    .line 89
    .line 90
    :goto_1
    return-void

    .line 91
    :cond_5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v1, "getViewLifecycleOwner(...)"

    .line 101
    .line 102
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    new-instance v1, Lb9/k;

    .line 110
    .line 111
    const/4 v2, 0x0

    .line 112
    invoke-direct {v1, p0, p1, v2}, Lb9/k;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V

    .line 113
    .line 114
    .line 115
    const/4 p0, 0x3

    .line 116
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 117
    .line 118
    .line 119
    return-void
.end method
