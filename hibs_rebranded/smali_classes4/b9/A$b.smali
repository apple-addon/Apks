.class public Lb9/A$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb9/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Lb9/y;

.field public b:Lb9/x;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:Lb9/q;

.field public f:Lb9/r$b;

.field public g:Lb9/B;

.field public h:Lb9/A;

.field public i:Lb9/A;

.field public j:Lb9/A;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lb9/A$b;->c:I

    .line 4
    new-instance v0, Lb9/r$b;

    invoke-direct {v0}, Lb9/r$b;-><init>()V

    iput-object v0, p0, Lb9/A$b;->f:Lb9/r$b;

    return-void
.end method

.method public constructor <init>(Lb9/A;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput v0, p0, Lb9/A$b;->c:I

    .line 7
    invoke-static {p1}, Lb9/A;->a(Lb9/A;)Lb9/y;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->a:Lb9/y;

    .line 8
    invoke-static {p1}, Lb9/A;->b(Lb9/A;)Lb9/x;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->b:Lb9/x;

    .line 9
    invoke-static {p1}, Lb9/A;->c(Lb9/A;)I

    move-result v0

    iput v0, p0, Lb9/A$b;->c:I

    .line 10
    invoke-static {p1}, Lb9/A;->d(Lb9/A;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->d:Ljava/lang/String;

    .line 11
    invoke-static {p1}, Lb9/A;->e(Lb9/A;)Lb9/q;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->e:Lb9/q;

    .line 12
    invoke-static {p1}, Lb9/A;->f(Lb9/A;)Lb9/r;

    move-result-object v0

    invoke-virtual {v0}, Lb9/r;->f()Lb9/r$b;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->f:Lb9/r$b;

    .line 13
    invoke-static {p1}, Lb9/A;->g(Lb9/A;)Lb9/B;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->g:Lb9/B;

    .line 14
    invoke-static {p1}, Lb9/A;->h(Lb9/A;)Lb9/A;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->h:Lb9/A;

    .line 15
    invoke-static {p1}, Lb9/A;->i(Lb9/A;)Lb9/A;

    move-result-object v0

    iput-object v0, p0, Lb9/A$b;->i:Lb9/A;

    .line 16
    invoke-static {p1}, Lb9/A;->j(Lb9/A;)Lb9/A;

    move-result-object p1

    iput-object p1, p0, Lb9/A$b;->j:Lb9/A;

    return-void
.end method

.method public synthetic constructor <init>(Lb9/A;Lb9/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lb9/A$b;-><init>(Lb9/A;)V

    return-void
.end method

.method public static synthetic a(Lb9/A$b;)Lb9/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->a:Lb9/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lb9/A$b;)Lb9/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->b:Lb9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lb9/A$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lb9/A$b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lb9/A$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lb9/A$b;)Lb9/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->e:Lb9/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lb9/A$b;)Lb9/r$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->f:Lb9/r$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lb9/A$b;)Lb9/B;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->g:Lb9/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lb9/A$b;)Lb9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->h:Lb9/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lb9/A$b;)Lb9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->i:Lb9/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lb9/A$b;)Lb9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A$b;->j:Lb9/A;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public k(Ljava/lang/String;Ljava/lang/String;)Lb9/A$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A$b;->f:Lb9/r$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lb9/r$b;->c(Ljava/lang/String;Ljava/lang/String;)Lb9/r$b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public l(Lb9/B;)Lb9/A$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/A$b;->g:Lb9/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Lb9/A;
    .locals 3

    .line 1
    iget-object v0, p0, Lb9/A$b;->a:Lb9/y;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lb9/A$b;->b:Lb9/x;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v0, p0, Lb9/A$b;->c:I

    .line 10
    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lb9/A;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, v1}, Lb9/A;-><init>(Lb9/A$b;Lb9/A$a;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "code < 0: "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget v2, p0, Lb9/A$b;->c:I

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string v1, "protocol == null"

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "request == null"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0
.end method

.method public n(Lb9/A;)Lb9/A$b;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "cacheResponse"

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Lb9/A$b;->p(Ljava/lang/String;Lb9/A;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lb9/A$b;->i:Lb9/A;

    .line 9
    .line 10
    return-object p0
.end method

.method public final o(Lb9/A;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lb9/A;->g(Lb9/A;)Lb9/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "priorResponse.body != null"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final p(Ljava/lang/String;Lb9/A;)V
    .locals 1

    .line 1
    invoke-static {p2}, Lb9/A;->g(Lb9/A;)Lb9/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-static {p2}, Lb9/A;->h(Lb9/A;)Lb9/A;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-static {p2}, Lb9/A;->i(Lb9/A;)Lb9/A;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-static {p2}, Lb9/A;->j(Lb9/A;)Lb9/A;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, ".priorResponse != null"

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p2

    .line 49
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string p1, ".cacheResponse != null"

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p2

    .line 72
    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p1, ".networkResponse != null"

    .line 83
    .line 84
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p2

    .line 95
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string p1, ".body != null"

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p2
.end method

.method public q(I)Lb9/A$b;
    .locals 0

    .line 1
    iput p1, p0, Lb9/A$b;->c:I

    .line 2
    .line 3
    return-object p0
.end method

.method public r(Lb9/q;)Lb9/A$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/A$b;->e:Lb9/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;)Lb9/A$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A$b;->f:Lb9/r$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lb9/r$b;->j(Ljava/lang/String;Ljava/lang/String;)Lb9/r$b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public t(Lb9/r;)Lb9/A$b;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lb9/r;->f()Lb9/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lb9/A$b;->f:Lb9/r$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public u(Ljava/lang/String;)Lb9/A$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/A$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public v(Lb9/A;)Lb9/A$b;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "networkResponse"

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Lb9/A$b;->p(Ljava/lang/String;Lb9/A;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lb9/A$b;->h:Lb9/A;

    .line 9
    .line 10
    return-object p0
.end method

.method public w(Lb9/A;)Lb9/A$b;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb9/A$b;->o(Lb9/A;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iput-object p1, p0, Lb9/A$b;->j:Lb9/A;

    .line 7
    .line 8
    return-object p0
.end method

.method public x(Lb9/x;)Lb9/A$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/A$b;->b:Lb9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public y(Ljava/lang/String;)Lb9/A$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A$b;->f:Lb9/r$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lb9/r$b;->i(Ljava/lang/String;)Lb9/r$b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public z(Lb9/y;)Lb9/A$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/A$b;->a:Lb9/y;

    .line 2
    .line 3
    return-object p0
.end method
