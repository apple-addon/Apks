.class public final synthetic LO9/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/newtab/f;

.field public final synthetic b:Z

.field public final synthetic c:Loi/p;

.field public final synthetic d:Loi/q;

.field public final synthetic e:Loi/q;

.field public final synthetic f:LZb/g;

.field public final synthetic g:LZb/g;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Lmh/w;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/newtab/f;ZLoi/p;Loi/q;Loi/q;LZb/g;LZb/g;Loi/a;Lmh/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO9/g;->a:Lcom/apple/android/music/newtab/f;

    .line 5
    .line 6
    iput-boolean p2, p0, LO9/g;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LO9/g;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, LO9/g;->d:Loi/q;

    .line 11
    .line 12
    iput-object p5, p0, LO9/g;->e:Loi/q;

    .line 13
    .line 14
    iput-object p6, p0, LO9/g;->f:LZb/g;

    .line 15
    .line 16
    iput-object p7, p0, LO9/g;->g:LZb/g;

    .line 17
    .line 18
    iput-object p8, p0, LO9/g;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, LO9/g;->j:Lmh/w;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    iget-object v0, p0, LO9/g;->a:Lcom/apple/android/music/newtab/f;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/newtab/f$c;

    .line 11
    .line 12
    iget-boolean v1, v0, Lcom/apple/android/music/newtab/f$c;->a:Z

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Lcom/apple/android/music/newtab/e$b;

    .line 20
    .line 21
    iget-object v5, p0, LO9/g;->h:Loi/a;

    .line 22
    .line 23
    invoke-direct {v1, v5}, Lcom/apple/android/music/newtab/e$b;-><init>(Loi/a;)V

    .line 24
    .line 25
    .line 26
    new-instance v5, LH0/h;

    .line 27
    .line 28
    const v6, 0x5c97e3a7

    .line 29
    .line 30
    .line 31
    invoke-direct {v5, v6, v1, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v3, v5, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-boolean v1, p0, LO9/g;->b:Z

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    new-instance v1, Lcom/apple/android/music/newtab/e$c;

    .line 42
    .line 43
    iget-object v5, p0, LO9/g;->j:Lmh/w;

    .line 44
    .line 45
    invoke-direct {v1, v5}, Lcom/apple/android/music/newtab/e$c;-><init>(Lmh/w;)V

    .line 46
    .line 47
    .line 48
    new-instance v5, LH0/h;

    .line 49
    .line 50
    const v6, 0x37e5da90

    .line 51
    .line 52
    .line 53
    invoke-direct {v5, v6, v1, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1, v3, v5, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-boolean v1, v0, Lcom/apple/android/music/newtab/f$c;->a:Z

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    sget-object v1, LO9/a;->a:LH0/h;

    .line 65
    .line 66
    invoke-static {p1, v3, v1, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    iget-object v6, v0, Lcom/apple/android/music/newtab/f$c;->b:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    new-instance v5, LO9/o;

    .line 76
    .line 77
    iget-object v10, p0, LO9/g;->d:Loi/q;

    .line 78
    .line 79
    iget-object v11, p0, LO9/g;->e:Loi/q;

    .line 80
    .line 81
    iget-object v7, p0, LO9/g;->c:Loi/p;

    .line 82
    .line 83
    iget-object v8, p0, LO9/g;->f:LZb/g;

    .line 84
    .line 85
    iget-object v9, p0, LO9/g;->g:LZb/g;

    .line 86
    .line 87
    invoke-direct/range {v5 .. v11}, LO9/o;-><init>(Ljava/util/List;Loi/p;LZb/g;LZb/g;Loi/q;Loi/q;)V

    .line 88
    .line 89
    .line 90
    new-instance p0, LH0/h;

    .line 91
    .line 92
    const v1, 0x7b20ac79

    .line 93
    .line 94
    .line 95
    invoke-direct {p0, v1, v5, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 96
    .line 97
    .line 98
    const/4 v1, 0x6

    .line 99
    invoke-static {p1, v0, v3, p0, v1}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0
.end method
