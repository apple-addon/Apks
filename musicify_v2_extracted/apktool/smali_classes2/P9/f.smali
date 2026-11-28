.class public final LP9/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LP9/f;

.field public static final b:Ljava/lang/String;

.field public static final c:LQj/o0;

.field public static final d:LUj/d;

.field public static final e:LQj/o0;

.field public static final f:LQj/o0;

.field public static final g:LQj/o0;

.field public static final h:LQj/o0;

.field public static final i:LQj/k0;

.field public static final j:LQj/k0;

.field public static final k:LQj/k0;

.field public static final l:LQj/k0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LP9/f;

    .line 2
    .line 3
    invoke-direct {v0}, LP9/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP9/f;->a:LP9/f;

    .line 7
    .line 8
    const-class v0, LP9/f;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LP9/f;->b:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-static {v0, v0, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    sput-object v3, LP9/f;->c:LQj/o0;

    .line 24
    .line 25
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 30
    .line 31
    invoke-static {v4, v5}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v4}, LNj/H;->a(Lei/e;)LUj/d;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sput-object v4, LP9/f;->d:LUj/d;

    .line 40
    .line 41
    invoke-static {v0, v0, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    sput-object v4, LP9/f;->e:LQj/o0;

    .line 46
    .line 47
    invoke-static {v0, v0, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    sput-object v5, LP9/f;->f:LQj/o0;

    .line 52
    .line 53
    invoke-static {v0, v0, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    sput-object v6, LP9/f;->g:LQj/o0;

    .line 58
    .line 59
    invoke-static {v0, v0, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, LP9/f;->h:LQj/o0;

    .line 64
    .line 65
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    sput-object v1, LP9/f;->i:LQj/k0;

    .line 70
    .line 71
    invoke-static {v5}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    sput-object v1, LP9/f;->j:LQj/k0;

    .line 76
    .line 77
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    sput-object v1, LP9/f;->k:LQj/k0;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, LP9/f;->l:LQj/k0;

    .line 88
    .line 89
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

.method public static final a(Lcom/apple/android/music/viewmodel/f;)V
    .locals 3

    .line 1
    new-instance v0, LP9/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LP9/f$a;-><init>(Lcom/apple/android/music/viewmodel/f;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x3

    .line 8
    sget-object v2, LP9/f;->d:LUj/d;

    .line 9
    .line 10
    invoke-static {v2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final b(LNj/G;Loi/l;)LNj/J0;
    .locals 2

    .line 1
    new-instance v0, LP9/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LP9/g;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
