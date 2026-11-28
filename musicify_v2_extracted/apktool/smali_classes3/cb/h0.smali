.class public final synthetic Lcb/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/b;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/viewmodel/b;Loi/l;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/h0;->a:Lcom/apple/android/music/social/viewmodel/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/h0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/h0;->c:Loi/l;

    .line 9
    .line 10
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
    iget-object v0, p0, Lcb/h0;->a:Lcom/apple/android/music/social/viewmodel/b;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/social/viewmodel/b$d;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/social/viewmodel/b$d;->a:Ljava/util/List;

    .line 13
    .line 14
    new-instance v1, LI/b1;

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    invoke-direct {v1, v2}, LI/b1;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    new-instance v3, Lcb/n0$c;

    .line 25
    .line 26
    invoke-direct {v3, v1, v0}, Lcb/n0$c;-><init>(LI/b1;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Lcb/n0$d;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Lcb/n0$d;-><init>(Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, Lcb/n0$e;

    .line 35
    .line 36
    iget-object v5, p0, Lcb/h0;->b:Loi/l;

    .line 37
    .line 38
    iget-object p0, p0, Lcb/h0;->c:Loi/l;

    .line 39
    .line 40
    invoke-direct {v4, v0, v5, p0}, Lcb/n0$e;-><init>(Ljava/util/List;Loi/l;Loi/l;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, LH0/h;

    .line 44
    .line 45
    const v0, 0x2fd4df92

    .line 46
    .line 47
    .line 48
    const/4 v5, 0x1

    .line 49
    invoke-direct {p0, v0, v4, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, v2, v3, v1, p0}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
