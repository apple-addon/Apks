.class public final Lqj/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lqj/N;

.field public final b:LYi/p;


# direct methods
.method public constructor <init>(LYi/p;Lqj/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lqj/L;->a:Lqj/N;

    .line 5
    .line 6
    iput-object p1, p0, Lqj/L;->b:LYi/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lqj/L;->a:Lqj/N;

    .line 2
    .line 3
    iget-object v0, v0, Lqj/N;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v1, v0, Lqj/n;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v1, v1, Lqj/l;->e:Lqj/d;

    .line 8
    .line 9
    iget-object v0, v0, Lqj/n;->b:Laj/c;

    .line 10
    .line 11
    iget-object p0, p0, Lqj/L;->b:LYi/p;

    .line 12
    .line 13
    invoke-interface {v1, p0, v0}, Lqj/g;->f(LYi/p;Laj/c;)Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
