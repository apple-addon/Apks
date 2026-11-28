.class public final synthetic LSb/H3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/q;

.field public final synthetic e:Loi/p;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Loi/l;Ljava/util/List;Ljava/lang/String;Loi/q;Loi/p;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/H3;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LSb/H3;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LSb/H3;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/H3;->d:Loi/q;

    .line 11
    .line 12
    iput-object p5, p0, LSb/H3;->e:Loi/p;

    .line 13
    .line 14
    iput-boolean p6, p0, LSb/H3;->f:Z

    .line 15
    .line 16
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
    iget-object v0, p0, LSb/H3;->a:Loi/l;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v2, p0, LSb/H3;->b:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    new-instance v1, LSb/J3;

    .line 22
    .line 23
    iget-object v5, p0, LSb/H3;->e:Loi/p;

    .line 24
    .line 25
    iget-boolean v6, p0, LSb/H3;->f:Z

    .line 26
    .line 27
    iget-object v3, p0, LSb/H3;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v4, p0, LSb/H3;->d:Loi/q;

    .line 30
    .line 31
    invoke-direct/range {v1 .. v6}, LSb/J3;-><init>(Ljava/util/List;Ljava/lang/String;Loi/q;Loi/p;Z)V

    .line 32
    .line 33
    .line 34
    new-instance p0, LH0/h;

    .line 35
    .line 36
    const v2, 0x5fe01953

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    invoke-direct {p0, v2, v1, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x6

    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-static {p1, v0, v2, p0, v1}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0
.end method
