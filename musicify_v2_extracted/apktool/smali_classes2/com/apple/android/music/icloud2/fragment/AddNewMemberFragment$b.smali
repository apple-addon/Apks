.class public final Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$2$1"
    f = "AddNewMemberFragment.kt"
    l = {
        0x7c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:LT0/A;

.field public final synthetic f:Lp1/a1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;LT0/A;Lp1/a1;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->d:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->e:LT0/A;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->f:Lp1/a1;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->d:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->e:LT0/A;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->f:Lp1/a1;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;LT0/A;Lp1/a1;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->b:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->c:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    sget v1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->d:Lz0/t0;

    .line 38
    .line 39
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 44
    .line 45
    iget-boolean v1, v1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->getNeedsSearchFieldFocus()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    new-instance v1, LK/a0;

    .line 66
    .line 67
    const/4 v4, 0x4

    .line 68
    invoke-direct {v1, v4}, LK/a0;-><init>(I)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->b:Ljava/lang/Object;

    .line 72
    .line 73
    iput v3, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->a:I

    .line 74
    .line 75
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1}, Lz0/m0;->a(Lei/e;)Lz0/k0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-interface {p1, v1, p0}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_4

    .line 88
    .line 89
    return-object v0

    .line 90
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->e:LT0/A;

    .line 91
    .line 92
    :try_start_0
    invoke-static {p1}, LT0/A;->a(LT0/A;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 97
    .line 98
    .line 99
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    goto :goto_1

    .line 101
    :catchall_0
    move-exception p1

    .line 102
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    :goto_1
    instance-of v0, p1, Lai/q$a;

    .line 107
    .line 108
    if-nez v0, :cond_5

    .line 109
    .line 110
    move-object v0, p1

    .line 111
    check-cast v0, Ljava/lang/Boolean;

    .line 112
    .line 113
    sget v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->onSearchFieldFocused()V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;->f:Lp1/a1;

    .line 123
    .line 124
    if-eqz p0, :cond_5

    .line 125
    .line 126
    invoke-interface {p0}, Lp1/a1;->a()V

    .line 127
    .line 128
    .line 129
    :cond_5
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-eqz p0, :cond_6

    .line 134
    .line 135
    sget p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 136
    .line 137
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0
.end method
