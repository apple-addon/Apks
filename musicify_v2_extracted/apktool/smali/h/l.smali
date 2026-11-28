.class public final Lh/l;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a()Lh/k;
    .locals 7

    .line 1
    sget-object v0, Li/c$d;->a:Li/c$d;

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x1e

    .line 6
    .line 7
    const/16 v3, 0x21

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    if-lt v1, v3, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {v2}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-lt v5, v4, :cond_1

    .line 18
    .line 19
    :goto_0
    invoke-static {}, Li/b;->a()I

    .line 20
    .line 21
    .line 22
    :cond_1
    sget-object v5, Li/c$b$a;->a:Li/c$b$a;

    .line 23
    .line 24
    const-string v6, "defaultTab"

    .line 25
    .line 26
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    if-lt v1, v3, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    invoke-static {v2}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-lt v1, v4, :cond_3

    .line 37
    .line 38
    :goto_1
    invoke-static {}, Li/b;->a()I

    .line 39
    .line 40
    .line 41
    :cond_3
    new-instance v1, Lh/k;

    .line 42
    .line 43
    invoke-direct {v1}, Lh/k;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v0, v1, Lh/k;->a:Li/c$f;

    .line 47
    .line 48
    iput-object v5, v1, Lh/k;->b:Li/c$b;

    .line 49
    .line 50
    return-object v1
.end method
