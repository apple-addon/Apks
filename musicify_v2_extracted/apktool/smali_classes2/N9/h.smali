.class public final LN9/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LN9/h;

.field public static final b:Lcom/apple/android/music/navigation/deeplink/j;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v2, LN9/h;

    .line 2
    .line 3
    invoke-direct {v2}, LN9/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v2, LN9/h;->a:LN9/h;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, LN9/h;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    new-instance v7, Lcom/apple/android/music/navigation/deeplink/j;

    .line 20
    .line 21
    const-string v0, "/lyrics/{id}"

    .line 22
    .line 23
    filled-new-array {v0}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    move-object v9, v7

    .line 28
    sget-object v7, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 29
    .line 30
    new-instance v10, LN9/a;

    .line 31
    .line 32
    new-instance v0, LN9/h$a;

    .line 33
    .line 34
    const-string v5, "handleLyricsShareUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V"

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v1, 0x2

    .line 38
    const-class v3, LN9/h;

    .line 39
    .line 40
    const-string v4, "handleLyricsShareUri"

    .line 41
    .line 42
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    new-instance v1, LI/X0;

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-direct {v1, v2}, LI/X0;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v10, v1, v0}, LN9/a;-><init>(Loi/l;Loi/p;)V

    .line 52
    .line 53
    .line 54
    const/4 v14, 0x0

    .line 55
    const/4 v15, 0x0

    .line 56
    const/4 v5, 0x0

    .line 57
    const v6, 0x7f0a0058

    .line 58
    .line 59
    .line 60
    move-object v4, v8

    .line 61
    const/4 v8, 0x0

    .line 62
    move-object v3, v9

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v11, 0x0

    .line 65
    const/4 v12, 0x0

    .line 66
    const/4 v13, 0x0

    .line 67
    const/16 v16, 0xfb2

    .line 68
    .line 69
    invoke-direct/range {v3 .. v16}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 70
    .line 71
    .line 72
    sput-object v3, LN9/h;->b:Lcom/apple/android/music/navigation/deeplink/j;

    .line 73
    .line 74
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a(LN9/h;Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;Lgi/c;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of v1, v0, LN9/e;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, LN9/e;

    .line 12
    .line 13
    iget v2, v1, LN9/e;->f:I

    .line 14
    .line 15
    const/high16 v3, -0x80000000

    .line 16
    .line 17
    and-int v4, v2, v3

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    sub-int/2addr v2, v3

    .line 22
    iput v2, v1, LN9/e;->f:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, LN9/e;

    .line 26
    .line 27
    invoke-direct {v1, p0, v0}, LN9/e;-><init>(LN9/h;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v0, v1, LN9/e;->d:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v3, v1, LN9/e;->f:I

    .line 35
    .line 36
    const/4 v4, 0x2

    .line 37
    const/4 v5, 0x1

    .line 38
    const/4 v6, 0x0

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    if-eq v3, v5, :cond_2

    .line 42
    .line 43
    if-ne v3, v4, :cond_1

    .line 44
    .line 45
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget p0, v1, LN9/e;->c:I

    .line 58
    .line 59
    iget-object p1, v1, LN9/e;->b:Landroidx/fragment/app/t;

    .line 60
    .line 61
    iget-object v3, v1, LN9/e;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 62
    .line 63
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move v10, p0

    .line 67
    move-object v11, p1

    .line 68
    move-object v9, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iput-object p1, v1, LN9/e;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 74
    .line 75
    move-object/from16 v0, p3

    .line 76
    .line 77
    iput-object v0, v1, LN9/e;->b:Landroidx/fragment/app/t;

    .line 78
    .line 79
    iput p2, v1, LN9/e;->c:I

    .line 80
    .line 81
    iput v5, v1, LN9/e;->f:I

    .line 82
    .line 83
    invoke-virtual {p0, v1}, LN9/h;->b(Lgi/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-ne p0, v2, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object v9, p1

    .line 91
    move v10, p2

    .line 92
    move-object v11, v0

    .line 93
    move-object v0, p0

    .line 94
    :goto_1
    move-object v8, v0

    .line 95
    check-cast v8, LJ4/x;

    .line 96
    .line 97
    if-nez v8, :cond_5

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    :try_start_1
    new-instance v7, LN9/g;

    .line 101
    .line 102
    const/4 v12, 0x0

    .line 103
    invoke-direct/range {v7 .. v12}, LN9/g;-><init>(LJ4/x;Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;Lkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    iput-object v6, v1, LN9/e;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 107
    .line 108
    iput-object v6, v1, LN9/e;->b:Landroidx/fragment/app/t;

    .line 109
    .line 110
    iput v4, v1, LN9/e;->f:I

    .line 111
    .line 112
    const-wide/16 p0, 0x7530

    .line 113
    .line 114
    invoke-static {p0, p1, v7, v1}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-ne v0, v2, :cond_6

    .line 119
    .line 120
    :goto_2
    return-object v2

    .line 121
    :cond_6
    :goto_3
    check-cast v0, Ljava/lang/String;
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_0

    .line 122
    .line 123
    return-object v0

    .line 124
    :catch_0
    :goto_4
    return-object v6
.end method


# virtual methods
.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LN9/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LN9/b;

    .line 7
    .line 8
    iget v1, v0, LN9/b;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LN9/b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LN9/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LN9/b;-><init>(LN9/h;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LN9/b;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LN9/b;->c:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lia/a;->f:LJ4/x;

    .line 53
    .line 54
    if-eqz p0, :cond_3

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_3
    :try_start_1
    new-instance p0, LN9/c;

    .line 58
    .line 59
    const/4 v1, 0x2

    .line 60
    invoke-direct {p0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    iput v3, v0, LN9/b;->c:I

    .line 64
    .line 65
    const-wide/16 v3, 0xbb8

    .line 66
    .line 67
    invoke-static {v3, v4, p0, v0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, p1, :cond_4

    .line 72
    .line 73
    return-object p1

    .line 74
    :cond_4
    :goto_1
    check-cast p0, LJ4/x;
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_0

    .line 75
    .line 76
    return-object p0

    .line 77
    :catch_0
    return-object v2
.end method
