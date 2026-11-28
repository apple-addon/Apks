.class public final LL0/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LL0/l;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:LL0/r;


# direct methods
.method public constructor <init>(LL0/l;Ljava/lang/Object;LL0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL0/k;->a:LL0/l;

    .line 5
    .line 6
    iput-object p2, p0, LL0/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LL0/k;->c:LL0/r;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    .line 1
    iget-object v0, p0, LL0/k;->a:LL0/l;

    .line 2
    .line 3
    iget-object v1, v0, LL0/l;->b:LF/K;

    .line 4
    .line 5
    iget-object v2, p0, LL0/k;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object p0, p0, LL0/k;->c:LL0/r;

    .line 12
    .line 13
    if-ne v1, p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, LL0/r;->c()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v0, v0, LL0/l;->a:Ljava/util/Map;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-interface {v0, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method
