.class public final LW/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/w0;
.implements Lm1/w0$a;
.implements LW/e0$a;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LW/e0;

.field public c:I

.field public d:I

.field public e:Lm1/w0$a;

.field public f:Z

.field public final g:Lz0/C0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LW/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/b0;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LW/b0;->b:LW/e0;

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, LW/b0;->c:I

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LW/b0;->g:Lz0/C0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()LW/b0;
    .locals 1

    .line 1
    iget-boolean v0, p0, LW/b0;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Pin should not be called on an already disposed item "

    .line 6
    .line 7
    invoke-static {v0}, LR/d;->c(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget v0, p0, LW/b0;->d:I

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, LW/b0;->b:LW/e0;

    .line 15
    .line 16
    iget-object v0, v0, LW/e0;->a:LM0/q;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LW/b0;->g:Lz0/C0;

    .line 22
    .line 23
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lm1/w0;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Lm1/w0;->a()LW/b0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    :goto_0
    iput-object v0, p0, LW/b0;->e:Lm1/w0$a;

    .line 38
    .line 39
    :cond_2
    iget v0, p0, LW/b0;->d:I

    .line 40
    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    iput v0, p0, LW/b0;->d:I

    .line 44
    .line 45
    return-object p0
.end method

.method public final getIndex()I
    .locals 0

    .line 1
    iget p0, p0, LW/b0;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LW/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final release()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LW/b0;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget v0, p0, LW/b0;->d:I

    .line 7
    .line 8
    if-lez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    const-string v0, "Release should only be called once"

    .line 12
    .line 13
    invoke-static {v0}, LR/d;->c(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget v0, p0, LW/b0;->d:I

    .line 17
    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    iput v0, p0, LW/b0;->d:I

    .line 21
    .line 22
    if-nez v0, :cond_3

    .line 23
    .line 24
    iget-object v0, p0, LW/b0;->b:LW/e0;

    .line 25
    .line 26
    iget-object v0, v0, LW/e0;->a:LM0/q;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LW/b0;->e:Lm1/w0$a;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Lm1/w0$a;->release()V

    .line 36
    .line 37
    .line 38
    :cond_2
    const/4 v0, 0x0

    .line 39
    iput-object v0, p0, LW/b0;->e:Lm1/w0$a;

    .line 40
    .line 41
    :cond_3
    :goto_1
    return-void
.end method
