.class public Lhd/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lhd/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhd/f$a;,
        Lhd/f$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lqd/e;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;

.field public volatile c:Lhd/f$b;

.field public volatile d:Z

.field public final e:Lhd/c;

.field public f:Lkd/e;


# direct methods
.method public constructor <init>(Lhd/c;Ljava/util/Collection;Ljava/lang/Object;Lhd/f$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhd/c;",
            "Ljava/util/Collection<",
            "Lqd/e;",
            ">;",
            "Ljava/lang/Object;",
            "Lhd/f$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lhd/f$b;->a:Lhd/f$b;

    .line 5
    .line 6
    iput-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lhd/f;->d:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lhd/f;->f:Lkd/e;

    .line 13
    .line 14
    iput-object p1, p0, Lhd/f;->e:Lhd/c;

    .line 15
    .line 16
    iput-object p2, p0, Lhd/f;->a:Ljava/util/Collection;

    .line 17
    .line 18
    iput-object p3, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iput-object p4, p0, Lhd/f;->c:Lhd/f$b;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 2
    .line 3
    sget-object v1, Lhd/f$b;->d:Lhd/f$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public b()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 2
    .line 3
    sget-object v1, Lhd/f$b;->b:Lhd/f$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public c()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lid/c;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public d()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lid/a;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public e(Lqd/e;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lhd/f;->a:Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public execute()V
    .locals 3

    .line 1
    sget-object v0, Lhd/f$b;->c:Lhd/f$b;

    .line 2
    .line 3
    iput-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 4
    .line 5
    iget-object v0, p0, Lhd/f;->a:Ljava/util/Collection;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lqd/e;

    .line 22
    .line 23
    iget-object v2, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {v1, p0, v2}, Lqd/e;->i(Lhd/f;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v0, Lhd/f$b;->d:Lhd/f$b;

    .line 30
    .line 31
    iput-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 32
    .line 33
    iget-boolean v0, p0, Lhd/f;->d:Z

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lhd/f;->c()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lhd/f;->d()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    iget-object v0, p0, Lhd/f;->e:Lhd/c;

    .line 50
    .line 51
    invoke-virtual {v0}, Lhd/c;->e()Lid/g;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lid/c;

    .line 56
    .line 57
    iget-object v2, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-direct {v1, v2}, Lid/c;-><init>(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, v1}, Lid/g;->a(Ljava/lang/Object;)Lhd/d;

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-virtual {p0}, Lhd/f;->d()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    iget-object v0, p0, Lhd/f;->e:Lhd/c;

    .line 73
    .line 74
    invoke-virtual {v0}, Lhd/c;->e()Lid/g;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lid/a;

    .line 79
    .line 80
    iget-object v2, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-direct {v1, v2}, Lid/a;-><init>(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v0, v1}, Lid/g;->a(Ljava/lang/Object;)Lhd/d;

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_1
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lhd/f;->d:Z

    .line 3
    .line 4
    return-void
.end method

.method public g(Lkd/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhd/f;->f:Lkd/e;

    .line 2
    .line 3
    return-void
.end method

.method public getError()Lkd/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lhd/f;->f:Lkd/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lhd/f;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Lhd/f;
    .locals 2

    .line 1
    iget-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 2
    .line 3
    sget-object v1, Lhd/f$b;->a:Lhd/f$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lhd/f$b;->b:Lhd/f$b;

    .line 12
    .line 13
    iput-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public hasError()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lhd/f;->f:Lkd/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public isRunning()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lhd/f;->c:Lhd/f$b;

    .line 2
    .line 3
    sget-object v1, Lhd/f$b;->c:Lhd/f$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
