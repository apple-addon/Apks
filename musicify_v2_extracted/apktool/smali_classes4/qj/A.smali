.class public final Lqj/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lqj/E;

.field public final b:Lej/h$d;

.field public final c:Lqj/c;


# direct methods
.method public constructor <init>(Lqj/E;Lej/h$d;Lqj/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqj/A;->a:Lqj/E;

    .line 5
    .line 6
    iput-object p2, p0, Lqj/A;->b:Lej/h$d;

    .line 7
    .line 8
    iput-object p3, p0, Lqj/A;->c:Lqj/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lqj/A;->a:Lqj/E;

    .line 2
    .line 3
    iget-object v1, v0, Lqj/E;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v1, v1, Lqj/n;->c:LEi/k;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lqj/E;->a(LEi/k;)Lqj/H;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lqj/E;->a:Lqj/n;

    .line 14
    .line 15
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 16
    .line 17
    iget-object v0, v0, Lqj/l;->e:Lqj/d;

    .line 18
    .line 19
    iget-object v2, p0, Lqj/A;->b:Lej/h$d;

    .line 20
    .line 21
    iget-object p0, p0, Lqj/A;->c:Lqj/c;

    .line 22
    .line 23
    invoke-interface {v0, v1, v2, p0}, Lqj/g;->h(Lqj/H;Lej/h$d;Lqj/c;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    :goto_0
    if-nez p0, :cond_1

    .line 30
    .line 31
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 32
    .line 33
    :cond_1
    return-object p0
.end method
