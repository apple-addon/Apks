.class public final LNa/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LNa/b$b;,
        LNa/b$h;,
        LNa/b$f;,
        LNa/b$c;,
        LNa/b$e;,
        LNa/b$d;,
        LNa/b$a;,
        LNa/b$g;
    }
.end annotation


# static fields
.field public static final a:Lja/J;
    .annotation build Lna/f;
    .end annotation
.end field

.field public static final b:Lja/J;
    .annotation build Lna/f;
    .end annotation
.end field

.field public static final c:Lja/J;
    .annotation build Lna/f;
    .end annotation
.end field

.field public static final d:Lja/J;
    .annotation build Lna/f;
    .end annotation
.end field

.field public static final e:Lja/J;
    .annotation build Lna/f;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LNa/b$h;

    .line 2
    .line 3
    invoke-direct {v0}, LNa/b$h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->J(Ljava/util/concurrent/Callable;)Lja/J;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LNa/b;->a:Lja/J;

    .line 11
    .line 12
    new-instance v0, LNa/b$b;

    .line 13
    .line 14
    invoke-direct {v0}, LNa/b$b;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LLa/a;->G(Ljava/util/concurrent/Callable;)Lja/J;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LNa/b;->b:Lja/J;

    .line 22
    .line 23
    new-instance v0, LNa/b$c;

    .line 24
    .line 25
    invoke-direct {v0}, LNa/b$c;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, LLa/a;->H(Ljava/util/concurrent/Callable;)Lja/J;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, LNa/b;->c:Lja/J;

    .line 33
    .line 34
    invoke-static {}, LEa/s;->k()LEa/s;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LNa/b;->d:Lja/J;

    .line 39
    .line 40
    new-instance v0, LNa/b$f;

    .line 41
    .line 42
    invoke-direct {v0}, LNa/b$f;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, LLa/a;->I(Ljava/util/concurrent/Callable;)Lja/J;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, LNa/b;->e:Lja/J;

    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    const-string v1, "No instances!"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public static a()Lja/J;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, LNa/b;->b:Lja/J;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->X(Lja/J;)Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static b(Ljava/util/concurrent/Executor;)Lja/J;
    .locals 1
    .param p0    # Ljava/util/concurrent/Executor;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    new-instance v0, LEa/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LEa/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c()Lja/J;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, LNa/b;->c:Lja/J;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->Z(Lja/J;)Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static d()Lja/J;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, LNa/b;->e:Lja/J;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->a0(Lja/J;)Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static e()V
    .locals 1

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/J;->h()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lja/J;->h()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lja/J;->h()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, LNa/b;->f()Lja/J;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lja/J;->h()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, LNa/b;->h()Lja/J;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lja/J;->h()V

    .line 34
    .line 35
    .line 36
    invoke-static {}, LEa/p;->b()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static f()Lja/J;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, LNa/b;->a:Lja/J;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->c0(Lja/J;)Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static g()V
    .locals 1

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/J;->i()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lja/J;->i()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lja/J;->i()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, LNa/b;->f()Lja/J;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lja/J;->i()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, LNa/b;->h()Lja/J;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lja/J;->i()V

    .line 34
    .line 35
    .line 36
    invoke-static {}, LEa/p;->c()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static h()Lja/J;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, LNa/b;->d:Lja/J;

    .line 2
    .line 3
    return-object v0
.end method
