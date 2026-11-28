.class public final Lsj/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:Lsj/j$c;

.field public final b:Lsj/j;


# direct methods
.method public constructor <init>(Lsj/j$c;Lsj/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsj/k;->a:Lsj/j$c;

    .line 5
    .line 6
    iput-object p2, p0, Lsj/k;->b:Lsj/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Ldj/f;

    .line 3
    .line 4
    const-string p1, "name"

    .line 5
    .line 6
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lsj/k;->a:Lsj/j$c;

    .line 10
    .line 11
    iget-object v0, p1, Lsj/j$c;->a:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LYi/f;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lsj/k;->b:Lsj/j;

    .line 22
    .line 23
    iget-object p0, v1, Lsj/j;->x:Lqj/n;

    .line 24
    .line 25
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 26
    .line 27
    iget-object p0, p0, Lqj/l;->a:Ltj/c;

    .line 28
    .line 29
    new-instance v4, Lsj/a;

    .line 30
    .line 31
    iget-object v3, v1, Lsj/j;->x:Lqj/n;

    .line 32
    .line 33
    iget-object v3, v3, Lqj/n;->a:Lqj/l;

    .line 34
    .line 35
    iget-object v3, v3, Lqj/l;->a:Ltj/c;

    .line 36
    .line 37
    new-instance v5, Lsj/l;

    .line 38
    .line 39
    invoke-direct {v5, v1, v0}, Lsj/l;-><init>(Lsj/j;LYi/f;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v4, v3, v5}, Lsj/a;-><init>(Ltj/c;Loi/a;)V

    .line 43
    .line 44
    .line 45
    sget-object v5, LEi/b0;->a:LEi/b0$a;

    .line 46
    .line 47
    iget-object v3, p1, Lsj/j$c;->c:Ltj/i;

    .line 48
    .line 49
    move-object v0, p0

    .line 50
    invoke-static/range {v0 .. v5}, LHi/z;->U(Ltj/c;LEi/e;Ldj/f;Ltj/i;LFi/g;LEi/b0;)LHi/z;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_0
    const/4 p0, 0x0

    .line 56
    return-object p0
.end method
