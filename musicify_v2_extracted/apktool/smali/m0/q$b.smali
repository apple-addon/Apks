.class public final Lm0/q$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp0/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm0/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Lb9/i;

.field public b:I

.field public c:J

.field public d:Z

.field public final synthetic e:Lm0/q;


# direct methods
.method public constructor <init>(Lm0/q;Lb9/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/q$b;->e:Lm0/q;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/q$b;->a:Lb9/i;

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lm0/q$b;->b:I

    .line 10
    .line 11
    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide p1, p0, Lm0/q$b;->c:J

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lm0/q$b;->d:Z

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    sget-object v0, Lm0/q$a;->None:Lm0/q$a;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/q$b;->e:Lm0/q;

    .line 4
    .line 5
    iget-object v2, v1, Lm0/q;->r:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-boolean p0, p0, Lm0/q$b;->d:Z

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Lm0/q;->r()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final b(J)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final c(JLp0/E;I)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lm0/q$b;->e:Lm0/q;

    .line 2
    .line 3
    iget-object v1, v0, Lm0/q;->b:Ll0/l1;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll0/l1;->c()Lz1/Q;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    iget-boolean v1, v0, Lm0/q;->j:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eqz v6, :cond_2

    .line 15
    .line 16
    iget-object v1, v0, Lm0/q;->a:Ll0/m1;

    .line 17
    .line 18
    invoke-virtual {v1}, Ll0/m1;->d()Lk0/b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v1, 0x2

    .line 32
    const/4 v8, 0x1

    .line 33
    if-lt p4, v1, :cond_1

    .line 34
    .line 35
    move v2, v8

    .line 36
    :cond_1
    iput-boolean v2, p0, Lm0/q$b;->d:Z

    .line 37
    .line 38
    sget-object p4, Lm0/q$a;->Mouse:Lm0/q$a;

    .line 39
    .line 40
    iget-object v1, v0, Lm0/q;->r:Lz0/C0;

    .line 41
    .line 42
    invoke-virtual {v1, p4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p4, p0, Lm0/q$b;->a:Lb9/i;

    .line 46
    .line 47
    invoke-virtual {p4}, Lb9/i;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    const/4 p4, -0x1

    .line 51
    iput p4, v0, Lm0/q;->w:I

    .line 52
    .line 53
    iput p4, p0, Lm0/q$b;->b:I

    .line 54
    .line 55
    iput-wide p1, p0, Lm0/q$b;->c:J

    .line 56
    .line 57
    const/4 v7, 0x1

    .line 58
    move-object v2, p0

    .line 59
    move-wide v3, p1

    .line 60
    move-object v5, p3

    .line 61
    invoke-virtual/range {v2 .. v7}, Lm0/q$b;->f(JLp0/E;Lz1/Q;Z)J

    .line 62
    .line 63
    .line 64
    move-result-wide p0

    .line 65
    const/16 p2, 0x20

    .line 66
    .line 67
    shr-long/2addr p0, p2

    .line 68
    long-to-int p0, p0

    .line 69
    iput p0, v2, Lm0/q$b;->b:I

    .line 70
    .line 71
    return v8

    .line 72
    :cond_2
    :goto_0
    return v2
.end method

.method public final d(JLp0/E;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lm0/q$b;->e:Lm0/q;

    .line 2
    .line 3
    iget-object v1, v0, Lm0/q;->b:Ll0/l1;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll0/l1;->c()Lz1/Q;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    iget-boolean v1, v0, Lm0/q;->j:Z

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eqz v6, :cond_2

    .line 15
    .line 16
    iget-object v0, v0, Lm0/q;->a:Ll0/m1;

    .line 17
    .line 18
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-wide v0, v0, Lk0/b;->d:J

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    move-object v2, p0

    .line 39
    move-wide v3, p1

    .line 40
    move-object v5, p3

    .line 41
    invoke-virtual/range {v2 .. v7}, Lm0/q$b;->f(JLp0/E;Lz1/Q;Z)J

    .line 42
    .line 43
    .line 44
    move-result-wide p0

    .line 45
    invoke-static {v0, v1, p0, p1}, Lz1/W;->c(JJ)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-nez p0, :cond_1

    .line 50
    .line 51
    iput-boolean v8, v2, Lm0/q$b;->d:Z

    .line 52
    .line 53
    :cond_1
    const/4 p0, 0x1

    .line 54
    return p0

    .line 55
    :cond_2
    :goto_0
    return v8
.end method

.method public final e(J)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lm0/q$b;->e:Lm0/q;

    .line 2
    .line 3
    iget-object v1, v0, Lm0/q;->b:Ll0/l1;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll0/l1;->c()Lz1/Q;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    iget-boolean v1, v0, Lm0/q;->j:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    if-eqz v6, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, Lm0/q;->a:Ll0/m1;

    .line 17
    .line 18
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v0, v0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput-boolean v2, p0, Lm0/q$b;->d:Z

    .line 32
    .line 33
    iget-object v0, p0, Lm0/q$b;->a:Lb9/i;

    .line 34
    .line 35
    invoke-virtual {v0}, Lb9/i;->invoke()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object v5, Lp0/E$a;->a:LJ3/k;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    move-object v2, p0

    .line 42
    move-wide v3, p1

    .line 43
    invoke-virtual/range {v2 .. v7}, Lm0/q$b;->f(JLp0/E;Lz1/Q;Z)J

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_1
    :goto_0
    return v2
.end method

.method public final f(JLp0/E;Lz1/Q;Z)J
    .locals 9

    .line 1
    iget-object p4, p4, Lz1/Q;->a:Lz1/P;

    .line 2
    .line 3
    iget-object p4, p4, Lz1/P;->a:Lz1/c;

    .line 4
    .line 5
    iget-object p4, p4, Lz1/c;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    iget v0, p0, Lm0/q$b;->b:I

    .line 12
    .line 13
    iget-object v1, p0, Lm0/q$b;->e:Lm0/q;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-ltz v0, :cond_0

    .line 17
    .line 18
    if-gt v0, p4, :cond_0

    .line 19
    .line 20
    :goto_0
    move v3, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object p4, v1, Lm0/q;->b:Ll0/l1;

    .line 23
    .line 24
    iget-wide v3, p0, Lm0/q$b;->c:J

    .line 25
    .line 26
    invoke-virtual {p4, v3, v4, v2}, Ll0/l1;->d(JZ)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object p4, v1, Lm0/q;->b:Ll0/l1;

    .line 32
    .line 33
    invoke-virtual {p4, p1, p2, v2}, Ll0/l1;->d(JZ)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    iget-object p1, v1, Lm0/q;->a:Ll0/m1;

    .line 38
    .line 39
    invoke-virtual {p1}, Ll0/m1;->d()Lk0/b;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    move-object v6, p3

    .line 46
    move v8, p5

    .line 47
    invoke-virtual/range {v1 .. v8}, Lm0/q;->A(Lk0/b;IIZLp0/E;ZZ)J

    .line 48
    .line 49
    .line 50
    move-result-wide p1

    .line 51
    iget p3, p0, Lm0/q$b;->b:I

    .line 52
    .line 53
    const/4 p4, -0x1

    .line 54
    const/16 p5, 0x20

    .line 55
    .line 56
    if-ne p3, p4, :cond_1

    .line 57
    .line 58
    invoke-static {p1, p2}, Lz1/W;->d(J)Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    if-nez p3, :cond_1

    .line 63
    .line 64
    shr-long p3, p1, p5

    .line 65
    .line 66
    long-to-int p3, p3

    .line 67
    iput p3, p0, Lm0/q$b;->b:I

    .line 68
    .line 69
    :cond_1
    invoke-static {p1, p2}, Lz1/W;->h(J)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    const-wide p3, 0xffffffffL

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    and-long/2addr p3, p1

    .line 81
    long-to-int p0, p3

    .line 82
    shr-long/2addr p1, p5

    .line 83
    long-to-int p1, p1

    .line 84
    invoke-static {p0, p1}, LNj/u0;->d(II)J

    .line 85
    .line 86
    .line 87
    move-result-wide p1

    .line 88
    :cond_2
    iget-object p0, v1, Lm0/q;->a:Ll0/m1;

    .line 89
    .line 90
    invoke-virtual {p0, p1, p2}, Ll0/m1;->j(J)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lm0/L;->Selection:Lm0/L;

    .line 94
    .line 95
    invoke-virtual {v1, p0}, Lm0/q;->w(Lm0/L;)V

    .line 96
    .line 97
    .line 98
    return-wide p1
.end method
