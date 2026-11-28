.class public final Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;",
        "state",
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
.field public final d:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$e;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$e;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$f;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$f;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$e;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$g;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$g;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$h;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$h;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$i;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$i;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->d:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method

.method public static final x1(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lb9/I;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, Lb9/I;

    .line 10
    .line 11
    iget v1, v0, Lb9/I;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lb9/I;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lb9/I;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, Lb9/I;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, Lb9/I;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, Lb9/I;->d:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lb9/I;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object p2, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$c;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$c;

    .line 57
    .line 58
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_7

    .line 63
    .line 64
    sget-object p2, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$a;

    .line 65
    .line 66
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_5

    .line 71
    .line 72
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 73
    .line 74
    iput-object p0, v0, Lb9/I;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 75
    .line 76
    iput v3, v0, Lb9/I;->d:I

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 86
    .line 87
    sget-object v2, Lja/a1;->x:LO2/e$a;

    .line 88
    .line 89
    invoke-virtual {p1, v2, p2, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-ne p2, v1, :cond_3

    .line 94
    .line 95
    return-object v1

    .line 96
    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 109
    .line 110
    new-instance p1, Lkotlin/Pair;

    .line 111
    .line 112
    const-string p2, "key_navigate_to_family_info"

    .line 113
    .line 114
    invoke-direct {p1, p2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    filled-new-array {p1}, [Lkotlin/Pair;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const v1, 0x7f0a03d1

    .line 126
    .line 127
    .line 128
    const/16 v5, 0xc

    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_5
    instance-of p2, p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$b;

    .line 141
    .line 142
    if-eqz p2, :cond_6

    .line 143
    .line 144
    check-cast p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$b;

    .line 145
    .line 146
    iget-object p2, p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$b;->a:Ljava/lang/String;

    .line 147
    .line 148
    new-instance v0, LG5/h;

    .line 149
    .line 150
    const/4 v1, 0x3

    .line 151
    invoke-direct {v0, v1}, LG5/h;-><init>(I)V

    .line 152
    .line 153
    .line 154
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b$b;->b:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {p0, p2, p1, v0}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_6
    new-instance p0, Lai/n;

    .line 161
    .line 162
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 163
    .line 164
    .line 165
    throw p0

    .line 166
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0
.end method


# virtual methods
.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance v0, LC2/h;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LC2/h;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "requestkey_verifyCVV"

    .line 23
    .line 24
    invoke-virtual {p1, v1, p2, v0}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string p2, "getViewLifecycleOwner(...)"

    .line 32
    .line 33
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Lb9/G;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-direct {v0, p0, v1}, Lb9/G;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x3

    .line 47
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance p2, Lb9/H;

    .line 62
    .line 63
    invoke-direct {p2, p0, v1}, Lb9/H;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, v1, v1, p2, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v9, p1

    .line 2
    .line 3
    const v0, 0x506f72e4

    .line 4
    .line 5
    .line 6
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getState()LQj/x0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 18
    .line 19
    .line 20
    move-result-object v12

    .line 21
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a:Ljava/util/List;

    .line 28
    .line 29
    const v1, -0x23efa7c3

    .line 30
    .line 31
    .line 32
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 46
    .line 47
    if-ne v1, v0, :cond_1

    .line 48
    .line 49
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 58
    .line 59
    iget-object v1, v1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a:Ljava/util/List;

    .line 60
    .line 61
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$b;

    .line 62
    .line 63
    const-string v7, "openMemberDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$Member;)V"

    .line 64
    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v3, 0x1

    .line 67
    const-class v5, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 68
    .line 69
    const-string v6, "openMemberDetails"

    .line 70
    .line 71
    move-object/from16 v4, p0

    .line 72
    .line 73
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    new-instance v13, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$c;

    .line 77
    .line 78
    const-string v18, "openPendingInviteDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$PendingInvite;)V"

    .line 79
    .line 80
    const/16 v19, 0x0

    .line 81
    .line 82
    const/4 v14, 0x1

    .line 83
    const-class v16, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 84
    .line 85
    const-string v17, "openPendingInviteDetails"

    .line 86
    .line 87
    move-object/from16 v15, p0

    .line 88
    .line 89
    invoke-direct/range {v13 .. v19}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 90
    .line 91
    .line 92
    move-object v3, v13

    .line 93
    new-instance v13, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$d;

    .line 94
    .line 95
    const-string v18, "onAddMemberClicked()V"

    .line 96
    .line 97
    const/16 v19, 0x0

    .line 98
    .line 99
    const/4 v14, 0x0

    .line 100
    const-class v16, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 101
    .line 102
    const-string v17, "onAddMemberClicked"

    .line 103
    .line 104
    move-object/from16 v15, p0

    .line 105
    .line 106
    invoke-direct/range {v13 .. v19}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1, v2, v3, v13}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getPreferenceItems(Ljava/util/List;Loi/l;Loi/l;Loi/a;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-interface {v9, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_1
    move-object v0, v1

    .line 117
    check-cast v0, Ljava/util/List;

    .line 118
    .line 119
    invoke-interface {v9}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 123
    .line 124
    const/high16 v2, 0x3f800000    # 1.0f

    .line 125
    .line 126
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 131
    .line 132
    const/4 v13, 0x0

    .line 133
    invoke-static {v2, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-interface {v9}, Lz0/n;->m()J

    .line 138
    .line 139
    .line 140
    move-result-wide v3

    .line 141
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 154
    .line 155
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 159
    .line 160
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    const/4 v14, 0x0

    .line 165
    if-eqz v6, :cond_4

    .line 166
    .line 167
    invoke-interface {v9}, Lz0/n;->G()V

    .line 168
    .line 169
    .line 170
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    if-eqz v6, :cond_2

    .line 175
    .line 176
    invoke-interface {v9, v5}, Lz0/n;->H(Loi/a;)V

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_2
    invoke-interface {v9}, Lz0/n;->r()V

    .line 181
    .line 182
    .line 183
    :goto_0
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 184
    .line 185
    invoke-static {v2, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 189
    .line 190
    invoke-static {v4, v2, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 198
    .line 199
    invoke-static {v9, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 200
    .line 201
    .line 202
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 203
    .line 204
    invoke-static {v9, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 205
    .line 206
    .line 207
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 208
    .line 209
    invoke-static {v1, v2, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getSettingsManager()Lja/E0;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    const v2, 0x7f140972

    .line 221
    .line 222
    .line 223
    invoke-static {v9, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;

    .line 228
    .line 229
    move-object/from16 v15, p0

    .line 230
    .line 231
    invoke-direct {v2, v15, v12}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lz0/t0;)V

    .line 232
    .line 233
    .line 234
    const v3, 0x67dcb6e2

    .line 235
    .line 236
    .line 237
    const/4 v15, 0x1

    .line 238
    invoke-static {v3, v15, v2, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    const/4 v6, 0x0

    .line 243
    const/4 v7, 0x0

    .line 244
    const/4 v2, 0x0

    .line 245
    const/4 v3, 0x0

    .line 246
    const/4 v5, 0x0

    .line 247
    const/high16 v10, 0x6000000

    .line 248
    .line 249
    const/16 v11, 0xec

    .line 250
    .line 251
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 252
    .line 253
    .line 254
    const v0, -0x18e277a6

    .line 255
    .line 256
    .line 257
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 265
    .line 266
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->c:Z

    .line 267
    .line 268
    if-eqz v0, :cond_3

    .line 269
    .line 270
    invoke-static {v14, v9, v13, v15}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 271
    .line 272
    .line 273
    :cond_3
    invoke-interface {v9}, Lz0/n;->J()V

    .line 274
    .line 275
    .line 276
    invoke-interface {v9}, Lz0/n;->u()V

    .line 277
    .line 278
    .line 279
    invoke-interface {v9}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 284
    .line 285
    .line 286
    throw v14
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
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/a$f;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final y1(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;)Landroid/os/Bundle;
    .locals 7

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a:Ljava/util/List;

    .line 6
    .line 7
    check-cast v2, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance v3, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    instance-of v5, v4, Lcom/apple/android/music/icloud2/model/a$b;

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const/4 v4, 0x0

    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    move-object v5, v3

    .line 52
    check-cast v5, Lcom/apple/android/music/icloud2/model/a$b;

    .line 53
    .line 54
    iget-wide v5, v5, Lcom/apple/android/music/icloud2/model/a$b;->a:J

    .line 55
    .line 56
    cmp-long v5, v5, v0

    .line 57
    .line 58
    if-nez v5, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    move-object v3, v4

    .line 62
    :goto_1
    check-cast v3, Lcom/apple/android/music/icloud2/model/a$b;

    .line 63
    .line 64
    if-eqz v3, :cond_4

    .line 65
    .line 66
    iget-object v0, v3, Lcom/apple/android/music/icloud2/model/a$b;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 67
    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    move-object v0, v4

    .line 76
    :goto_2
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getOrganizerDsid()Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_5

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 87
    .line 88
    .line 89
    move-result-wide v1

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    const-wide/16 v1, 0x0

    .line 92
    .line 93
    :goto_3
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    new-instance v1, Lkotlin/Pair;

    .line 98
    .line 99
    const-string v2, "key_icloud_is_family_organizer_dsid"

    .line 100
    .line 101
    invoke-direct {v1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lcom/apple/android/music/utils/G;->d:Ljava/lang/String;

    .line 105
    .line 106
    iget-boolean p1, p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->d:Z

    .line 107
    .line 108
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    new-instance v2, Lkotlin/Pair;

    .line 113
    .line 114
    invoke-direct {v2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    :cond_6
    if-nez v4, :cond_7

    .line 124
    .line 125
    const-string v4, ""

    .line 126
    .line 127
    :cond_7
    new-instance p0, Lkotlin/Pair;

    .line 128
    .line 129
    const-string p1, "key_intent_viewing_member_ageclassififcation"

    .line 130
    .line 131
    invoke-direct {p0, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    filled-new-array {v1, v2, p0}, [Lkotlin/Pair;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0
.end method

.method public final z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->d:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 8
    .line 9
    return-object p0
.end method
