.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;",
        "Lb9/b;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;",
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
.field public static final synthetic f:I


# instance fields
.field public final e:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lb9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$e;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$e;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$f;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$f;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$e;)V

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
    const-class v2, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$g;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$g;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$h;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$h;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$i;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$i;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final s1(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x7a4364f0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->getState()LQj/x0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    const v1, 0x104724b

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    if-ne v3, v4, :cond_1

    .line 40
    .line 41
    :cond_0
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$a;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    check-cast v3, Loi/p;

    .line 51
    .line 52
    invoke-interface {p1}, Lz0/n;->J()V

    .line 53
    .line 54
    .line 55
    invoke-static {v0, v3, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 56
    .line 57
    .line 58
    const v0, 0x7f140170

    .line 59
    .line 60
    .line 61
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 70
    .line 71
    iget-boolean v10, v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->d:Z

    .line 72
    .line 73
    const v0, 0x7f140787

    .line 74
    .line 75
    .line 76
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v11

    .line 80
    const v0, 0x10491a7

    .line 81
    .line 82
    .line 83
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-nez v0, :cond_2

    .line 95
    .line 96
    if-ne v1, v4, :cond_3

    .line 97
    .line 98
    :cond_2
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$b;

    .line 99
    .line 100
    const-string v5, "onNext()V"

    .line 101
    .line 102
    const/4 v6, 0x0

    .line 103
    const/4 v1, 0x0

    .line 104
    const-class v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 105
    .line 106
    const-string v4, "onNext"

    .line 107
    .line 108
    move-object v2, p0

    .line 109
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    move-object v1, v0

    .line 116
    :cond_3
    check-cast v1, Lvi/g;

    .line 117
    .line 118
    invoke-interface {p1}, Lz0/n;->J()V

    .line 119
    .line 120
    .line 121
    check-cast v1, Loi/a;

    .line 122
    .line 123
    new-instance v3, La9/i;

    .line 124
    .line 125
    const/4 v0, 0x1

    .line 126
    invoke-direct {v3, v11, v0, v1}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 127
    .line 128
    .line 129
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;

    .line 130
    .line 131
    invoke-direct {v1, p0, v8}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;Lz0/t0;)V

    .line 132
    .line 133
    .line 134
    const v2, 0x69531d2a

    .line 135
    .line 136
    .line 137
    invoke-static {v2, v0, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    const/16 v7, 0x12

    .line 142
    .line 143
    const/4 v1, 0x0

    .line 144
    const/high16 v6, 0x30000

    .line 145
    .line 146
    move-object v5, p1

    .line 147
    move-object v0, v9

    .line 148
    move v2, v10

    .line 149
    invoke-static/range {v0 .. v7}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 150
    .line 151
    .line 152
    invoke-interface {p1}, Lz0/n;->J()V

    .line 153
    .line 154
    .line 155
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
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->onLoadFailed()V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 14
    .line 15
    .line 16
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
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->onLoadFailed()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
