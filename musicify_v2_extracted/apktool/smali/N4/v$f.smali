.class public final LN4/v$f;
.super LN4/i$e;
.source "MusicApp"

# interfaces
.implements LN4/v$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "f"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:LN4/i$f;

.field public d:Z

.field public e:I

.field public f:I

.field public g:LN4/v$a;

.field public h:I

.field public final synthetic i:LN4/v;


# direct methods
.method public constructor <init>(LN4/v;Ljava/lang/String;Ljava/lang/String;LN4/i$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/v$f;->i:LN4/v;

    .line 2
    .line 3
    invoke-direct {p0}, LN4/i$e;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, LN4/v$f;->e:I

    .line 8
    .line 9
    iput-object p2, p0, LN4/v$f;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, LN4/v$f;->b:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p4, p0, LN4/v$f;->c:LN4/i$f;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LN4/v$a;)V
    .locals 6

    .line 1
    iput-object p1, p0, LN4/v$f;->g:LN4/v$a;

    .line 2
    .line 3
    iget v3, p1, LN4/v$a;->e:I

    .line 4
    .line 5
    add-int/lit8 v0, v3, 0x1

    .line 6
    .line 7
    iput v0, p1, LN4/v$a;->e:I

    .line 8
    .line 9
    new-instance v5, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "routeId"

    .line 15
    .line 16
    iget-object v1, p0, LN4/v$f;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "routeGroupId"

    .line 22
    .line 23
    iget-object v1, p0, LN4/v$f;->b:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, LN4/v$f;->c:LN4/i$f;

    .line 29
    .line 30
    iget-object v0, v0, LN4/i$f;->a:Landroid/os/Bundle;

    .line 31
    .line 32
    const-string v1, "routeControllerOptions"

    .line 33
    .line 34
    invoke-virtual {v5, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 35
    .line 36
    .line 37
    iget v2, p1, LN4/v$a;->d:I

    .line 38
    .line 39
    add-int/lit8 v0, v2, 0x1

    .line 40
    .line 41
    iput v0, p1, LN4/v$a;->d:I

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v1, 0x3

    .line 45
    move-object v0, p1

    .line 46
    invoke-virtual/range {v0 .. v5}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 47
    .line 48
    .line 49
    iput v3, p0, LN4/v$f;->h:I

    .line 50
    .line 51
    iget-boolean p1, p0, LN4/v$f;->d:Z

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0, v3}, LN4/v$a;->a(I)V

    .line 56
    .line 57
    .line 58
    iget p1, p0, LN4/v$f;->e:I

    .line 59
    .line 60
    if-ltz p1, :cond_0

    .line 61
    .line 62
    iget v1, p0, LN4/v$f;->h:I

    .line 63
    .line 64
    invoke-virtual {v0, v1, p1}, LN4/v$a;->c(II)V

    .line 65
    .line 66
    .line 67
    const/4 p1, -0x1

    .line 68
    iput p1, p0, LN4/v$f;->e:I

    .line 69
    .line 70
    :cond_0
    iget p1, p0, LN4/v$f;->f:I

    .line 71
    .line 72
    if-eqz p1, :cond_1

    .line 73
    .line 74
    iget v1, p0, LN4/v$f;->h:I

    .line 75
    .line 76
    invoke-virtual {v0, v1, p1}, LN4/v$a;->d(II)V

    .line 77
    .line 78
    .line 79
    const/4 p1, 0x0

    .line 80
    iput p1, p0, LN4/v$f;->f:I

    .line 81
    .line 82
    :cond_1
    return-void
.end method

.method public final b()I
    .locals 0

    .line 1
    iget p0, p0, LN4/v$f;->h:I

    .line 2
    .line 3
    return p0
.end method

.method public final c()V
    .locals 6

    .line 1
    iget-object v0, p0, LN4/v$f;->g:LN4/v$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v3, p0, LN4/v$f;->h:I

    .line 6
    .line 7
    iget v2, v0, LN4/v$a;->d:I

    .line 8
    .line 9
    add-int/lit8 v1, v2, 0x1

    .line 10
    .line 11
    iput v1, v0, LN4/v$a;->d:I

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-virtual/range {v0 .. v5}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, LN4/v$f;->g:LN4/v$a;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, LN4/v$f;->h:I

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, LN4/v$f;->i:LN4/v;

    .line 2
    .line 3
    iget-object v1, v0, LN4/v;->l:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LN4/v$f;->c()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LN4/v;->l()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LN4/v$f;->d:Z

    .line 3
    .line 4
    iget-object v0, p0, LN4/v$f;->g:LN4/v$a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget p0, p0, LN4/v$f;->h:I

    .line 9
    .line 10
    invoke-virtual {v0, p0}, LN4/v$a;->a(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final f(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LN4/v$f;->g:LN4/v$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, LN4/v$f;->h:I

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1}, LN4/v$a;->c(II)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput p1, p0, LN4/v$f;->e:I

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, LN4/v$f;->f:I

    .line 15
    .line 16
    return-void
.end method

.method public final g()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LN4/v$f;->h(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final h(I)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LN4/v$f;->d:Z

    .line 3
    .line 4
    iget-object v1, p0, LN4/v$f;->g:LN4/v$a;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget v4, p0, LN4/v$f;->h:I

    .line 9
    .line 10
    const-string p0, "unselectReason"

    .line 11
    .line 12
    invoke-static {p1, p0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    iget v3, v1, LN4/v$a;->d:I

    .line 17
    .line 18
    add-int/lit8 p0, v3, 0x1

    .line 19
    .line 20
    iput p0, v1, LN4/v$a;->d:I

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v2, 0x6

    .line 24
    invoke-virtual/range {v1 .. v6}, LN4/v$a;->b(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LN4/v$f;->g:LN4/v$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, LN4/v$f;->h:I

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1}, LN4/v$a;->d(II)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget v0, p0, LN4/v$f;->f:I

    .line 12
    .line 13
    add-int/2addr v0, p1

    .line 14
    iput v0, p0, LN4/v$f;->f:I

    .line 15
    .line 16
    return-void
.end method
