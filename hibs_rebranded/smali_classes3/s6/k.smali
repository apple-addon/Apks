.class public Ls6/k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls6/k$d;,
        Ls6/k$b;,
        Ls6/k$c;,
        Ls6/k$e;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "sub_intent_key"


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

.method public static a(Landroid/content/Intent;Landroid/content/Intent;)Landroid/content/Intent;
    .locals 2
    .param p0    # Landroid/content/Intent;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p1    # Landroid/content/Intent;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_1
    invoke-static {p0}, Ls6/k;->b(Landroid/content/Intent;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "sub_intent_key"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public static b(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 1
    .param p0    # Landroid/content/Intent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, Ls6/k;->c(Landroid/content/Intent;)Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Ls6/k;->b(Landroid/content/Intent;)Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    return-object p0
.end method

.method public static c(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 2
    .param p0    # Landroid/content/Intent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-static {}, Ls6/a;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "sub_intent_key"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-class v0, Landroid/content/Intent;

    .line 10
    .line 11
    invoke-static {p0, v1, v0}, Ls6/j;->a(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroid/content/Intent;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroid/content/Intent;

    .line 23
    .line 24
    :goto_0
    return-object p0
.end method

.method public static d(Landroid/app/Activity;Landroid/content/Intent;)Z
    .locals 2
    .param p0    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ls6/k$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls6/k$c;-><init>(Landroid/app/Activity;Ls6/k$a;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Ls6/k;->g(Ls6/k$b;Landroid/content/Intent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static e(Landroid/app/Fragment;Landroid/content/Intent;)Z
    .locals 2
    .param p0    # Landroid/app/Fragment;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ls6/k$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls6/k$e;-><init>(Landroid/app/Fragment;Ls6/k$a;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Ls6/k;->g(Ls6/k$b;Landroid/content/Intent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static f(Landroid/content/Context;Landroid/content/Intent;)Z
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ls6/k$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls6/k$d;-><init>(Landroid/content/Context;Ls6/k$a;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Ls6/k;->g(Ls6/k$b;Landroid/content/Intent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static g(Ls6/k$b;Landroid/content/Intent;)Z
    .locals 1
    .param p0    # Ls6/k$b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/content/Intent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    :try_start_0
    invoke-interface {p0, p1}, Ls6/k$b;->a(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ls6/k;->c(Landroid/content/Intent;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-static {p0, p1}, Ls6/k;->g(Ls6/k$b;Landroid/content/Intent;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static h(Landroid/app/Activity;Landroid/content/Intent;I)Z
    .locals 2
    .param p0    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/content/Intent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ls6/k$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls6/k$c;-><init>(Landroid/app/Activity;Ls6/k$a;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1, p2}, Ls6/k;->j(Ls6/k$b;Landroid/content/Intent;I)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static i(Landroid/app/Fragment;Landroid/content/Intent;I)Z
    .locals 2
    .param p0    # Landroid/app/Fragment;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/content/Intent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ls6/k$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls6/k$e;-><init>(Landroid/app/Fragment;Ls6/k$a;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1, p2}, Ls6/k;->j(Ls6/k$b;Landroid/content/Intent;I)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static j(Ls6/k$b;Landroid/content/Intent;I)Z
    .locals 1
    .param p0    # Ls6/k$b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/content/Intent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    :try_start_0
    invoke-interface {p0, p1, p2}, Ls6/k$b;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ls6/k;->c(Landroid/content/Intent;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-static {p0, p1, p2}, Ls6/k;->j(Ls6/k$b;Landroid/content/Intent;I)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method
