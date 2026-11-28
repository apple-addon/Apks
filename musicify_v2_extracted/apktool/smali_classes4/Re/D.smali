.class public final LRe/D;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:J

.field public final e:J

.field public final f:LRe/F;


# direct methods
.method public constructor <init>(LRe/R0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLRe/F;)V
    .locals 2

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    invoke-static {p3}, Lne/m;->e(Ljava/lang/String;)V

    .line 36
    invoke-static {p4}, Lne/m;->e(Ljava/lang/String;)V

    .line 37
    invoke-static {p9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 38
    iput-object p3, p0, LRe/D;->a:Ljava/lang/String;

    .line 39
    iput-object p4, p0, LRe/D;->b:Ljava/lang/String;

    .line 40
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    iput-object p2, p0, LRe/D;->c:Ljava/lang/String;

    .line 41
    iput-wide p5, p0, LRe/D;->d:J

    .line 42
    iput-wide p7, p0, LRe/D;->e:J

    const-wide/16 v0, 0x0

    cmp-long p2, p7, v0

    if-eqz p2, :cond_1

    cmp-long p2, p7, p5

    if-lez p2, :cond_1

    .line 43
    iget-object p1, p1, LRe/R0;->j:LRe/m0;

    .line 44
    invoke-static {p1}, LRe/R0;->h(LRe/x1;)V

    .line 45
    invoke-static {p3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object p2

    .line 46
    invoke-static {p4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object p3

    .line 47
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    const-string p4, "Event created with reverse previous/current timestamps. appId, name"

    invoke-virtual {p1, p4, p2, p3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    :cond_1
    iput-object p9, p0, LRe/D;->f:LRe/F;

    return-void
.end method

.method public constructor <init>(LRe/R0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p3}, Lne/m;->e(Ljava/lang/String;)V

    .line 3
    invoke-static {p4}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    iput-object p3, p0, LRe/D;->a:Ljava/lang/String;

    .line 5
    iput-object p4, p0, LRe/D;->b:Ljava/lang/String;

    .line 6
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-eqz p4, :cond_0

    const/4 p2, 0x0

    :cond_0
    iput-object p2, p0, LRe/D;->c:Ljava/lang/String;

    .line 7
    iput-wide p5, p0, LRe/D;->d:J

    .line 8
    iput-wide p7, p0, LRe/D;->e:J

    const-wide/16 v0, 0x0

    cmp-long p2, p7, v0

    if-eqz p2, :cond_1

    cmp-long p2, p7, p5

    if-lez p2, :cond_1

    .line 9
    iget-object p2, p1, LRe/R0;->j:LRe/m0;

    .line 10
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 11
    invoke-static {p3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object p3

    .line 12
    iget-object p2, p2, LRe/m0;->j:LRe/o0;

    const-string p4, "Event created with reverse previous/current timestamps. appId"

    invoke-virtual {p2, p3, p4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1
    if-eqz p9, :cond_5

    .line 13
    invoke-virtual {p9}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_5

    .line 14
    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2, p9}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 15
    invoke-virtual {p2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    .line 16
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_4

    .line 17
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    if-nez p4, :cond_2

    .line 18
    iget-object p4, p1, LRe/R0;->j:LRe/m0;

    .line 19
    invoke-static {p4}, LRe/R0;->h(LRe/x1;)V

    .line 20
    const-string p5, "Param name can\'t be null"

    iget-object p4, p4, LRe/m0;->f:LRe/o0;

    invoke-virtual {p4, p5}, LRe/o0;->b(Ljava/lang/String;)V

    .line 21
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    .line 22
    :cond_2
    iget-object p5, p1, LRe/R0;->x:LRe/o4;

    .line 23
    invoke-static {p5}, LRe/R0;->g(LRe/u1;)V

    .line 24
    invoke-virtual {p2, p4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p6

    invoke-virtual {p5, p6, p4}, LRe/o4;->b0(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p5

    if-nez p5, :cond_3

    .line 25
    iget-object p5, p1, LRe/R0;->j:LRe/m0;

    invoke-static {p5}, LRe/R0;->h(LRe/x1;)V

    .line 26
    iget-object p6, p1, LRe/R0;->y:LRe/f0;

    invoke-virtual {p6, p4}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 27
    iget-object p5, p5, LRe/m0;->j:LRe/o0;

    const-string p6, "Param value can\'t be null"

    invoke-virtual {p5, p4, p6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    invoke-interface {p3}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    .line 29
    :cond_3
    iget-object p6, p1, LRe/R0;->x:LRe/o4;

    invoke-static {p6}, LRe/R0;->g(LRe/u1;)V

    .line 30
    invoke-virtual {p6, p2, p4, p5}, LRe/o4;->E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    .line 31
    :cond_4
    new-instance p1, LRe/F;

    invoke-direct {p1, p2}, LRe/F;-><init>(Landroid/os/Bundle;)V

    goto :goto_1

    .line 32
    :cond_5
    new-instance p1, LRe/F;

    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    invoke-direct {p1, p2}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 33
    :goto_1
    iput-object p1, p0, LRe/D;->f:LRe/F;

    return-void
.end method


# virtual methods
.method public final a(LRe/R0;J)LRe/D;
    .locals 10

    .line 1
    new-instance v0, LRe/D;

    .line 2
    .line 3
    iget-object v3, p0, LRe/D;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, LRe/D;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, LRe/D;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-wide v5, p0, LRe/D;->d:J

    .line 10
    .line 11
    iget-object v9, p0, LRe/D;->f:LRe/F;

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    move-wide v7, p2

    .line 15
    invoke-direct/range {v0 .. v9}, LRe/D;-><init>(LRe/R0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLRe/F;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LRe/D;->f:LRe/F;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "Event{appId=\'"

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, LRe/D;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, "\', name=\'"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LRe/D;->b:Ljava/lang/String;

    .line 25
    .line 26
    const-string v2, "\', params="

    .line 27
    .line 28
    const-string v3, "}"

    .line 29
    .line 30
    invoke-static {v1, p0, v2, v0, v3}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
