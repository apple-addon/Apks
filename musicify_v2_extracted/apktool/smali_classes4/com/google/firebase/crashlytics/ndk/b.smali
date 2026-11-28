.class public final synthetic Lcom/google/firebase/crashlytics/ndk/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:LFg/b;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:J

.field public final synthetic d:Lyg/B;


# direct methods
.method public synthetic constructor <init>(LFg/b;Ljava/lang/String;JLyg/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/ndk/b;->a:LFg/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/firebase/crashlytics/ndk/b;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/google/firebase/crashlytics/ndk/b;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/google/firebase/crashlytics/ndk/b;->d:Lyg/B;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget-wide v0, p0, Lcom/google/firebase/crashlytics/ndk/b;->c:J

    .line 2
    .line 3
    iget-object v2, p0, Lcom/google/firebase/crashlytics/ndk/b;->d:Lyg/B;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/google/firebase/crashlytics/ndk/b;->a:LFg/b;

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v4, "FirebaseCrashlytics"

    .line 11
    .line 12
    const/4 v5, 0x3

    .line 13
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 14
    .line 15
    .line 16
    iget-object v3, v3, LFg/b;->a:LFg/a;

    .line 17
    .line 18
    iget-object v4, v3, LFg/a;->c:LBg/g;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/google/firebase/crashlytics/ndk/b;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v4, p0}, LBg/g;->b(Ljava/lang/String;)Ljava/io/File;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    :try_start_0
    invoke-virtual {v4}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget-object v5, v3, LFg/a;->b:LFg/c;

    .line 31
    .line 32
    iget-object v6, v3, LFg/a;->a:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v5, Lcom/google/firebase/crashlytics/ndk/JniNativeApi;

    .line 39
    .line 40
    invoke-virtual {v5, v6, v4}, Lcom/google/firebase/crashlytics/ndk/JniNativeApi;->b(Landroid/content/res/AssetManager;Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    invoke-virtual {v3, v0, v1, p0}, LFg/a;->d(JLjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, v2, Lyg/B;->a:Lyg/C;

    .line 50
    .line 51
    invoke-virtual {v3, p0, v0}, LFg/a;->e(Ljava/lang/String;Lyg/G$a;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, v2, Lyg/B;->b:Lyg/E;

    .line 55
    .line 56
    invoke-virtual {v3, p0, v0}, LFg/a;->h(Ljava/lang/String;Lyg/G$c;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v2, Lyg/B;->c:Lyg/D;

    .line 60
    .line 61
    invoke-virtual {v3, p0, v0}, LFg/a;->f(Ljava/lang/String;Lyg/G$b;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    :catch_0
    :cond_0
    return-void
.end method
