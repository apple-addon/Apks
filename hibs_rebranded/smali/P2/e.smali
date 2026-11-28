.class public LP2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP2/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K::",
        "LP2/h;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LP2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LP2/e$a<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "TK;",
            "LP2/e$a<",
            "TK;TV;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LP2/e$a;

    .line 5
    .line 6
    invoke-direct {v0}, LP2/e$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LP2/e;->a:LP2/e$a;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LP2/e;->b:Ljava/util/Map;

    .line 17
    .line 18
    return-void
.end method

.method public static e(LP2/e$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "LP2/e$a<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP2/e$a;->d:LP2/e$a;

    .line 2
    .line 3
    iget-object v1, p0, LP2/e$a;->c:LP2/e$a;

    .line 4
    .line 5
    iput-object v1, v0, LP2/e$a;->c:LP2/e$a;

    .line 6
    .line 7
    iget-object p0, p0, LP2/e$a;->c:LP2/e$a;

    .line 8
    .line 9
    iput-object v0, p0, LP2/e$a;->d:LP2/e$a;

    .line 10
    .line 11
    return-void
.end method

.method public static g(LP2/e$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "LP2/e$a<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP2/e$a;->c:LP2/e$a;

    .line 2
    .line 3
    iput-object p0, v0, LP2/e$a;->d:LP2/e$a;

    .line 4
    .line 5
    iget-object v0, p0, LP2/e$a;->d:LP2/e$a;

    .line 6
    .line 7
    iput-object p0, v0, LP2/e$a;->c:LP2/e$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(LP2/h;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP2/e;->b:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LP2/e$a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LP2/e$a;

    .line 12
    .line 13
    invoke-direct {v0, p1}, LP2/e$a;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LP2/e;->b:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {p1}, LP2/h;->a()V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0, v0}, LP2/e;->b(LP2/e$a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, LP2/e$a;->c()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final b(LP2/e$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP2/e$a<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LP2/e;->e(LP2/e$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LP2/e;->a:LP2/e$a;

    .line 5
    .line 6
    iput-object v0, p1, LP2/e$a;->d:LP2/e$a;

    .line 7
    .line 8
    iget-object v0, v0, LP2/e$a;->c:LP2/e$a;

    .line 9
    .line 10
    iput-object v0, p1, LP2/e$a;->c:LP2/e$a;

    .line 11
    .line 12
    invoke-static {p1}, LP2/e;->g(LP2/e$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(LP2/e$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP2/e$a<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LP2/e;->e(LP2/e$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LP2/e;->a:LP2/e$a;

    .line 5
    .line 6
    iget-object v1, v0, LP2/e$a;->d:LP2/e$a;

    .line 7
    .line 8
    iput-object v1, p1, LP2/e$a;->d:LP2/e$a;

    .line 9
    .line 10
    iput-object v0, p1, LP2/e$a;->c:LP2/e$a;

    .line 11
    .line 12
    invoke-static {p1}, LP2/e;->g(LP2/e$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public d(LP2/h;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP2/e;->b:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LP2/e$a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LP2/e$a;

    .line 12
    .line 13
    invoke-direct {v0, p1}, LP2/e$a;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LP2/e;->c(LP2/e$a;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LP2/e;->b:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {p1}, LP2/h;->a()V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-virtual {v0, p2}, LP2/e$a;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public f()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP2/e;->a:LP2/e$a;

    .line 2
    .line 3
    iget-object v0, v0, LP2/e$a;->d:LP2/e$a;

    .line 4
    .line 5
    :goto_0
    iget-object v1, p0, LP2/e;->a:LP2/e$a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, LP2/e$a;->c()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_0
    invoke-static {v0}, LP2/e;->e(LP2/e$a;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LP2/e;->b:Ljava/util/Map;

    .line 24
    .line 25
    invoke-static {v0}, LP2/e$a;->a(LP2/e$a;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LP2/e$a;->a(LP2/e$a;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LP2/h;

    .line 37
    .line 38
    invoke-interface {v1}, LP2/h;->a()V

    .line 39
    .line 40
    .line 41
    iget-object v0, v0, LP2/e$a;->d:LP2/e$a;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "GroupedLinkedMap( "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LP2/e;->a:LP2/e$a;

    .line 9
    .line 10
    iget-object v1, v1, LP2/e$a;->c:LP2/e$a;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    iget-object v3, p0, LP2/e;->a:LP2/e$a;

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    const/16 v2, 0x7b

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-static {v1}, LP2/e$a;->a(LP2/e$a;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x3a

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, LP2/e$a;->d()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, "}, "

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v1, v1, LP2/e$a;->c:LP2/e$a;

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    add-int/lit8 v1, v1, -0x2

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    :cond_1
    const-string v1, " )"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method
