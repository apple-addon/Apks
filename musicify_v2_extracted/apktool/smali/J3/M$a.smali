.class public final LJ3/M$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public b:I

.field public c:J

.field public final d:LR3/v$b;

.field public e:Z

.field public f:Z

.field public final synthetic g:LJ3/M;


# direct methods
.method public constructor <init>(LJ3/M;Ljava/lang/String;ILR3/v$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/M$a;->g:LJ3/M;

    .line 5
    .line 6
    iput-object p2, p0, LJ3/M$a;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LJ3/M$a;->b:I

    .line 9
    .line 10
    if-nez p4, :cond_0

    .line 11
    .line 12
    const-wide/16 p1, -0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-wide p1, p4, LR3/v$b;->d:J

    .line 16
    .line 17
    :goto_0
    iput-wide p1, p0, LJ3/M$a;->c:J

    .line 18
    .line 19
    if-eqz p4, :cond_1

    .line 20
    .line 21
    invoke-virtual {p4}, LR3/v$b;->b()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iput-object p4, p0, LJ3/M$a;->d:LR3/v$b;

    .line 28
    .line 29
    :cond_1
    return-void
.end method


# virtual methods
.method public final a(LJ3/b$a;)Z
    .locals 6

    .line 1
    iget-object v0, p1, LJ3/b$a;->d:LR3/v$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, LJ3/M$a;->b:I

    .line 6
    .line 7
    iget p1, p1, LJ3/b$a;->c:I

    .line 8
    .line 9
    if-eq p0, p1, :cond_8

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v1, p0, LJ3/M$a;->c:J

    .line 13
    .line 14
    const-wide/16 v3, -0x1

    .line 15
    .line 16
    cmp-long v3, v1, v3

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-wide v3, v0, LR3/v$b;->d:J

    .line 22
    .line 23
    cmp-long v1, v3, v1

    .line 24
    .line 25
    if-lez v1, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget-object p0, p0, LJ3/M$a;->d:LR3/v$b;

    .line 29
    .line 30
    if-nez p0, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    iget-object p1, p1, LJ3/b$a;->b:Lz3/M;

    .line 34
    .line 35
    iget-object v1, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget-object v2, p0, LR3/v$b;->a:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {p1, v2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iget-wide v2, v0, LR3/v$b;->d:J

    .line 48
    .line 49
    iget-wide v4, p0, LR3/v$b;->d:J

    .line 50
    .line 51
    cmp-long v2, v2, v4

    .line 52
    .line 53
    if-ltz v2, :cond_8

    .line 54
    .line 55
    if-ge v1, p1, :cond_4

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    if-le v1, p1, :cond_5

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_5
    invoke-virtual {v0}, LR3/v$b;->b()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iget v1, p0, LR3/v$b;->b:I

    .line 66
    .line 67
    if-eqz p1, :cond_6

    .line 68
    .line 69
    iget p1, v0, LR3/v$b;->b:I

    .line 70
    .line 71
    if-gt p1, v1, :cond_7

    .line 72
    .line 73
    if-ne p1, v1, :cond_8

    .line 74
    .line 75
    iget p0, p0, LR3/v$b;->c:I

    .line 76
    .line 77
    iget p1, v0, LR3/v$b;->c:I

    .line 78
    .line 79
    if-le p1, p0, :cond_8

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_6
    const/4 p0, -0x1

    .line 83
    iget p1, v0, LR3/v$b;->e:I

    .line 84
    .line 85
    if-eq p1, p0, :cond_7

    .line 86
    .line 87
    if-le p1, v1, :cond_8

    .line 88
    .line 89
    :cond_7
    :goto_0
    const/4 p0, 0x1

    .line 90
    return p0

    .line 91
    :cond_8
    :goto_1
    const/4 p0, 0x0

    .line 92
    return p0
.end method

.method public final b(Lz3/M;Lz3/M;)Z
    .locals 6

    .line 1
    iget v0, p0, LJ3/M$a;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lz3/M;->o()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    if-lt v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Lz3/M;->o()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-ge v0, p1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move v0, v3

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget-object v1, p0, LJ3/M$a;->g:LJ3/M;

    .line 21
    .line 22
    iget-object v4, v1, LJ3/M;->a:Lz3/M$d;

    .line 23
    .line 24
    invoke-virtual {p1, v0, v4}, Lz3/M;->n(ILz3/M$d;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, v1, LJ3/M;->a:Lz3/M$d;

    .line 28
    .line 29
    iget v4, v0, Lz3/M$d;->o:I

    .line 30
    .line 31
    :goto_0
    iget v5, v0, Lz3/M$d;->p:I

    .line 32
    .line 33
    if-gt v4, v5, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1, v4}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {p2, v5}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eq v5, v3, :cond_2

    .line 44
    .line 45
    iget-object p1, v1, LJ3/M;->b:Lz3/M$b;

    .line 46
    .line 47
    invoke-virtual {p2, v5, p1, v2}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget v0, p1, Lz3/M$b;->c:I

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :goto_1
    iput v0, p0, LJ3/M$a;->b:I

    .line 58
    .line 59
    if-ne v0, v3, :cond_3

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    iget-object p0, p0, LJ3/M$a;->d:LR3/v$b;

    .line 63
    .line 64
    if-nez p0, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    iget-object p0, p0, LR3/v$b;->a:Ljava/lang/Object;

    .line 68
    .line 69
    invoke-virtual {p2, p0}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eq p0, v3, :cond_5

    .line 74
    .line 75
    :goto_2
    const/4 p0, 0x1

    .line 76
    return p0

    .line 77
    :cond_5
    :goto_3
    return v2
.end method
