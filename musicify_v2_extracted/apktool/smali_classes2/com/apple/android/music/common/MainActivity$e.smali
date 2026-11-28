.class public final Lcom/apple/android/music/common/MainActivity$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainActivity;->l1()V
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
        "Lai/q<",
        "+",
        "Landroid/graphics/drawable/Drawable;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$profileImageDeferred$1"
    f = "MainActivity.kt"
    l = {
        0x353,
        0x353
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/Account;

.field public final synthetic e:Lcom/apple/android/music/common/MainActivity;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/storeapi/model/Account;Lcom/apple/android/music/common/MainActivity;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/Account;",
            "Lcom/apple/android/music/common/MainActivity;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/MainActivity$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivity$e;->d:Lcom/apple/android/music/storeapi/model/Account;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/MainActivity$e;->e:Lcom/apple/android/music/common/MainActivity;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/common/MainActivity$e;->f:I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/common/MainActivity$e;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity$e;->e:Lcom/apple/android/music/common/MainActivity;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/common/MainActivity$e;->f:I

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity$e;->d:Lcom/apple/android/music/storeapi/model/Account;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/common/MainActivity$e;-><init>(Lcom/apple/android/music/storeapi/model/Account;Lcom/apple/android/music/common/MainActivity;ILkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/common/MainActivity$e;->c:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/MainActivity$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/MainActivity$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainActivity$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/MainActivity$e;->b:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    iget v1, p0, Lcom/apple/android/music/common/MainActivity$e;->a:I

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/common/MainActivity$e;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v3, Lcom/apple/android/music/common/MainActivity;

    .line 30
    .line 31
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivity$e;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LNj/G;

    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivity$e;->d:Lcom/apple/android/music/storeapi/model/Account;

    .line 43
    .line 44
    :try_start_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    invoke-interface {v1, v4, v5}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 57
    .line 58
    .line 59
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 60
    iget-object v4, p0, Lcom/apple/android/music/common/MainActivity$e;->e:Lcom/apple/android/music/common/MainActivity;

    .line 61
    .line 62
    iget v5, p0, Lcom/apple/android/music/common/MainActivity$e;->f:I

    .line 63
    .line 64
    if-nez v1, :cond_4

    .line 65
    .line 66
    :try_start_3
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 70
    .line 71
    .line 72
    move-result-wide v6

    .line 73
    iput-object v4, p0, Lcom/apple/android/music/common/MainActivity$e;->c:Ljava/lang/Object;

    .line 74
    .line 75
    iput v5, p0, Lcom/apple/android/music/common/MainActivity$e;->a:I

    .line 76
    .line 77
    iput v3, p0, Lcom/apple/android/music/common/MainActivity$e;->b:I

    .line 78
    .line 79
    invoke-static {v6, v7, p0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-ne p1, v0, :cond_3

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move-object v3, v4

    .line 87
    move v1, v5

    .line 88
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 89
    .line 90
    move v5, v1

    .line 91
    move-object v4, v3

    .line 92
    move-object v1, p1

    .line 93
    :cond_4
    const/4 p1, 0x0

    .line 94
    if-eqz v1, :cond_6

    .line 95
    .line 96
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivity$e;->c:Ljava/lang/Object;

    .line 97
    .line 98
    iput v2, p0, Lcom/apple/android/music/common/MainActivity$e;->b:I

    .line 99
    .line 100
    invoke-static {v1, v4, v5, v5, p0}, Lcom/apple/android/music/utils/ExtensionsKt;->i(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/apple/android/music/common/MainActivity;IILgi/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-ne p1, v0, :cond_5

    .line 105
    .line 106
    :goto_1
    return-object v0

    .line 107
    :cond_5
    :goto_2
    check-cast p1, Landroid/graphics/drawable/Drawable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :catchall_0
    move-exception p0

    .line 111
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    :cond_6
    :goto_3
    new-instance p0, Lai/q;

    .line 116
    .line 117
    invoke-direct {p0, p1}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-object p0
.end method
