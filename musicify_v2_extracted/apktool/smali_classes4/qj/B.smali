.class public final Lqj/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lqj/E;

.field public final b:Lqj/H;

.field public final c:Lej/h$d;

.field public final d:Lqj/c;

.field public final e:I

.field public final f:LYi/t;


# direct methods
.method public constructor <init>(Lqj/E;Lqj/H;Lej/h$d;Lqj/c;ILYi/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqj/B;->a:Lqj/E;

    .line 5
    .line 6
    iput-object p2, p0, Lqj/B;->b:Lqj/H;

    .line 7
    .line 8
    iput-object p3, p0, Lqj/B;->c:Lej/h$d;

    .line 9
    .line 10
    iput-object p4, p0, Lqj/B;->d:Lqj/c;

    .line 11
    .line 12
    iput p5, p0, Lqj/B;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lqj/B;->f:LYi/t;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lqj/B;->a:Lqj/E;

    .line 2
    .line 3
    iget-object v0, v0, Lqj/E;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v1, v0, Lqj/l;->e:Lqj/d;

    .line 8
    .line 9
    iget-object v2, p0, Lqj/B;->b:Lqj/H;

    .line 10
    .line 11
    iget-object v6, p0, Lqj/B;->f:LYi/t;

    .line 12
    .line 13
    iget-object v3, p0, Lqj/B;->c:Lej/h$d;

    .line 14
    .line 15
    iget-object v4, p0, Lqj/B;->d:Lqj/c;

    .line 16
    .line 17
    iget v5, p0, Lqj/B;->e:I

    .line 18
    .line 19
    invoke-interface/range {v1 .. v6}, Lqj/g;->j(Lqj/H;Lej/h$d;Lqj/c;ILYi/t;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/Iterable;

    .line 24
    .line 25
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
