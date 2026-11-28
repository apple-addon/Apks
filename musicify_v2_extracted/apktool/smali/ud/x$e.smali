.class public final Lud/x$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lud/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lud/g;

.field public final b:Lud/x$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lud/x$e<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lod/r;

.field public final d:Z

.field public final e:Z

.field public final f:Z


# direct methods
.method public constructor <init>(Lud/g;Lud/x$e;Lod/r;ZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lud/x$e;->a:Lud/g;

    .line 5
    .line 6
    iput-object p2, p0, Lud/x$e;->b:Lud/x$e;

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    invoke-virtual {p3}, Lod/r;->c()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p1, p3

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 20
    :goto_1
    iput-object p1, p0, Lud/x$e;->c:Lod/r;

    .line 21
    .line 22
    if-eqz p4, :cond_4

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-object p1, p3, Lod/r;->a:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-lez p1, :cond_2

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    const/4 p4, 0x0

    .line 36
    goto :goto_2

    .line 37
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string p1, "Cannot pass true for \'explName\' if name is null/empty"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_4
    :goto_2
    iput-boolean p4, p0, Lud/x$e;->d:Z

    .line 46
    .line 47
    iput-boolean p5, p0, Lud/x$e;->e:Z

    .line 48
    .line 49
    iput-boolean p6, p0, Lud/x$e;->f:Z

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final a(Lud/x$e;)Lud/x$e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud/x$e<",
            "TT;>;)",
            "Lud/x$e<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/x$e;->b:Lud/x$e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {v0, p1}, Lud/x$e;->a(Lud/x$e;)Lud/x$e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final b()Lud/x$e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lud/x$e<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/x$e;->b:Lud/x$e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lud/x$e;->b()Lud/x$e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lud/x$e;->c:Lod/r;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    iget-object v1, v0, Lud/x$e;->c:Lod/r;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-virtual {p0, v0}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_2
    iget-object v1, v0, Lud/x$e;->c:Lod/r;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    iget-boolean v1, v0, Lud/x$e;->e:Z

    .line 35
    .line 36
    iget-boolean v3, p0, Lud/x$e;->e:Z

    .line 37
    .line 38
    if-ne v3, v1, :cond_4

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_4
    if-eqz v3, :cond_5

    .line 46
    .line 47
    invoke-virtual {p0, v2}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_5
    :goto_0
    return-object v0
.end method

.method public final c(Lud/x$e;)Lud/x$e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud/x$e<",
            "TT;>;)",
            "Lud/x$e<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/x$e;->b:Lud/x$e;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v1, Lud/x$e;

    .line 7
    .line 8
    iget-object v4, p0, Lud/x$e;->c:Lod/r;

    .line 9
    .line 10
    iget-boolean v5, p0, Lud/x$e;->d:Z

    .line 11
    .line 12
    iget-object v2, p0, Lud/x$e;->a:Lud/g;

    .line 13
    .line 14
    iget-boolean v6, p0, Lud/x$e;->e:Z

    .line 15
    .line 16
    iget-boolean v7, p0, Lud/x$e;->f:Z

    .line 17
    .line 18
    move-object v3, p1

    .line 19
    invoke-direct/range {v1 .. v7}, Lud/x$e;-><init>(Lud/g;Lud/x$e;Lod/r;ZZZ)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public final d()Lud/x$e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lud/x$e<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lud/x$e;->f:Z

    .line 2
    .line 3
    iget-object v1, p0, Lud/x$e;->b:Lud/x$e;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {v1}, Lud/x$e;->d()Lud/x$e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_1
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {v1}, Lud/x$e;->d()Lud/x$e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :cond_2
    return-object p0
.end method

.method public final e()Lud/x$e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lud/x$e<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/x$e;->b:Lud/x$e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lud/x$e;->e()Lud/x$e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    iget-boolean v1, p0, Lud/x$e;->e:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lud/x$e;->c(Lud/x$e;)Lud/x$e;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lud/x$e;->a:Lud/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "[visible="

    .line 8
    .line 9
    invoke-static {v0, v1}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-boolean v1, p0, Lud/x$e;->e:Z

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ",ignore="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-boolean v1, p0, Lud/x$e;->f:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ",explicitName="

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-boolean v1, p0, Lud/x$e;->d:Z

    .line 34
    .line 35
    const-string v2, "]"

    .line 36
    .line 37
    invoke-static {v0, v1, v2}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object p0, p0, Lud/x$e;->b:Lud/x$e;

    .line 42
    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    const-string v1, ", "

    .line 46
    .line 47
    invoke-static {v0, v1}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0}, Lud/x$e;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_0
    return-object v0
.end method
