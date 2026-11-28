.class public Lcom/auraudio/music/Activity/UserArguementActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "SourceFile"


# static fields
.field public static n:I = 0x5

.field public static o:I = 0x6

.field public static final p:Ljava/lang/String; = "UserArguementActivity"


# instance fields
.field public a:Landroid/widget/FrameLayout;

.field public b:Landroid/webkit/WebView;

.field public c:Landroid/webkit/WebViewClient;

.field public d:Landroid/widget/TextView;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "http://track.auraudio.com/Manual/Find?l=%s&p=HiByMusic%s"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->f:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "http://weibo.com/u/6190468063"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->g:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "https://tieba.baidu.com/f?kw=%E6%B5%B7%E8%B4%9D%E9%9F%B3%E4%B9%90%E5%AE%98%E6%96%B9&fr=wwwt&qq-pf-to=pcqq.c2c"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->h:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->i:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->j:I

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    iput v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->k:I

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    iput v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->l:I

    .line 27
    .line 28
    return-void
.end method

.method public static J2(Landroid/app/Activity;ZZ)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, v0}, Landroid/view/Window;->requestFeature(I)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v2, 0x17

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/high16 v4, 0x4000000

    .line 21
    .line 22
    if-lt v1, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p2, v4}, Landroid/view/Window;->clearFlags(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/16 v2, 0x500

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 34
    .line 35
    .line 36
    const/high16 v1, -0x80000000

    .line 37
    .line 38
    invoke-virtual {p2, v1}, Landroid/view/Window;->addFlags(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0, v3, v3}, Lcom/auraudio/music/tools/SystemBarCompat;->setStatusBarColorCompat(Landroid/app/Activity;IZ)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/StatusBarUtil;->setStatusTextColor(ZLandroid/app/Activity;)V

    .line 45
    .line 46
    .line 47
    return v0

    .line 48
    :cond_1
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p2, v4}, Landroid/view/Window;->addFlags(I)V

    .line 51
    .line 52
    .line 53
    return v0

    .line 54
    :cond_2
    invoke-virtual {p2, v4}, Landroid/view/Window;->clearFlags(I)V

    .line 55
    .line 56
    .line 57
    return v3
.end method

