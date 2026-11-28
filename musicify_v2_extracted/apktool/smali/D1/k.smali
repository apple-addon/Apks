.class public final LD1/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/content/Context;)LD1/i;
    .locals 4

    .line 1
    new-instance v0, LD1/i;

    .line 2
    .line 3
    new-instance v1, LBi/e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LBi/e;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v3, 0x1f

    .line 11
    .line 12
    if-lt v2, v3, :cond_0

    .line 13
    .line 14
    sget-object v2, LD1/q;->a:LD1/q;

    .line 15
    .line 16
    invoke-virtual {v2, p0}, LD1/q;->a(Landroid/content/Context;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    new-instance v2, LD1/a;

    .line 23
    .line 24
    invoke-direct {v2, p0}, LD1/a;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v0, v1, v2}, LD1/i;-><init>(LBi/e;LD1/a;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method
