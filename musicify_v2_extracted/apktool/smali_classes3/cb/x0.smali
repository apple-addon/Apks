.class public final synthetic Lcb/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lab/g;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/q;

.field public final synthetic g:Loi/p;

.field public final synthetic h:Lcb/P;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lab/g;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/p;Lcb/P;Loi/a;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/x0;->a:Lab/g;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/x0;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/x0;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/x0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/x0;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/x0;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/x0;->g:Loi/p;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/x0;->h:Lcb/P;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/x0;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lcb/x0;->k:Loi/l;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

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
    iget-object v0, p0, Lcb/x0;->a:Lab/g;

    .line 9
    .line 10
    check-cast v0, Lab/g$c;

    .line 11
    .line 12
    iget-object v2, v0, Lab/g$c;->a:Ljava/util/ArrayList;

    .line 13
    .line 14
    new-instance v0, LO/d;

    .line 15
    .line 16
    const/4 v1, 0x4

    .line 17
    invoke-direct {v0, v1}, LO/d;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v12

    .line 24
    new-instance v13, Lcb/J0;

    .line 25
    .line 26
    invoke-direct {v13, v0, v2}, Lcb/J0;-><init>(LO/d;Ljava/util/ArrayList;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LFi/l;

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-direct {v0, v2, v1}, LFi/l;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lcb/K0;

    .line 36
    .line 37
    iget-object v10, p0, Lcb/x0;->j:Loi/a;

    .line 38
    .line 39
    iget-object v11, p0, Lcb/x0;->k:Loi/l;

    .line 40
    .line 41
    iget-object v3, p0, Lcb/x0;->b:Loi/a;

    .line 42
    .line 43
    iget-object v4, p0, Lcb/x0;->c:Loi/a;

    .line 44
    .line 45
    iget-object v5, p0, Lcb/x0;->d:Loi/a;

    .line 46
    .line 47
    iget-object v6, p0, Lcb/x0;->e:Loi/l;

    .line 48
    .line 49
    iget-object v7, p0, Lcb/x0;->f:Loi/q;

    .line 50
    .line 51
    iget-object v8, p0, Lcb/x0;->g:Loi/p;

    .line 52
    .line 53
    iget-object v9, p0, Lcb/x0;->h:Lcb/P;

    .line 54
    .line 55
    invoke-direct/range {v1 .. v11}, Lcb/K0;-><init>(Ljava/util/ArrayList;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/p;Lcb/P;Loi/a;Loi/l;)V

    .line 56
    .line 57
    .line 58
    new-instance p0, LH0/h;

    .line 59
    .line 60
    const v2, 0x2fd4df92

    .line 61
    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-direct {p0, v2, v1, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v12, v13, v0, p0}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0
.end method
