.class public final Lqj/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lqj/E;

.field public final b:LYi/m;

.field public final c:Lsj/u;


# direct methods
.method public constructor <init>(Lqj/E;LYi/m;Lsj/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqj/w;->a:Lqj/E;

    .line 5
    .line 6
    iput-object p2, p0, Lqj/w;->b:LYi/m;

    .line 7
    .line 8
    iput-object p3, p0, Lqj/w;->c:Lsj/u;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lqj/w;->a:Lqj/E;

    .line 2
    .line 3
    iget-object v1, v0, Lqj/E;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v1, v1, Lqj/n;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v1, v1, Lqj/l;->a:Ltj/c;

    .line 8
    .line 9
    new-instance v2, Lqj/C;

    .line 10
    .line 11
    iget-object v3, p0, Lqj/w;->c:Lsj/u;

    .line 12
    .line 13
    iget-object p0, p0, Lqj/w;->b:LYi/m;

    .line 14
    .line 15
    invoke-direct {v2, v0, p0, v3}, Lqj/C;-><init>(Lqj/E;LYi/m;Lsj/u;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance p0, Ltj/c$f;

    .line 22
    .line 23
    invoke-direct {p0, v1, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method
