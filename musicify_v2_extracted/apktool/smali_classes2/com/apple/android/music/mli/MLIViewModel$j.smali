.class public final Lcom/apple/android/music/mli/MLIViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mli/MLIViewModel;->whenLibraryReady(Loi/a;)V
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
    c = "com.apple.android.music.mli.MLIViewModel$whenLibraryReady$1"
    f = "MLIViewModel.kt"
    l = {
        0x312
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Loi/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mli/MLIViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->c:Loi/a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/mli/MLIViewModel$j;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->c:Loi/a;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/mli/MLIViewModel$j;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mli/MLIViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v3, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->a:I

    .line 6
    .line 7
    if-eqz v3, :cond_1

    .line 8
    .line 9
    if-ne v3, v1, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->f()LXh/c;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    sget-object v4, Lcom/apple/android/music/mli/MLIViewModel$j$a;->a:Lcom/apple/android/music/mli/MLIViewModel$j$a;

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    new-instance v4, Lcom/apple/android/music/library/a;

    .line 39
    .line 40
    invoke-direct {v4, p1, v1}, Lcom/apple/android/music/library/a;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    new-instance p1, LKh/m;

    .line 44
    .line 45
    invoke-direct {p1, v4}, LKh/m;-><init>(Lcom/apple/android/music/library/a;)V

    .line 46
    .line 47
    .line 48
    sget-object v4, Lcom/apple/android/music/mli/MLIViewModel$j$b;->a:Lcom/apple/android/music/mli/MLIViewModel$j$b;

    .line 49
    .line 50
    invoke-virtual {p1, v4}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget-object v4, Lcom/apple/android/music/mli/MLIViewModel$j$c;->a:Lcom/apple/android/music/mli/MLIViewModel$j$c;

    .line 55
    .line 56
    new-instance v5, LKh/o;

    .line 57
    .line 58
    invoke-direct {v5, p1, v4}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 59
    .line 60
    .line 61
    new-array p1, v0, [Lzh/j;

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    aput-object v3, p1, v4

    .line 65
    .line 66
    aput-object v5, p1, v1

    .line 67
    .line 68
    new-instance v3, LKh/l;

    .line 69
    .line 70
    invoke-direct {v3, p1}, LKh/l;-><init>([Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sget-object p1, LFh/a;->a:LFh/a$h;

    .line 74
    .line 75
    invoke-virtual {v3, p1, v0}, Lzh/i;->g(LDh/g;I)Lzh/i;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    new-instance v0, LKh/w;

    .line 83
    .line 84
    invoke-direct {v0, p1}, LKh/w;-><init>(Lzh/i;)V

    .line 85
    .line 86
    .line 87
    sget-object p1, Lcom/apple/android/music/mli/MLIViewModel$j$d;->a:Lcom/apple/android/music/mli/MLIViewModel$j$d;

    .line 88
    .line 89
    new-instance v3, LKh/o;

    .line 90
    .line 91
    invoke-direct {v3, v0, p1}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 92
    .line 93
    .line 94
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 95
    .line 96
    new-instance v0, LKh/t;

    .line 97
    .line 98
    invoke-direct {v0, v3, p1}, LKh/t;-><init>(Lzh/i;Ljava/lang/Boolean;)V

    .line 99
    .line 100
    .line 101
    :try_start_1
    iput v1, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->a:I

    .line 102
    .line 103
    invoke-static {v0, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v2, :cond_2

    .line 108
    .line 109
    return-object v2

    .line 110
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 111
    .line 112
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_3

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel$j;->c:Loi/a;

    .line 128
    .line 129
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :catch_0
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :catch_1
    move-exception p0

    .line 142
    throw p0
.end method
