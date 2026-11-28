.class public final Lh1/B;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final synthetic a(JLjava/util/concurrent/TimeUnit;)Lh1/A$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<W:",
            "Landroidx/work/d;",
            ">(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lh1/A$a;"
        }
    .end annotation

    .line 1
    const-string v0, "repeatIntervalTimeUnit"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh1/A$a;

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    const-string v2, "W"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lzc/L;->y(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-class v1, Landroidx/work/d;

    .line 15
    .line 16
    invoke-direct {v0, v1, p0, p1, p2}, Lh1/A$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static final synthetic b(JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)Lh1/A$a;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<W:",
            "Landroidx/work/d;",
            ">(J",
            "Ljava/util/concurrent/TimeUnit;",
            "J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lh1/A$a;"
        }
    .end annotation

    .line 1
    const-string v0, "repeatIntervalTimeUnit"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "flexTimeIntervalUnit"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lh1/A$a;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const-string v2, "W"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lzc/L;->y(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-class v2, Landroidx/work/d;

    .line 20
    .line 21
    move-object v1, v0

    .line 22
    move-wide v3, p0

    .line 23
    move-object v5, p2

    .line 24
    move-wide v6, p3

    .line 25
    move-object v8, p5

    .line 26
    invoke-direct/range {v1 .. v8}, Lh1/A$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public static final synthetic c(Ljava/time/Duration;)Lh1/A$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<W:",
            "Landroidx/work/d;",
            ">(",
            "Ljava/time/Duration;",
            ")",
            "Lh1/A$a;"
        }
    .end annotation

    .annotation build Lf/X;
        value = 0x1a
    .end annotation

    .line 1
    const-string v0, "repeatInterval"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh1/A$a;

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    const-string v2, "W"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lzc/L;->y(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-class v1, Landroidx/work/d;

    .line 15
    .line 16
    invoke-direct {v0, v1, p0}, Lh1/A$a;-><init>(Ljava/lang/Class;Ljava/time/Duration;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static final synthetic d(Ljava/time/Duration;Ljava/time/Duration;)Lh1/A$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<W:",
            "Landroidx/work/d;",
            ">(",
            "Ljava/time/Duration;",
            "Ljava/time/Duration;",
            ")",
            "Lh1/A$a;"
        }
    .end annotation

    .annotation build Lf/X;
        value = 0x1a
    .end annotation

    .line 1
    const-string v0, "repeatInterval"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "flexTimeInterval"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lh1/A$a;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const-string v2, "W"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lzc/L;->y(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-class v1, Landroidx/work/d;

    .line 20
    .line 21
    invoke-direct {v0, v1, p0, p1}, Lh1/A$a;-><init>(Ljava/lang/Class;Ljava/time/Duration;Ljava/time/Duration;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
