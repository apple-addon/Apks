.class public final synthetic Lcom/apple/android/music/library3/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lmh/w;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(ZLmh/w;Ljava/lang/String;Lz0/t0;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/library3/e1;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/e1;->b:Lmh/w;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/e1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/e1;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/e1;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/library3/e1;->f:Lz0/t0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    const-string v0, "$this$LazyColumn"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x3

    .line 10
    iget-boolean v2, p0, Lcom/apple/android/music/library3/e1;->a:Z

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    new-instance v2, Lcom/apple/android/music/library3/f1;

    .line 16
    .line 17
    iget-object v4, p0, Lcom/apple/android/music/library3/e1;->b:Lmh/w;

    .line 18
    .line 19
    invoke-direct {v2, v4}, Lcom/apple/android/music/library3/f1;-><init>(Lmh/w;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, LH0/h;

    .line 23
    .line 24
    const v5, 0x1c3ae9fe

    .line 25
    .line 26
    .line 27
    invoke-direct {v4, v5, v2, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0, v4, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v2, Lcom/apple/android/music/library3/c;->a:LH0/h;

    .line 35
    .line 36
    invoke-static {p1, v0, v2, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    new-instance v2, Lcom/apple/android/music/library3/g1;

    .line 40
    .line 41
    iget-object v4, p0, Lcom/apple/android/music/library3/e1;->c:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v2, v4}, Lcom/apple/android/music/library3/g1;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v4, LH0/h;

    .line 47
    .line 48
    const v5, -0x238aeb47

    .line 49
    .line 50
    .line 51
    invoke-direct {v4, v5, v2, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1, v0, v4, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 55
    .line 56
    .line 57
    new-instance v2, Lcom/apple/android/music/library3/h1;

    .line 58
    .line 59
    iget-object v4, p0, Lcom/apple/android/music/library3/e1;->d:Lz0/t0;

    .line 60
    .line 61
    iget-object v5, p0, Lcom/apple/android/music/library3/e1;->e:Loi/a;

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/library3/e1;->f:Lz0/t0;

    .line 64
    .line 65
    invoke-direct {v2, v4, v5, p0}, Lcom/apple/android/music/library3/h1;-><init>(Lz0/t0;Loi/a;Lz0/t0;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, LH0/h;

    .line 69
    .line 70
    const v4, 0x777850a2

    .line 71
    .line 72
    .line 73
    invoke-direct {p0, v4, v2, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1, v0, p0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 77
    .line 78
    .line 79
    sget-object p0, Lcom/apple/android/music/library3/c;->c:LH0/h;

    .line 80
    .line 81
    invoke-static {p1, v0, p0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method
