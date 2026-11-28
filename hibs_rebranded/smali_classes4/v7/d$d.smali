.class public Lv7/d$d;
.super Lv7/o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d;->y(Lv7/m;ILv7/d$l;Ly7/a;Lv7/g$g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic r:Lv7/d$l;

.field public final synthetic s:Lv7/m;

.field public final synthetic t:Ly7/a;

.field public final synthetic u:Lv7/g$g;

.field public final synthetic v:I

.field public final synthetic w:Lv7/d;


# direct methods
.method public constructor <init>(Lv7/d;Lv7/m;Lv7/d$l;Lv7/m;Ly7/a;Lv7/g$g;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 2
    .line 3
    iput-object p3, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 4
    .line 5
    iput-object p4, p0, Lv7/d$d;->s:Lv7/m;

    .line 6
    .line 7
    iput-object p5, p0, Lv7/d$d;->t:Ly7/a;

    .line 8
    .line 9
    iput-object p6, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 10
    .line 11
    iput p7, p0, Lv7/d$d;->v:I

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lv7/o;-><init>(Lv7/m;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic U(Lv7/d$d;Lv7/m;ILv7/d$l;Ly7/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lv7/d$d;->W(Lv7/m;ILv7/d$l;Ly7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V(Lv7/d$d;Lv7/m;ILv7/d$l;Ly7/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lv7/d$d;->X(Lv7/m;ILv7/d$l;Ly7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public N(Ljava/lang/Exception;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lv7/d$d;->s:Lv7/m;

    .line 4
    .line 5
    const-string v1, "exception during response"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lv7/m;->y(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 11
    .line 12
    invoke-virtual {v0}, Lu7/M;->isCancelled()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    instance-of v0, p1, Lr7/c;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lv7/d$d;->s:Lv7/m;

    .line 24
    .line 25
    const-string v1, "SSL Exception"

    .line 26
    .line 27
    invoke-virtual {v0, v1, p1}, Lv7/m;->y(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, Lr7/c;

    .line 32
    .line 33
    iget-object v1, p0, Lv7/d$d;->s:Lv7/m;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lv7/m;->C(Lr7/c;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lr7/c;->a()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    invoke-virtual {p0}, Lv7/o;->socket()Lr7/A;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    invoke-super {p0, p1}, Lv7/o;->N(Ljava/lang/Exception;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    :cond_4
    invoke-virtual {p0}, Lv7/o;->headers()Lv7/B;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_5

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    iget-object v1, p0, Lv7/d$d;->w:Lv7/d;

    .line 72
    .line 73
    iget-object v2, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 74
    .line 75
    iget-object v5, p0, Lv7/d$d;->s:Lv7/m;

    .line 76
    .line 77
    iget-object v6, p0, Lv7/d$d;->t:Ly7/a;

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    move-object v3, p1

    .line 81
    invoke-static/range {v1 .. v6}, Lv7/d;->g(Lv7/d;Lv7/d$l;Ljava/lang/Exception;Lv7/o;Lv7/m;Ly7/a;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    iget-object v0, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 85
    .line 86
    iput-object p1, v0, Lv7/g$g;->k:Ljava/lang/Exception;

    .line 87
    .line 88
    iget-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 89
    .line 90
    iget-object p1, p1, Lv7/d;->a:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Lv7/g;

    .line 107
    .line 108
    iget-object v1, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 109
    .line 110
    invoke-interface {v0, v1}, Lv7/g;->g(Lv7/g$g;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_6
    return-void
.end method

.method public Q()V
    .locals 3

    .line 1
    invoke-super {p0}, Lv7/o;->Q()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 5
    .line 6
    invoke-virtual {v0}, Lu7/M;->isCancelled()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 14
    .line 15
    iget-object v1, v0, Lv7/d$l;->m:Ljava/lang/Runnable;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v0, v0, Lv7/d$l;->l:Lu7/a;

    .line 20
    .line 21
    invoke-interface {v0}, Lu7/a;->cancel()Z

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lv7/d$d;->s:Lv7/m;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "Received headers:\n"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lv7/o;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Lv7/m;->A(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lv7/d$d;->w:Lv7/d;

    .line 51
    .line 52
    iget-object v0, v0, Lv7/d;->a:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lv7/g;

    .line 69
    .line 70
    iget-object v2, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 71
    .line 72
    invoke-interface {v1, v2}, Lv7/g;->h(Lv7/g$d;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    return-void
.end method

.method public S(Ljava/lang/Exception;)V
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lv7/d$d;->w:Lv7/d;

    .line 4
    .line 5
    iget-object v1, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 6
    .line 7
    iget-object v4, p0, Lv7/d$d;->s:Lv7/m;

    .line 8
    .line 9
    iget-object v5, p0, Lv7/d$d;->t:Ly7/a;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v2, p1

    .line 13
    invoke-static/range {v0 .. v5}, Lv7/d;->g(Lv7/d;Lv7/d$l;Ljava/lang/Exception;Lv7/o;Lv7/m;Ly7/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 18
    .line 19
    const-string v0, "request completed"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lv7/m;->A(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 25
    .line 26
    invoke-virtual {p1}, Lu7/M;->isCancelled()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object p1, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 34
    .line 35
    iget-object v0, p1, Lv7/d$l;->m:Ljava/lang/Runnable;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lv7/o;->k:Lv7/B;

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    iget-object p1, p1, Lv7/d$l;->l:Lu7/a;

    .line 44
    .line 45
    invoke-interface {p1}, Lu7/a;->cancel()Z

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 49
    .line 50
    iget-object v0, p0, Lv7/d$d;->w:Lv7/d;

    .line 51
    .line 52
    iget-object v0, v0, Lv7/d;->e:Lr7/y;

    .line 53
    .line 54
    iget-object v1, p1, Lv7/d$l;->m:Ljava/lang/Runnable;

    .line 55
    .line 56
    iget-object v2, p0, Lv7/d$d;->s:Lv7/m;

    .line 57
    .line 58
    invoke-static {v2}, Lv7/d;->i(Lv7/m;)J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    invoke-virtual {v0, v1, v2, v3}, Lr7/y;->e0(Ljava/lang/Runnable;J)Lu7/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p1, Lv7/d$l;->l:Lu7/a;

    .line 67
    .line 68
    :cond_2
    iget-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 69
    .line 70
    iget-object p1, p1, Lv7/d;->a:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Lv7/g;

    .line 87
    .line 88
    iget-object v1, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 89
    .line 90
    invoke-interface {v0, v1}, Lv7/g;->c(Lv7/g$f;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    return-void
.end method

.method public final synthetic W(Lv7/m;ILv7/d$l;Ly7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/d$d;->w:Lv7/d;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lv7/d;->l(Lv7/d;Lv7/m;ILv7/d$l;Ly7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic X(Lv7/m;ILv7/d$l;Ly7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/d$d;->w:Lv7/d;

    .line 2
    .line 3
    add-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    invoke-static {v0, p1, p2, p3, p4}, Lv7/d;->l(Lv7/d;Lv7/m;ILv7/d$l;Ly7/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public j(Lr7/I;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 2
    .line 3
    iput-object p1, v0, Lv7/g$b;->j:Lr7/I;

    .line 4
    .line 5
    iget-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 6
    .line 7
    iget-object p1, p1, Lv7/d;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lv7/g;

    .line 24
    .line 25
    iget-object v1, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 26
    .line 27
    invoke-interface {v0, v1}, Lv7/g;->b(Lv7/g$b;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 32
    .line 33
    iget-object p1, p1, Lv7/g$b;->j:Lr7/I;

    .line 34
    .line 35
    invoke-super {p0, p1}, Lr7/P;->j(Lr7/I;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 39
    .line 40
    iget-object p1, p1, Lv7/d;->a:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lv7/g;

    .line 57
    .line 58
    iget-object v1, p0, Lv7/d$d;->u:Lv7/g$g;

    .line 59
    .line 60
    invoke-interface {v0, v1}, Lv7/g;->f(Lv7/g$h;)Lv7/m;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 67
    .line 68
    iget-wide v0, p1, Lv7/m;->l:J

    .line 69
    .line 70
    iput-wide v0, v4, Lv7/m;->l:J

    .line 71
    .line 72
    iget v0, p1, Lv7/m;->k:I

    .line 73
    .line 74
    iput v0, v4, Lv7/m;->k:I

    .line 75
    .line 76
    iget-object v0, p1, Lv7/m;->j:Ljava/lang/String;

    .line 77
    .line 78
    iput-object v0, v4, Lv7/m;->j:Ljava/lang/String;

    .line 79
    .line 80
    iget-object v0, p1, Lv7/m;->h:Ljava/lang/String;

    .line 81
    .line 82
    iput-object v0, v4, Lv7/m;->h:Ljava/lang/String;

    .line 83
    .line 84
    iget p1, p1, Lv7/m;->i:I

    .line 85
    .line 86
    iput p1, v4, Lv7/m;->i:I

    .line 87
    .line 88
    invoke-static {v4}, Lv7/d;->j(Lv7/m;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 92
    .line 93
    const-string v0, "Response intercepted by middleware"

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Lv7/m;->z(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    const-string p1, "Request initiated by middleware intercept by middleware"

    .line 99
    .line 100
    invoke-virtual {v4, p1}, Lv7/m;->z(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 104
    .line 105
    iget-object p1, p1, Lv7/d;->e:Lr7/y;

    .line 106
    .line 107
    iget v5, p0, Lv7/d$d;->v:I

    .line 108
    .line 109
    iget-object v6, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 110
    .line 111
    iget-object v7, p0, Lv7/d$d;->t:Ly7/a;

    .line 112
    .line 113
    new-instance v0, Lv7/e;

    .line 114
    .line 115
    move-object v2, v0

    .line 116
    move-object v3, p0

    .line 117
    invoke-direct/range {v2 .. v7}, Lv7/e;-><init>(Lv7/d$d;Lv7/m;ILv7/d$l;Ly7/a;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 121
    .line 122
    .line 123
    new-instance p1, Ls7/d$a;

    .line 124
    .line 125
    invoke-direct {p1}, Ls7/d$a;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1}, Lr7/J;->m(Ls7/d;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_2
    iget-object p1, p0, Lv7/o;->k:Lv7/B;

    .line 133
    .line 134
    invoke-virtual {p0}, Lv7/o;->code()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    const/16 v1, 0x12d

    .line 139
    .line 140
    if-eq v0, v1, :cond_3

    .line 141
    .line 142
    const/16 v1, 0x12e

    .line 143
    .line 144
    if-eq v0, v1, :cond_3

    .line 145
    .line 146
    const/16 v1, 0x133

    .line 147
    .line 148
    if-ne v0, v1, :cond_6

    .line 149
    .line 150
    :cond_3
    iget-object v0, p0, Lv7/d$d;->s:Lv7/m;

    .line 151
    .line 152
    invoke-virtual {v0}, Lv7/m;->h()Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_6

    .line 157
    .line 158
    const-string v0, "Location"

    .line 159
    .line 160
    invoke-virtual {p1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    :try_start_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-nez v1, :cond_4

    .line 173
    .line 174
    new-instance v0, Ljava/net/URL;

    .line 175
    .line 176
    new-instance v1, Ljava/net/URL;

    .line 177
    .line 178
    iget-object v2, p0, Lv7/d$d;->s:Lv7/m;

    .line 179
    .line 180
    invoke-virtual {v2}, Lv7/m;->t()Landroid/net/Uri;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-direct {v0, v1, p1}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 199
    .line 200
    .line 201
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 202
    goto :goto_1

    .line 203
    :catch_0
    move-exception p1

    .line 204
    move-object v2, p1

    .line 205
    goto :goto_3

    .line 206
    :cond_4
    :goto_1
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 207
    .line 208
    invoke-virtual {p1}, Lv7/m;->m()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    const-string v1, "HEAD"

    .line 213
    .line 214
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    if-eqz p1, :cond_5

    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_5
    const-string v1, "GET"

    .line 222
    .line 223
    :goto_2
    new-instance v4, Lv7/m;

    .line 224
    .line 225
    invoke-direct {v4, v0, v1}, Lv7/m;-><init>(Landroid/net/Uri;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 229
    .line 230
    iget-wide v0, p1, Lv7/m;->l:J

    .line 231
    .line 232
    iput-wide v0, v4, Lv7/m;->l:J

    .line 233
    .line 234
    iget v0, p1, Lv7/m;->k:I

    .line 235
    .line 236
    iput v0, v4, Lv7/m;->k:I

    .line 237
    .line 238
    iget-object v0, p1, Lv7/m;->j:Ljava/lang/String;

    .line 239
    .line 240
    iput-object v0, v4, Lv7/m;->j:Ljava/lang/String;

    .line 241
    .line 242
    iget-object v0, p1, Lv7/m;->h:Ljava/lang/String;

    .line 243
    .line 244
    iput-object v0, v4, Lv7/m;->h:Ljava/lang/String;

    .line 245
    .line 246
    iget p1, p1, Lv7/m;->i:I

    .line 247
    .line 248
    iput p1, v4, Lv7/m;->i:I

    .line 249
    .line 250
    invoke-static {v4}, Lv7/d;->j(Lv7/m;)V

    .line 251
    .line 252
    .line 253
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 254
    .line 255
    const-string v0, "User-Agent"

    .line 256
    .line 257
    invoke-static {p1, v4, v0}, Lv7/d;->k(Lv7/m;Lv7/m;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 261
    .line 262
    const-string v0, "Range"

    .line 263
    .line 264
    invoke-static {p1, v4, v0}, Lv7/d;->k(Lv7/m;Lv7/m;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 268
    .line 269
    const-string v0, "Redirecting"

    .line 270
    .line 271
    invoke-virtual {p1, v0}, Lv7/m;->z(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    const-string p1, "Redirected"

    .line 275
    .line 276
    invoke-virtual {v4, p1}, Lv7/m;->z(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object p1, p0, Lv7/d$d;->w:Lv7/d;

    .line 280
    .line 281
    iget-object p1, p1, Lv7/d;->e:Lr7/y;

    .line 282
    .line 283
    iget v5, p0, Lv7/d$d;->v:I

    .line 284
    .line 285
    iget-object v6, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 286
    .line 287
    iget-object v7, p0, Lv7/d$d;->t:Ly7/a;

    .line 288
    .line 289
    new-instance v0, Lv7/f;

    .line 290
    .line 291
    move-object v2, v0

    .line 292
    move-object v3, p0

    .line 293
    invoke-direct/range {v2 .. v7}, Lv7/f;-><init>(Lv7/d$d;Lv7/m;ILv7/d$l;Ly7/a;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1, v0}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 297
    .line 298
    .line 299
    new-instance p1, Ls7/d$a;

    .line 300
    .line 301
    invoke-direct {p1}, Ls7/d$a;-><init>()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, p1}, Lr7/J;->m(Ls7/d;)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :goto_3
    iget-object v0, p0, Lv7/d$d;->w:Lv7/d;

    .line 309
    .line 310
    iget-object v1, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 311
    .line 312
    iget-object v4, p0, Lv7/d$d;->s:Lv7/m;

    .line 313
    .line 314
    iget-object v5, p0, Lv7/d$d;->t:Ly7/a;

    .line 315
    .line 316
    move-object v3, p0

    .line 317
    invoke-static/range {v0 .. v5}, Lv7/d;->g(Lv7/d;Lv7/d$l;Ljava/lang/Exception;Lv7/o;Lv7/m;Ly7/a;)V

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :cond_6
    iget-object p1, p0, Lv7/d$d;->s:Lv7/m;

    .line 322
    .line 323
    new-instance v0, Ljava/lang/StringBuilder;

    .line 324
    .line 325
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 326
    .line 327
    .line 328
    const-string v1, "Final (post cache response) headers:\n"

    .line 329
    .line 330
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {p0}, Lv7/o;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-virtual {p1, v0}, Lv7/m;->A(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    iget-object v1, p0, Lv7/d$d;->w:Lv7/d;

    .line 348
    .line 349
    iget-object v2, p0, Lv7/d$d;->r:Lv7/d$l;

    .line 350
    .line 351
    iget-object v5, p0, Lv7/d$d;->s:Lv7/m;

    .line 352
    .line 353
    iget-object v6, p0, Lv7/d$d;->t:Ly7/a;

    .line 354
    .line 355
    const/4 v3, 0x0

    .line 356
    move-object v4, p0

    .line 357
    invoke-static/range {v1 .. v6}, Lv7/d;->g(Lv7/d;Lv7/d$l;Ljava/lang/Exception;Lv7/o;Lv7/m;Ly7/a;)V

    .line 358
    .line 359
    .line 360
    return-void
.end method

.method public x()Lr7/A;
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/d$d;->s:Lv7/m;

    .line 2
    .line 3
    const-string v1, "Detaching socket"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lv7/m;->v(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lv7/o;->socket()Lr7/A;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    invoke-interface {v0, v1}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lr7/I;->L(Ls7/a;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lr7/I;->m(Ls7/d;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lv7/o;->setSocket(Lr7/A;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method
