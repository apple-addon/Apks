.class public LZ/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ/i$c;,
        LZ/i$b;,
        LZ/i$d;,
        LZ/i$a;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "font_results"
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final b:I = -0x1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:I = -0x2
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Landroid/content/Context;Landroid/os/CancellationSignal;[LZ/i$c;)Landroid/graphics/Typeface;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/os/CancellationSignal;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p2    # [LZ/i$c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, LO/V;->d(Landroid/content/Context;Landroid/os/CancellationSignal;[LZ/i$c;I)Landroid/graphics/Typeface;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(Landroid/content/Context;Landroid/os/CancellationSignal;LZ/g;)LZ/i$b;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/os/CancellationSignal;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p2    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-static {p0, p2, p1}, LZ/f;->e(Landroid/content/Context;LZ/g;Landroid/os/CancellationSignal;)LZ/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroid/content/Context;LZ/g;LL/i$f;Landroid/os/Handler;ZII)Landroid/graphics/Typeface;
    .locals 7
    .param p2    # LL/i$f;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Handler;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v6, LO/V$a;

    .line 2
    .line 3
    invoke-direct {v6, p2}, LO/V$a;-><init>(LL/i$f;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, LL/i$f;->getHandler(Landroid/os/Handler;)Landroid/os/Handler;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move v2, p6

    .line 13
    move v3, p4

    .line 14
    move v4, p5

    .line 15
    invoke-static/range {v0 .. v6}, LZ/i;->f(Landroid/content/Context;LZ/g;IZILandroid/os/Handler;LZ/i$d;)Landroid/graphics/Typeface;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static d(Landroid/content/pm/PackageManager;LZ/g;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo;
    .locals 0
    .param p0    # Landroid/content/pm/PackageManager;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Resources;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation build Lf/m0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, LZ/f;->f(Landroid/content/pm/PackageManager;LZ/g;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Landroid/content/Context;[LZ/i$c;Landroid/os/CancellationSignal;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "[",
            "LZ/i$c;",
            "Landroid/os/CancellationSignal;",
            ")",
            "Ljava/util/Map<",
            "Landroid/net/Uri;",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, LO/c0;->h(Landroid/content/Context;[LZ/i$c;Landroid/os/CancellationSignal;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Landroid/content/Context;LZ/g;IZILandroid/os/Handler;LZ/i$d;)Landroid/graphics/Typeface;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lf/G;
            from = 0x0L
        .end annotation
    .end param
    .param p5    # Landroid/os/Handler;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p6    # LZ/i$d;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->a:Lf/c0$a;
        }
    .end annotation

    .line 1
    new-instance v0, LZ/a;

    .line 2
    .line 3
    invoke-direct {v0, p6, p5}, LZ/a;-><init>(LZ/i$d;Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1, v0, p2, p4}, LZ/h;->e(Landroid/content/Context;LZ/g;LZ/a;II)Landroid/graphics/Typeface;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 p3, 0x0

    .line 14
    invoke-static {p0, p1, p2, p3, v0}, LZ/h;->d(Landroid/content/Context;LZ/g;ILjava/util/concurrent/Executor;LZ/a;)Landroid/graphics/Typeface;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static g(Landroid/content/Context;LZ/g;LZ/i$d;Landroid/os/Handler;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # LZ/i$d;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroid/os/Handler;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, LZ/a;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LZ/a;-><init>(LZ/i$d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, LZ/j;->b(Landroid/os/Handler;)Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/4 p3, 0x0

    .line 15
    invoke-static {p0, p1, p3, p2, v0}, LZ/h;->d(Landroid/content/Context;LZ/g;ILjava/util/concurrent/Executor;LZ/a;)Landroid/graphics/Typeface;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static h()V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {}, LZ/h;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static i()V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->a:Lf/c0$a;
        }
    .end annotation

    .annotation build Lf/m0;
    .end annotation

    .line 1
    invoke-static {}, LZ/h;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
