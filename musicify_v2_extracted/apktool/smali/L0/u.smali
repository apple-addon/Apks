.class public final LL0/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LL0/s;
.implements LRf/q;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL0/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LL0/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LL0/w;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LL0/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Loi/p;

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public bridge synthetic o()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LL0/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LRf/p;

    .line 4
    .line 5
    invoke-virtual {v0}, LRf/p;->o()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LL0/u;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LRf/p;

    .line 12
    .line 13
    invoke-virtual {p0}, LRf/p;->o()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v1, LMf/g;

    .line 18
    .line 19
    check-cast v0, LMf/p;

    .line 20
    .line 21
    check-cast p0, LMf/t;

    .line 22
    .line 23
    invoke-direct {v1, v0, p0}, LMf/g;-><init>(LMf/p;LMf/t;)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method
