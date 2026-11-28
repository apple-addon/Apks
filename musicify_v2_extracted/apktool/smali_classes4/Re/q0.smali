.class public final LRe/q0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:J

.field public d:Landroid/os/Bundle;


# direct methods
.method public static b(LRe/G;)LRe/q0;
    .locals 3

    .line 1
    new-instance v0, LRe/q0;

    .line 2
    .line 3
    iget-object v1, p0, LRe/G;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LRe/G;->b:LRe/F;

    .line 6
    .line 7
    invoke-virtual {v2}, LRe/F;->b0()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, v0, LRe/q0;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v1, p0, LRe/G;->c:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v1, v0, LRe/q0;->b:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v2, v0, LRe/q0;->d:Landroid/os/Bundle;

    .line 21
    .line 22
    iget-wide v1, p0, LRe/G;->d:J

    .line 23
    .line 24
    iput-wide v1, v0, LRe/q0;->c:J

    .line 25
    .line 26
    return-object v0
.end method


# virtual methods
.method public final a()LRe/G;
    .locals 6

    .line 1
    new-instance v0, LRe/G;

    .line 2
    .line 3
    new-instance v2, LRe/F;

    .line 4
    .line 5
    new-instance v1, Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object v3, p0, LRe/q0;->d:Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v1, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v2, v1}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, LRe/q0;->b:Ljava/lang/String;

    .line 16
    .line 17
    iget-wide v4, p0, LRe/q0;->c:J

    .line 18
    .line 19
    iget-object v1, p0, LRe/q0;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct/range {v0 .. v5}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LRe/q0;->d:Landroid/os/Bundle;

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
    const-string v2, "origin="

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, LRe/q0;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, ",name="

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LRe/q0;->a:Ljava/lang/String;

    .line 25
    .line 26
    const-string v2, ",params="

    .line 27
    .line 28
    invoke-static {v1, p0, v2, v0}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
