.class public final Lea/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/objectbox/BoxStore;

.field public final b:Lio/objectbox/BoxStore;

.field public final c:Lio/objectbox/sync/a;

.field public final d:Lha/f;


# direct methods
.method public constructor <init>(LS9/f;Ljava/lang/String;Lea/h;)V
    .locals 3
    .annotation build LV9/c;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "-server"

    .line 5
    .line 6
    invoke-static {p1, v0}, LS9/j;->a(LS9/f;Ljava/lang/String;)LS9/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, LS9/f;->e()Lio/objectbox/BoxStore;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lea/m;->a:Lio/objectbox/BoxStore;

    .line 15
    .line 16
    invoke-virtual {v0}, LS9/f;->e()Lio/objectbox/BoxStore;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lea/m;->b:Lio/objectbox/BoxStore;

    .line 21
    .line 22
    invoke-virtual {p3}, Lea/h;->a()Lea/h;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Lio/objectbox/sync/a;

    .line 27
    .line 28
    invoke-direct {v2, p1, v1}, Lio/objectbox/sync/a;-><init>(Lio/objectbox/BoxStore;Lea/h;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lea/m;->c:Lio/objectbox/sync/a;

    .line 32
    .line 33
    new-instance p1, Lha/f;

    .line 34
    .line 35
    invoke-direct {p1, v0, p2, p3}, Lha/f;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lea/m;->d:Lha/f;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public a()Lea/l;
    .locals 5

    .line 1
    iget-object v0, p0, Lea/m;->d:Lha/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lha/f;->c()Lha/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lea/m;->c:Lio/objectbox/sync/a;

    .line 8
    .line 9
    invoke-interface {v0}, Lha/e;->getUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Lio/objectbox/sync/a;->k(Ljava/lang/String;)Lio/objectbox/sync/a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lio/objectbox/sync/a;->b()Lea/g;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lea/l;

    .line 22
    .line 23
    iget-object v3, p0, Lea/m;->a:Lio/objectbox/BoxStore;

    .line 24
    .line 25
    iget-object v4, p0, Lea/m;->b:Lio/objectbox/BoxStore;

    .line 26
    .line 27
    invoke-direct {v2, v3, v1, v4, v0}, Lea/l;-><init>(Lio/objectbox/BoxStore;Lea/g;Lio/objectbox/BoxStore;Lha/e;)V

    .line 28
    .line 29
    .line 30
    return-object v2
.end method

.method public b()Lio/objectbox/sync/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/m;->c:Lio/objectbox/sync/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Lha/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/m;->d:Lha/f;

    .line 2
    .line 3
    return-object v0
.end method
