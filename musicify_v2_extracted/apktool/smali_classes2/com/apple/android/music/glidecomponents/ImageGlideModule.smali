.class public Lcom/apple/android/music/glidecomponents/ImageGlideModule;
.super LYc/a;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LYc/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/h;)V
    .locals 2

    .line 1
    new-instance p0, Ljk/y$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljk/y$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    const-wide/16 v0, 0xf

    .line 9
    .line 10
    invoke-virtual {p0, v0, v1, p1}, Ljk/y$a;->b(JLjava/util/concurrent/TimeUnit;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0, v1, p1}, Ljk/y$a;->a(JLjava/util/concurrent/TimeUnit;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, LI/k1;

    .line 17
    .line 18
    sget-object p2, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    const/16 v0, 0xf

    .line 21
    .line 22
    invoke-direct {p1, v0, p2}, LI/k1;-><init>(ILjava/util/concurrent/TimeUnit;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Ljk/y$a;->b:LI/k1;

    .line 26
    .line 27
    new-instance p1, Ljk/y;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, Lcom/bumptech/glide/integration/okhttp3/b$a;

    .line 33
    .line 34
    invoke-direct {p0, p1}, Lcom/bumptech/glide/integration/okhttp3/b$a;-><init>(Ljk/y;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3, p0}, Lcom/bumptech/glide/h;->j(Lcom/bumptech/glide/integration/okhttp3/b$a;)V

    .line 38
    .line 39
    .line 40
    new-instance p0, Lcom/apple/android/music/glidecomponents/a$a;

    .line 41
    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    const-class p1, LV8/d;

    .line 46
    .line 47
    const-class p2, Ljava/io/InputStream;

    .line 48
    .line 49
    invoke-virtual {p3, p1, p2, p0}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 50
    .line 51
    .line 52
    new-instance p0, Lcom/apple/android/music/glidecomponents/b$a;

    .line 53
    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    const-class p1, LV8/e;

    .line 58
    .line 59
    invoke-virtual {p3, p1, p2, p0}, Lcom/bumptech/glide/h;->c(Ljava/lang/Class;Ljava/lang/Class;LOc/s;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final b(Landroid/content/Context;Lcom/bumptech/glide/d;)V
    .locals 0

    .line 1
    invoke-static {}, LNc/a;->a()LNc/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iput-object p0, p2, Lcom/bumptech/glide/d;->g:LNc/a;

    .line 6
    .line 7
    return-void
.end method
