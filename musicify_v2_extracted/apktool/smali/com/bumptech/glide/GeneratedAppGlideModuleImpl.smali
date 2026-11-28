.class final Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;
.super Lcom/bumptech/glide/GeneratedAppGlideModule;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/glidecomponents/ImageGlideModule;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/GeneratedAppGlideModule;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/glidecomponents/ImageGlideModule;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/apple/android/music/glidecomponents/ImageGlideModule;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lcom/apple/android/music/glidecomponents/ImageGlideModule;

    .line 10
    .line 11
    const-string p0, "Glide"

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/h;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/bumptech/glide/integration/okhttp3/a;

    .line 2
    .line 3
    invoke-direct {v0}, LYc/c;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lcom/bumptech/glide/integration/okhttp3/a;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/h;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lcom/apple/android/music/glidecomponents/ImageGlideModule;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/glidecomponents/ImageGlideModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/h;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final b(Landroid/content/Context;Lcom/bumptech/glide/d;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lcom/apple/android/music/glidecomponents/ImageGlideModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/glidecomponents/ImageGlideModule;->b(Landroid/content/Context;Lcom/bumptech/glide/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lcom/apple/android/music/glidecomponents/ImageGlideModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final d()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()LXc/i$b;
    .locals 0

    .line 1
    new-instance p0, Lcom/bumptech/glide/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
