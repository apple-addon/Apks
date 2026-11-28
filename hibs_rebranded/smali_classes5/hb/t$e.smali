.class public Lhb/t$e;
.super Lib/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public a:I

.field public b:Lib/g;

.field public c:Lgb/l$c;

.field public d:I

.field public e:I

.field public f:Lhb/t$g;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lib/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public k(Lib/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Lib/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lhb/t$e;->a:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lib/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Lib/a;->e()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p1}, Lib/a;->e()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iput v2, p0, Lhb/t$e;->d:I

    .line 24
    .line 25
    invoke-virtual {p1}, Lib/a;->e()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iput v2, p0, Lhb/t$e;->e:I

    .line 30
    .line 31
    invoke-virtual {p1}, Lib/a;->e()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 38
    .line 39
    iget-object v0, p0, Lhb/t$e;->b:Lib/g;

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Lib/g;->k(Lib/a;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    if-eqz v1, :cond_2

    .line 45
    .line 46
    iget-object v0, p0, Lhb/t$e;->c:Lgb/l$c;

    .line 47
    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    new-instance v0, Lgb/l$c;

    .line 51
    .line 52
    invoke-direct {v0}, Lgb/l$c;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lhb/t$e;->c:Lgb/l$c;

    .line 56
    .line 57
    :cond_1
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 58
    .line 59
    iget-object v0, p0, Lhb/t$e;->c:Lgb/l$c;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lgb/l$c;->k(Lib/a;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    if-eqz v2, :cond_4

    .line 65
    .line 66
    iget-object v0, p0, Lhb/t$e;->f:Lhb/t$g;

    .line 67
    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    new-instance v0, Lhb/t$g;

    .line 71
    .line 72
    invoke-direct {v0}, Lhb/t$g;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lhb/t$e;->f:Lhb/t$g;

    .line 76
    .line 77
    :cond_3
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 78
    .line 79
    iget-object v0, p0, Lhb/t$e;->f:Lhb/t$g;

    .line 80
    .line 81
    invoke-virtual {v0, p1}, Lhb/t$g;->k(Lib/a;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    return-void
.end method

.method public m(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lib/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget v0, p0, Lhb/t$e;->a:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lhb/t$e;->b:Lib/g;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lhb/t$e;->c:Lgb/l$c;

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lhb/t$e;->d:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Lhb/t$e;->e:I

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lib/a;->k(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lhb/t$e;->f:Lhb/t$g;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Lib/a;->l(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lhb/t$e;->b:Lib/g;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lib/g;->m(Lib/a;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v0, p0, Lhb/t$e;->c:Lgb/l$c;

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lgb/l$c;->m(Lib/a;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v0, p0, Lhb/t$e;->f:Lhb/t$g;

    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    iget-object p1, p1, Lib/a;->g:Lib/a;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lhb/t$g;->m(Lib/a;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method
