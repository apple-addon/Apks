.class public final synthetic Lk8/h2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/DataProvider;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Loi/l;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/h2;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/h2;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/h2;->c:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/h2;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    iget-object v0, p0, Lk8/h2;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Lk8/j2$a;

    .line 15
    .line 16
    iget-object v3, p0, Lk8/h2;->b:Loi/l;

    .line 17
    .line 18
    invoke-direct {v2, v0, v3}, Lk8/j2$a;-><init>(Ljava/util/List;Loi/l;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LH0/h;

    .line 22
    .line 23
    const v3, -0x35151795    # -7697461.5f

    .line 24
    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-direct {v0, v3, v2, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    const/4 v2, 0x6

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {p1, v1, v3, v0, v2}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lk8/j2$b;

    .line 36
    .line 37
    iget-object v1, p0, Lk8/h2;->c:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 38
    .line 39
    iget-object p0, p0, Lk8/h2;->d:Loi/l;

    .line 40
    .line 41
    invoke-direct {v0, v1, p0}, Lk8/j2$b;-><init>(Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/l;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, LH0/h;

    .line 45
    .line 46
    const v1, 0x396462

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, v1, v0, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x3

    .line 53
    invoke-static {p1, v3, p0, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
