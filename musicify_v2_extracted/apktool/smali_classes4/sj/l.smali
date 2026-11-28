.class public final Lsj/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lsj/j;

.field public final b:LYi/f;


# direct methods
.method public constructor <init>(Lsj/j;LYi/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsj/l;->a:Lsj/j;

    .line 5
    .line 6
    iput-object p2, p0, Lsj/l;->b:LYi/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lsj/l;->a:Lsj/j;

    .line 2
    .line 3
    iget-object v1, v0, Lsj/j;->x:Lqj/n;

    .line 4
    .line 5
    iget-object v1, v1, Lqj/n;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v1, v1, Lqj/l;->e:Lqj/d;

    .line 8
    .line 9
    iget-object p0, p0, Lsj/l;->b:LYi/f;

    .line 10
    .line 11
    iget-object v0, v0, Lsj/j;->Y:Lqj/H$a;

    .line 12
    .line 13
    invoke-interface {v1, v0, p0}, Lqj/g;->i(Lqj/H;LYi/f;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
