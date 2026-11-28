.class public final Lcom/google/android/gms/internal/cast/R1;
.super Lce/m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/f2;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/f2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/R1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 2
    .line 3
    invoke-direct {p0}, Lce/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTransferFailed(II)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 16
    .line 17
    const-string v2, "onTransferFailed with type = %d and reason = %d"

    .line 18
    .line 19
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/R1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 44
    .line 45
    .line 46
    iget-object v2, v1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 47
    .line 48
    check-cast v2, Lcom/google/android/gms/internal/cast/c3;

    .line 49
    .line 50
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/cast/c3;->z(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 54
    .line 55
    .line 56
    iget-object p1, v1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 57
    .line 58
    check-cast p1, Lcom/google/android/gms/internal/cast/c3;

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/cast/c3;->A(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lcom/google/android/gms/internal/cast/c3;

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/j3;->i(Lcom/google/android/gms/internal/cast/c3;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 77
    .line 78
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 79
    .line 80
    const/16 v0, 0xe8

    .line 81
    .line 82
    invoke-virtual {p2, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 83
    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/f2;->i:Z

    .line 87
    .line 88
    return-void
.end method

.method public final onTransferred(ILbe/q;)V
    .locals 2

    .line 1
    sget-object p2, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 12
    .line 13
    const-string v1, "onTransferred with type = %d"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/R1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 26
    .line 27
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 43
    .line 44
    check-cast v1, Lcom/google/android/gms/internal/cast/c3;

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/cast/c3;->z(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Lcom/google/android/gms/internal/cast/c3;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/cast/j3;->i(Lcom/google/android/gms/internal/cast/c3;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 63
    .line 64
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 65
    .line 66
    const/16 v0, 0xe7

    .line 67
    .line 68
    invoke-virtual {p2, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/f2;->i:Z

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 76
    .line 77
    return-void
.end method

.method public final onTransferring(I)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 12
    .line 13
    const-string v2, "onTransferring with type = %d"

    .line 14
    .line 15
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/R1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/google/android/gms/internal/cast/f2;->i:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 43
    .line 44
    .line 45
    iget-object v2, v1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 46
    .line 47
    check-cast v2, Lcom/google/android/gms/internal/cast/c3;

    .line 48
    .line 49
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/cast/c3;->z(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/google/android/gms/internal/cast/c3;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/j3;->i(Lcom/google/android/gms/internal/cast/c3;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 68
    .line 69
    const/16 v0, 0xe6

    .line 70
    .line 71
    invoke-virtual {p0, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
