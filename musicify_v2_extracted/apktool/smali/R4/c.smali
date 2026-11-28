.class public final LR4/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR4/c$a;
    }
.end annotation


# instance fields
.field public final a:LO4/s;

.field public final b:LO4/G;

.field public final c:Landroid/os/Bundle;

.field public d:Landroidx/lifecycle/u$b;

.field public final e:LO4/P;

.field public final f:Ljava/lang/String;

.field public final g:Landroid/os/Bundle;

.field public final h:Lk5/d;

.field public i:Z

.field public final j:Landroidx/lifecycle/D;

.field public k:Landroidx/lifecycle/u$b;

.field public final l:Landroidx/lifecycle/W;

.field public final m:Lai/t;


# direct methods
.method public constructor <init>(LO4/s;)V
    .locals 3

    .line 1
    const-string v0, "entry"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LR4/c;->a:LO4/s;

    .line 10
    .line 11
    iget-object v0, p1, LO4/s;->b:LO4/G;

    .line 12
    .line 13
    iput-object v0, p0, LR4/c;->b:LO4/G;

    .line 14
    .line 15
    iget-object v0, p1, LO4/s;->c:Landroid/os/Bundle;

    .line 16
    .line 17
    iput-object v0, p0, LR4/c;->c:Landroid/os/Bundle;

    .line 18
    .line 19
    iget-object v0, p1, LO4/s;->d:Landroidx/lifecycle/u$b;

    .line 20
    .line 21
    iput-object v0, p0, LR4/c;->d:Landroidx/lifecycle/u$b;

    .line 22
    .line 23
    iget-object v0, p1, LO4/s;->e:LO4/P;

    .line 24
    .line 25
    iput-object v0, p0, LR4/c;->e:LO4/P;

    .line 26
    .line 27
    iget-object v0, p1, LO4/s;->f:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, LR4/c;->f:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v0, p1, LO4/s;->g:Landroid/os/Bundle;

    .line 32
    .line 33
    iput-object v0, p0, LR4/c;->g:Landroid/os/Bundle;

    .line 34
    .line 35
    new-instance v0, Lm5/b;

    .line 36
    .line 37
    new-instance v1, LI/x0;

    .line 38
    .line 39
    const/16 v2, 0x9

    .line 40
    .line 41
    invoke-direct {v1, p1, v2}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, p1, v1}, Lm5/b;-><init>(Lk5/e;LI/x0;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, Lk5/d;

    .line 48
    .line 49
    invoke-direct {v1, v0}, Lk5/d;-><init>(Lm5/b;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, LR4/c;->h:Lk5/d;

    .line 53
    .line 54
    new-instance v0, LJ0/b;

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-direct {v0, v1}, LJ0/b;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v1, Landroidx/lifecycle/D;

    .line 65
    .line 66
    invoke-direct {v1, p1}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;)V

    .line 67
    .line 68
    .line 69
    iput-object v1, p0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 70
    .line 71
    sget-object p1, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    .line 72
    .line 73
    iput-object p1, p0, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 74
    .line 75
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Landroidx/lifecycle/W;

    .line 80
    .line 81
    iput-object p1, p0, LR4/c;->l:Landroidx/lifecycle/W;

    .line 82
    .line 83
    new-instance p1, LR4/b;

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    invoke-direct {p1, v0}, LR4/b;-><init>(I)V

    .line 87
    .line 88
    .line 89
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, LR4/c;->m:Lai/t;

    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object p0, p0, LR4/c;->c:Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    new-array v1, v0, [Lkotlin/Pair;

    .line 9
    .line 10
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, [Lkotlin/Pair;

    .line 15
    .line 16
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LR4/c;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LR4/c;->h:Lk5/d;

    .line 6
    .line 7
    iget-object v1, v0, Lk5/d;->a:Lm5/b;

    .line 8
    .line 9
    invoke-virtual {v1}, Lm5/b;->a()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, LR4/c;->i:Z

    .line 14
    .line 15
    iget-object v1, p0, LR4/c;->e:LO4/P;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, LR4/c;->a:LO4/s;

    .line 20
    .line 21
    invoke-static {v1}, Landroidx/lifecycle/U;->b(Lk5/e;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v1, p0, LR4/c;->g:Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lk5/d;->a(Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, LR4/c;->d:Landroidx/lifecycle/u$b;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget-object v2, p0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 42
    .line 43
    if-ge v0, v1, :cond_2

    .line 44
    .line 45
    iget-object p0, p0, LR4/c;->d:Landroidx/lifecycle/u$b;

    .line 46
    .line 47
    invoke-virtual {v2, p0}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget-object p0, p0, LR4/c;->k:Landroidx/lifecycle/u$b;

    .line 52
    .line 53
    invoke-virtual {v2, p0}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LR4/c;->a:LO4/s;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Lvi/d;->i()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "("

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, LR4/c;->f:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const/16 v2, 0x29

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, " destination="

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, LR4/c;->b:LO4/G;

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string v0, "toString(...)"

    .line 64
    .line 65
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method
