.class public final LSb/q1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/q1$a;
    }
.end annotation


# direct methods
.method public static a(Landroidx/fragment/app/o;Ljava/lang/String;Ljava/lang/String;Loi/l;LI/A0;Loi/a;I)LSb/s1;
    .locals 8

    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    move-object v6, p2

    .line 7
    and-int/lit8 p2, p6, 0x8

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    new-instance p4, LRb/j;

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-direct {p4, p2}, LRb/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    and-int/lit8 p2, p6, 0x10

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    new-instance p5, LRb/k;

    .line 22
    .line 23
    const/4 p2, 0x3

    .line 24
    invoke-direct {p5, p2}, LRb/k;-><init>(I)V

    .line 25
    .line 26
    .line 27
    :cond_2
    new-instance v4, Lkotlin/jvm/internal/F;

    .line 28
    .line 29
    invoke-direct {v4}, Lkotlin/jvm/internal/F;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v3, Lkotlin/jvm/internal/F;

    .line 33
    .line 34
    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 38
    .line 39
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    new-instance v0, LSb/r1;

    .line 47
    .line 48
    move-object v1, p0

    .line 49
    move-object v5, p1

    .line 50
    move-object v7, p3

    .line 51
    invoke-direct/range {v0 .. v7}, LSb/r1;-><init>(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, LSb/s1;

    .line 58
    .line 59
    move-object v3, p5

    .line 60
    move-object v5, v4

    .line 61
    move-object v4, p4

    .line 62
    invoke-direct/range {v0 .. v5}, LSb/s1;-><init>(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;Loi/a;Loi/a;Lkotlin/jvm/internal/F;)V

    .line 63
    .line 64
    .line 65
    return-object v0
.end method

.method public static final b(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/o;",
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/net/Uri;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "requireContext(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "image_name"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :try_start_0
    invoke-virtual {p0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Ljava/io/File;

    .line 18
    .line 19
    invoke-direct {v3, v2, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/io/File;->createNewFile()Z

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, ".provider"

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {p0, v3, v0}, Landroidx/core/content/FileProvider;->d(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string v0, "getUriForFile(...)"

    .line 61
    .line 62
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-object p0, v1

    .line 67
    :goto_0
    if-eqz p0, :cond_1

    .line 68
    .line 69
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lh/c;

    .line 72
    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1, p0, v1}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method
