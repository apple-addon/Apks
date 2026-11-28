.class public final Lxd/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lod/u;

.field public final b:Lud/n;

.field public final c:Lod/a;

.field public d:Ljava/lang/Object;

.field public final e:Lhd/p$b;

.field public final f:Z


# direct methods
.method public constructor <init>(Lod/u;Lud/n;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxd/j;->a:Lod/u;

    .line 5
    .line 6
    iput-object p2, p0, Lxd/j;->b:Lud/n;

    .line 7
    .line 8
    sget-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 9
    .line 10
    iget-object v1, p2, Lud/n;->d:Lod/a;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-object v2, p2, Lud/n;->e:Lud/a;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lod/a;->y(Lde/f;)Lhd/p$b;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v0, v1}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object v1, v0

    .line 31
    :goto_0
    iget-object p2, p2, Lod/b;->a:Lod/g;

    .line 32
    .line 33
    iget-object p2, p2, Lod/g;->b:Ljava/lang/Class;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {v1, v0}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_1
    iget-object p2, p1, Lqd/g;->h:Lqd/d;

    .line 50
    .line 51
    iget-object p2, p2, Lqd/d;->a:Lhd/p$b;

    .line 52
    .line 53
    if-nez p2, :cond_3

    .line 54
    .line 55
    move-object p2, v0

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    invoke-virtual {p2, v0}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    :goto_2
    iput-object p2, p0, Lxd/j;->e:Lhd/p$b;

    .line 62
    .line 63
    iget-object p2, v0, Lhd/p$b;->a:Lhd/p$a;

    .line 64
    .line 65
    sget-object v0, Lhd/p$a;->NON_DEFAULT:Lhd/p$a;

    .line 66
    .line 67
    if-ne p2, v0, :cond_4

    .line 68
    .line 69
    const/4 p2, 0x1

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/4 p2, 0x0

    .line 72
    :goto_3
    iput-boolean p2, p0, Lxd/j;->f:Z

    .line 73
    .line 74
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lxd/j;->c:Lod/a;

    .line 79
    .line 80
    return-void
.end method


# virtual methods
.method public final a(Lud/g;ZLod/g;)Lod/g;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/j;->c:Lod/a;

    .line 2
    .line 3
    iget-object p0, p0, Lxd/j;->a:Lod/u;

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1, p3}, Lod/a;->a0(Lqd/f;Lde/f;Lod/g;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq p0, p3, :cond_2

    .line 11
    .line 12
    iget-object p2, p0, Lod/g;->b:Ljava/lang/Class;

    .line 13
    .line 14
    iget-object p3, p3, Lod/g;->b:Ljava/lang/Class;

    .line 15
    .line 16
    invoke-virtual {p2, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p3, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    :goto_0
    move-object p3, p0

    .line 30
    move p2, v1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v1, "Illegal concrete-type annotation for method \'"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lde/f;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "\': class "

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string p1, " not a super-type of (declared) class "

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_2
    :goto_1
    invoke-virtual {v0, p1}, Lod/a;->H(Lde/f;)Lpd/e$b;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_4

    .line 85
    .line 86
    sget-object p1, Lpd/e$b;->DEFAULT_TYPING:Lpd/e$b;

    .line 87
    .line 88
    if-eq p0, p1, :cond_4

    .line 89
    .line 90
    sget-object p1, Lpd/e$b;->STATIC:Lpd/e$b;

    .line 91
    .line 92
    if-ne p0, p1, :cond_3

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    const/4 v1, 0x0

    .line 96
    :goto_2
    move p2, v1

    .line 97
    :cond_4
    if-eqz p2, :cond_5

    .line 98
    .line 99
    invoke-virtual {p3}, Lod/g;->E1()Lod/g;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_5
    const/4 p0, 0x0

    .line 105
    return-object p0
.end method
