.class public final Lh1/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Z

.field public b:Z

.field public c:Lh1/t;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public d:Z

.field public e:Z

.field public f:J

.field public g:J

.field public h:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lh1/d$c;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    sget-object v0, Lh1/t;->a:Lh1/t;

    iput-object v0, p0, Lh1/d$a;->c:Lh1/t;

    const-wide/16 v0, -0x1

    .line 17
    iput-wide v0, p0, Lh1/d$a;->f:J

    .line 18
    iput-wide v0, p0, Lh1/d$a;->g:J

    .line 19
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lh1/d$a;->h:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Lh1/d;)V
    .locals 2
    .param p1    # Lh1/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    const-string v0, "constraints"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, Lh1/t;->a:Lh1/t;

    iput-object v0, p0, Lh1/d$a;->c:Lh1/t;

    const-wide/16 v0, -0x1

    .line 4
    iput-wide v0, p0, Lh1/d$a;->f:J

    .line 5
    iput-wide v0, p0, Lh1/d$a;->g:J

    .line 6
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lh1/d$a;->h:Ljava/util/Set;

    .line 7
    invoke-virtual {p1}, Lh1/d;->g()Z

    move-result v0

    iput-boolean v0, p0, Lh1/d$a;->a:Z

    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    invoke-virtual {p1}, Lh1/d;->h()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-boolean v1, p0, Lh1/d$a;->b:Z

    .line 9
    invoke-virtual {p1}, Lh1/d;->d()Lh1/t;

    move-result-object v1

    iput-object v1, p0, Lh1/d$a;->c:Lh1/t;

    .line 10
    invoke-virtual {p1}, Lh1/d;->f()Z

    move-result v1

    iput-boolean v1, p0, Lh1/d$a;->d:Z

    .line 11
    invoke-virtual {p1}, Lh1/d;->i()Z

    move-result v1

    iput-boolean v1, p0, Lh1/d$a;->e:Z

    const/16 v1, 0x18

    if-lt v0, v1, :cond_1

    .line 12
    invoke-virtual {p1}, Lh1/d;->b()J

    move-result-wide v0

    iput-wide v0, p0, Lh1/d$a;->f:J

    .line 13
    invoke-virtual {p1}, Lh1/d;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lh1/d$a;->g:J

    .line 14
    invoke-virtual {p1}, Lh1/d;->c()Ljava/util/Set;

    move-result-object p1

    invoke-static {p1}, Lcc/u;->U5(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lh1/d$a;->h:Ljava/util/Set;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Landroid/net/Uri;Z)Lh1/d$a;
    .locals 2
    .param p1    # Landroid/net/Uri;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/X;
        value = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh1/d$a;->h:Ljava/util/Set;

    .line 7
    .line 8
    new-instance v1, Lh1/d$c;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, Lh1/d$c;-><init>(Landroid/net/Uri;Z)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final b()Lh1/d;
    .locals 15
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lh1/d$a;->h:Ljava/util/Set;

    .line 8
    .line 9
    invoke-static {v1}, Lcc/u;->V5(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-wide v2, p0, Lh1/d$a;->f:J

    .line 14
    .line 15
    iget-wide v4, p0, Lh1/d$a;->g:J

    .line 16
    .line 17
    move-object v14, v1

    .line 18
    move-wide v10, v2

    .line 19
    move-wide v12, v4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, Lcc/k0;->k()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-wide/16 v2, -0x1

    .line 26
    .line 27
    move-object v14, v1

    .line 28
    move-wide v10, v2

    .line 29
    move-wide v12, v10

    .line 30
    :goto_0
    iget-boolean v6, p0, Lh1/d$a;->a:Z

    .line 31
    .line 32
    const/16 v1, 0x17

    .line 33
    .line 34
    if-lt v0, v1, :cond_1

    .line 35
    .line 36
    iget-boolean v0, p0, Lh1/d$a;->b:Z

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    const/4 v7, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    :goto_1
    iget-object v5, p0, Lh1/d$a;->c:Lh1/t;

    .line 46
    .line 47
    iget-boolean v8, p0, Lh1/d$a;->d:Z

    .line 48
    .line 49
    iget-boolean v9, p0, Lh1/d$a;->e:Z

    .line 50
    .line 51
    new-instance v0, Lh1/d;

    .line 52
    .line 53
    move-object v4, v0

    .line 54
    invoke-direct/range {v4 .. v14}, Lh1/d;-><init>(Lh1/t;ZZZZJJLjava/util/Set;)V

    .line 55
    .line 56
    .line 57
    return-object v0
.end method

.method public final c(Lh1/t;)Lh1/d$a;
    .locals 1
    .param p1    # Lh1/t;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "networkType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lh1/d$a;->c:Lh1/t;

    .line 7
    .line 8
    return-object p0
.end method

.method public final d(Z)Lh1/d$a;
    .locals 0
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lh1/d$a;->d:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final e(Z)Lh1/d$a;
    .locals 0
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lh1/d$a;->a:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(Z)Lh1/d$a;
    .locals 0
    .annotation build Lf/X;
        value = 0x17
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lh1/d$a;->b:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final g(Z)Lh1/d$a;
    .locals 0
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lh1/d$a;->e:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(JLjava/util/concurrent/TimeUnit;)Lh1/d$a;
    .locals 1
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/X;
        value = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "timeUnit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iput-wide p1, p0, Lh1/d$a;->g:J

    .line 11
    .line 12
    return-object p0
.end method

.method public final i(Ljava/time/Duration;)Lh1/d$a;
    .locals 2
    .param p1    # Ljava/time/Duration;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/X;
        value = 0x1a
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "duration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ls1/c;->a(Ljava/time/Duration;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lh1/d$a;->g:J

    .line 11
    .line 12
    return-object p0
.end method

.method public final j(JLjava/util/concurrent/TimeUnit;)Lh1/d$a;
    .locals 1
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/X;
        value = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "timeUnit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iput-wide p1, p0, Lh1/d$a;->f:J

    .line 11
    .line 12
    return-object p0
.end method

.method public final k(Ljava/time/Duration;)Lh1/d$a;
    .locals 2
    .param p1    # Ljava/time/Duration;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lf/X;
        value = 0x1a
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "duration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ls1/c;->a(Ljava/time/Duration;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lh1/d$a;->f:J

    .line 11
    .line 12
    return-object p0
.end method
