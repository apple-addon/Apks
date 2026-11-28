.class public Lw2/b;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static a(Ls2/a;Landroid/content/Context;)Landroid/net/NetworkInfo;
    .locals 12

    .line 1
    invoke-static {p1}, Lw2/a;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    new-instance v4, Lw2/b$c;

    .line 8
    .line 9
    invoke-direct {v4}, Lw2/b$c;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v5, Lw2/b$d;

    .line 13
    .line 14
    invoke-direct {v5, p1}, Lw2/b$d;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v7, 0xa

    .line 18
    .line 19
    const/4 v11, 0x0

    .line 20
    const/4 v0, 0x2

    .line 21
    const-wide/16 v1, 0xa

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    move-object v3, v9

    .line 25
    move-object v10, p0

    .line 26
    invoke-static/range {v0 .. v11}, Lw2/a;->c(IJLjava/util/concurrent/TimeUnit;Lw2/a$a;Ljava/util/concurrent/Callable;ZJLjava/util/concurrent/TimeUnit;Ls2/a;Z)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Landroid/net/NetworkInfo;

    .line 31
    .line 32
    return-object p0
.end method

.method public static b(Ls2/a;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 12

    .line 1
    invoke-static {p1}, Lw2/a;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    new-instance v4, Lw2/b$g;

    .line 8
    .line 9
    invoke-direct {v4}, Lw2/b$g;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v5, Lw2/b$h;

    .line 13
    .line 14
    invoke-direct {v5, p2, p3, p1, p0}, Lw2/b$h;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ls2/a;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v7, 0x3

    .line 18
    .line 19
    const/4 v11, 0x1

    .line 20
    const/4 v0, 0x4

    .line 21
    const-wide/16 v1, 0xa

    .line 22
    .line 23
    const/4 v6, 0x1

    .line 24
    move-object v3, v9

    .line 25
    move-object v10, p0

    .line 26
    invoke-static/range {v0 .. v11}, Lw2/a;->c(IJLjava/util/concurrent/TimeUnit;Lw2/a$a;Ljava/util/concurrent/Callable;ZJLjava/util/concurrent/TimeUnit;Ls2/a;Z)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Ljava/lang/String;

    .line 31
    .line 32
    return-object p0
.end method

.method public static c(Ls2/a;Landroid/content/Context;)Ljava/lang/String;
    .locals 12

    .line 1
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lg2/a;->E()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string p0, ""

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {p1}, Lw2/a;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v3, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    new-instance v4, Lw2/b$a;

    .line 21
    .line 22
    invoke-direct {v4}, Lw2/b$a;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v5, Lw2/b$b;

    .line 26
    .line 27
    invoke-direct {v5, p1}, Lw2/b$b;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    .line 32
    const-wide/16 v7, 0xc8

    .line 33
    .line 34
    const/4 v11, 0x1

    .line 35
    const/4 v0, 0x1

    .line 36
    const-wide/16 v1, 0x1

    .line 37
    .line 38
    const/4 v6, 0x1

    .line 39
    move-object v10, p0

    .line 40
    invoke-static/range {v0 .. v11}, Lw2/a;->c(IJLjava/util/concurrent/TimeUnit;Lw2/a$a;Ljava/util/concurrent/Callable;ZJLjava/util/concurrent/TimeUnit;Ls2/a;Z)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Ljava/lang/String;

    .line 45
    .line 46
    return-object p0
.end method

.method public static d(Ls2/a;Landroid/content/Context;)Ljava/lang/String;
    .locals 12

    .line 1
    invoke-static {p1}, Lw2/a;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v3, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    new-instance v4, Lw2/b$e;

    .line 8
    .line 9
    invoke-direct {v4}, Lw2/b$e;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v5, Lw2/b$f;

    .line 13
    .line 14
    invoke-direct {v5, p1, p0}, Lw2/b$f;-><init>(Landroid/content/Context;Ls2/a;)V

    .line 15
    .line 16
    .line 17
    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    const-wide/16 v7, 0x3

    .line 20
    .line 21
    const/4 v11, 0x0

    .line 22
    const/4 v0, 0x3

    .line 23
    const-wide/16 v1, 0x1

    .line 24
    .line 25
    const/4 v6, 0x1

    .line 26
    move-object v10, p0

    .line 27
    invoke-static/range {v0 .. v11}, Lw2/a;->c(IJLjava/util/concurrent/TimeUnit;Lw2/a$a;Ljava/util/concurrent/Callable;ZJLjava/util/concurrent/TimeUnit;Ls2/a;Z)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/lang/String;

    .line 32
    .line 33
    return-object p0
.end method
