.class public final synthetic Lcom/apple/android/music/profiles/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/W$d;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:Lcom/apple/android/music/profiles/D;

.field public final synthetic d:LZb/g;

.field public final synthetic e:LZb/g;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/W$d;Lz1/c;Lcom/apple/android/music/profiles/D;LZb/g;LZb/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/H;->a:Lcom/apple/android/music/profiles/W$d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/H;->b:Lz1/c;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/H;->c:Lcom/apple/android/music/profiles/D;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/H;->d:LZb/g;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/H;->e:LZb/g;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    new-instance v0, Lcom/apple/android/music/profiles/K;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/profiles/H;->c:Lcom/apple/android/music/profiles/D;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/profiles/H;->a:Lcom/apple/android/music/profiles/W$d;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/profiles/H;->b:Lz1/c;

    .line 15
    .line 16
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/profiles/K;-><init>(Lcom/apple/android/music/profiles/W$d;Lz1/c;Lcom/apple/android/music/profiles/D;)V

    .line 17
    .line 18
    .line 19
    new-instance v3, LH0/h;

    .line 20
    .line 21
    const v4, 0x3218a53a

    .line 22
    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    invoke-direct {v3, v4, v0, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x3

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-static {p1, v4, v3, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v2, Lcom/apple/android/music/profiles/W$d;->d:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    new-instance v3, Lcom/apple/android/music/profiles/P;

    .line 40
    .line 41
    iget-object v6, p0, Lcom/apple/android/music/profiles/H;->d:LZb/g;

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/profiles/H;->e:LZb/g;

    .line 44
    .line 45
    invoke-direct {v3, v2, v6, p0, v1}, Lcom/apple/android/music/profiles/P;-><init>(Lcom/apple/android/music/profiles/W$d;LZb/g;LZb/g;Lcom/apple/android/music/profiles/D;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, LH0/h;

    .line 49
    .line 50
    const v1, -0x438520ef

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v1, v3, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x6

    .line 57
    invoke-static {p1, v0, v4, p0, v1}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