.method public static K2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "IO\u5f02\u5e38"

    .line 2
    .line 3
    const-string v1, "UserArguementActivity"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    new-instance v3, Ljava/io/FileOutputStream;

    .line 7
    .line 8
    invoke-direct {v3, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    :try_start_1
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v3}, Ljava/io/OutputStream;->flush()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, p0}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;)I
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    :try_start_2
    invoke-virtual {v2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p0

    .line 34
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    :goto_0
    :try_start_3
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 38
    .line 39
    .line 40
    goto :goto_5

    .line 41
    :catch_1
    move-exception p0

    .line 42
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 43
    .line 44
    .line 45
    goto :goto_5

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    goto :goto_6

    .line 48
    :catch_2
    move-exception p0

    .line 49
    goto :goto_1

    .line 50
    :catch_3
    move-exception p0

    .line 51
    goto :goto_3

    .line 52
    :catchall_1
    move-exception p0

    .line 53
    move-object v3, v2

    .line 54
    goto :goto_6

    .line 55
    :catch_4
    move-exception p0

    .line 56
    move-object v3, v2

    .line 57
    goto :goto_1

    .line 58
    :catch_5
    move-exception p0

    .line 59
    move-object v3, v2

    .line 60
    goto :goto_3

    .line 61
    :goto_1
    :try_start_4
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 62
    .line 63
    .line 64
    if-eqz v2, :cond_0

    .line 65
    .line 66
    :try_start_5
    invoke-virtual {v2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_6

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catch_6
    move-exception p0

    .line 71
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 72
    .line 73
    .line 74
    :cond_0
    :goto_2
    if-eqz v3, :cond_2

    .line 75
    .line 76
    :try_start_6
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    .line 77
    .line 78
    .line 79
    goto :goto_5

    .line 80
    :goto_3
    :try_start_7
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 81
    .line 82
    .line 83
    if-eqz v2, :cond_1

    .line 84
    .line 85
    :try_start_8
    invoke-virtual {v2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_7

    .line 86
    .line 87
    .line 88
    goto :goto_4

    .line 89
    :catch_7
    move-exception p0

    .line 90
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 91
    .line 92
    .line 93
    :cond_1
    :goto_4
    if-eqz v3, :cond_2

    .line 94
    .line 95
    :try_start_9
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_1

    .line 96
    .line 97
    .line 98
    :cond_2
    :goto_5
    return-void

    .line 99
    :goto_6
    if-eqz v2, :cond_3

    .line 100
    .line 101
    :try_start_a
    invoke-virtual {v2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_8

    .line 102
    .line 103
    .line 104
    goto :goto_7

    .line 105
    :catch_8
    move-exception p1

    .line 106
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 107
    .line 108
    .line 109
    :cond_3
    :goto_7
    if-eqz v3, :cond_4

    .line 110
    .line 111
    :try_start_b
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_9

    .line 112
    .line 113
    .line 114
    goto :goto_8

    .line 115
    :catch_9
    move-exception p1

    .line 116
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 117
    .line 118
    .line 119
    :cond_4
    :goto_8
    throw p0
.end method

.method private initUI()V
    .locals 2

    .line 1
    const v0, 0x7f0a06e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/FrameLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->a:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    new-instance v0, Landroid/webkit/WebView;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->a:Landroid/widget/FrameLayout;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a03e9

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/auraudio/music/Activity/UserArguementActivity$a;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/UserArguementActivity$a;-><init>(Lcom/auraudio/music/Activity/UserArguementActivity;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->c:Landroid/webkit/WebViewClient;

    .line 44
    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/Activity/UserArguementActivity$b;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UserArguementActivity$b;-><init>(Lcom/auraudio/music/Activity/UserArguementActivity;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->c:Landroid/webkit/WebViewClient;

    .line 53
    .line 54
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->c:Landroid/webkit/WebViewClient;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 59
    .line 60
    .line 61
    const v0, 0x7f0a094a

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Landroid/widget/TextView;

    .line 69
    .line 70
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->d:Landroid/widget/TextView;

    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final E2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/OkHttpClient;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lokhttp3/Request$Builder;

    .line 7
    .line 8
    invoke-direct {v1}, Lokhttp3/Request$Builder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :try_start_0
    invoke-virtual {v0, p1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "user"

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/UserArguementActivity;->K2(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception p1

    .line 65
    new-instance p2, Ljava/lang/RuntimeException;

    .line 66
    .line 67
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    throw p2
.end method

.method public final F2(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/res/Resources;Landroid/content/Context;)Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->i:I

    .line 14
    .line 15
    if-ne p1, v1, :cond_0

    .line 16
    .line 17
    const p1, 0x7f130373

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->j:I

    .line 26
    .line 27
    if-ne p1, v1, :cond_1

    .line 28
    .line 29
    const p1, 0x7f130374

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->k:I

    .line 38
    .line 39
    if-ne p1, v1, :cond_2

    .line 40
    .line 41
    const p1, 0x7f130375

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->l:I

    .line 50
    .line 51
    if-ne p1, v1, :cond_3

    .line 52
    .line 53
    const p1, 0x7f130552

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    sget v1, Lcom/auraudio/music/Activity/UserArguementActivity;->n:I

    .line 62
    .line 63
    if-ne p1, v1, :cond_4

    .line 64
    .line 65
    const p1, 0x7f130612

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    sget v1, Lcom/auraudio/music/Activity/UserArguementActivity;->o:I

    .line 74
    .line 75
    if-ne p1, v1, :cond_5

    .line 76
    .line 77
    const p1, 0x7f130547

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    const-string p1, ""

    .line 86
    .line 87
    :goto_0
    return-object p1
.end method

.method public final G2(I)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->e:Ljava/lang/String;

    .line 5
    .line 6
    const-string v4, "zh"

    .line 7
    .line 8
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    invoke-static {p0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    sget v6, Lcom/auraudio/music/Activity/UserArguementActivity;->n:I

    .line 17
    .line 18
    if-ne p1, v6, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->g:Ljava/lang/String;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    sget v6, Lcom/auraudio/music/Activity/UserArguementActivity;->o:I

    .line 24
    .line 25
    if-ne p1, v6, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->h:Ljava/lang/String;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_1
    if-eqz v5, :cond_7

    .line 31
    .line 32
    iget v5, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->i:I

    .line 33
    .line 34
    const-string v6, "Privacy"

    .line 35
    .line 36
    if-ne p1, v5, :cond_2

    .line 37
    .line 38
    const-string v5, "User"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget v5, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->j:I

    .line 42
    .line 43
    if-ne p1, v5, :cond_3

    .line 44
    .line 45
    move-object v5, v6

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget v5, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->l:I

    .line 48
    .line 49
    if-ne p1, v5, :cond_4

    .line 50
    .line 51
    const-string v5, "PriInfo"

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    const-string v5, "NewSDKInfo"

    .line 55
    .line 56
    :goto_0
    iget v7, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->l:I

    .line 57
    .line 58
    if-ne p1, v7, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->f:Ljava/lang/String;

    .line 61
    .line 62
    new-array v2, v2, [Ljava/lang/Object;

    .line 63
    .line 64
    aput-object v4, v2, v1

    .line 65
    .line 66
    aput-object v5, v2, v0

    .line 67
    .line 68
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    if-nez v3, :cond_6

    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->f:Ljava/lang/String;

    .line 76
    .line 77
    new-array v2, v2, [Ljava/lang/Object;

    .line 78
    .line 79
    const-string v3, "en"

    .line 80
    .line 81
    aput-object v3, v2, v1

    .line 82
    .line 83
    aput-object v5, v2, v0

    .line 84
    .line 85
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    goto :goto_1

    .line 90
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->f:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v3, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->e:Ljava/lang/String;

    .line 93
    .line 94
    new-array v2, v2, [Ljava/lang/Object;

    .line 95
    .line 96
    aput-object v3, v2, v1

    .line 97
    .line 98
    aput-object v5, v2, v0

    .line 99
    .line 100
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_d

    .line 109
    .line 110
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_d

    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->e:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_d

    .line 123
    .line 124
    const-string p1, "https://track.auraudio.com/Manual/Find?p=HarmonyCarPrivacy&l=zh"

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_7
    iget v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->i:I

    .line 128
    .line 129
    if-ne p1, v0, :cond_9

    .line 130
    .line 131
    if-nez v3, :cond_8

    .line 132
    .line 133
    const-string p1, "file:///android_asset/auraudiomusic_user_en.html"

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_8
    const-string p1, "file:///android_asset/auraudiomusic_user_zh.html"

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_9
    iget v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->j:I

    .line 140
    .line 141
    if-ne p1, v0, :cond_b

    .line 142
    .line 143
    if-nez v3, :cond_a

    .line 144
    .line 145
    const-string p1, "file:///android_asset/auraudiomusic_primcy_en.html"

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_a
    const-string p1, "file:///android_asset/auraudiomusic_primcy_zh.html"

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_b
    if-nez v3, :cond_c

    .line 152
    .line 153
    const-string p1, "file:///android_asset/auraudiomusic_sdkinfo_en.html"

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_c
    const-string p1, "file:///android_asset/auraudiomusic_sdkinfo_zh.html"

    .line 157
    .line 158
    :cond_d
    :goto_1
    return-object p1
.end method

.method public final H2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const-string v1, "url"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "title"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->d:Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    const-string v1, "position"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/UserArguementActivity;->G2(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_1

    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 57
    .line 58
    invoke-virtual {v2, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->d:Landroid/widget/TextView;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/UserArguementActivity;->F2(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final I2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearHistory()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearFormData()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->b:Landroid/webkit/WebView;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptCanOpenWindowsAutomatically(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDatabaseEnabled(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setLoadsImagesAutomatically(Z)V

    .line 45
    .line 46
    .line 47
    :cond_1
    const/4 v2, -0x1

    .line 48
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setSupportZoom(Z)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    .line 55
    .line 56
    .line 57
    const-string v2, ""

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lcom/auraudio/music/tools/LanguageTool;->getAppLanguage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "Default"

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    invoke-static {p0}, Lcom/hiby/music/sdk/util/DspUtil;->getAPPLanguage(Landroid/content/Context;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->e:Ljava/lang/String;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->e:Ljava/lang/String;

    .line 89
    .line 90
    const-string v1, "Chinese_Simplified"

    .line 91
    .line 92
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    const-string v0, "zh"

    .line 99
    .line 100
    iput-object v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->e:Ljava/lang/String;

    .line 101
    .line 102
    :cond_3
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UserArguementActivity;->updateStatusBar(Z)V

    .line 6
    .line 7
    .line 8
    const p1, 0x7f0d0074

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Activity/UserArguementActivity;->initUI()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UserArguementActivity;->I2()V

    .line 18
    .line 19
    .line 20
    const p1, 0x7f0a01ec

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UserArguementActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UserArguementActivity;->H2()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public setStatusBarHeight(Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/UserArguementActivity;->setStatusBarHeight(Landroid/view/View;I)V

    return-void
.end method

.method public setStatusBarHeight(Landroid/view/View;I)V
    .locals 1

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->m:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 4
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    move-result v0

    add-int/2addr v0, p2

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    move-result p2

    if-eqz p2, :cond_2

    add-int/lit8 v0, v0, 0xa

    :cond_2
    const/4 p2, 0x0

    .line 7
    invoke-virtual {p1, p2, v0, p2, p2}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method public updateStatusBar(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/Activity/UserArguementActivity;->J2(Landroid/app/Activity;ZZ)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/UserArguementActivity;->m:Z

    .line 7
    .line 8
    return-void
.end method
