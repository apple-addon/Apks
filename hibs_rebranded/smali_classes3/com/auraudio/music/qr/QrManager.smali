.class public Lcom/auraudio/music/qr/QrManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/qr/QrManager$InstanceHolder;,
        Lcom/auraudio/music/qr/QrManager$AbsEncoder;,
        Lcom/auraudio/music/qr/QrManager$AbsDecoder;,
        Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;,
        Lcom/auraudio/music/qr/QrManager$BusinessException;,
        Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;
    }
.end annotation


# instance fields
.field private final decoderMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/qr/QrManager$AbsDecoder;",
            ">;"
        }
    .end annotation
.end field

.field private final encoderMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/qr/QrManager$AbsEncoder;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/qr/QrManager;->decoderMap:Ljava/util/Map;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/qr/QrManager;->encoderMap:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/qr/QrManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/qr/QrManager;-><init>()V

    return-void
.end method

.method public static synthetic a(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/auraudio/music/qr/QrManager;->lambda$showExportDesDialog$2(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/qr/QrManager;Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/qr/QrManager;->lambda$scanPackage$0(Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Z

    move-result p0

    return p0
.end method

.method public static synthetic c(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/auraudio/music/qr/QrManager;->lambda$showImportSourceDialog$1(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/qr/QrManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/qr/QrManager$InstanceHolder;->access$100()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private synthetic lambda$scanPackage$0(Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p3}, Ljava/io/File;->isDirectory()Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    new-instance p3, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p2, "."

    .line 20
    .line 21
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p0, p1}, Lcom/auraudio/music/qr/QrManager;->scanPackage(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :cond_0
    const-string p2, ".class"

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method private static synthetic lambda$showExportDesDialog$2(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;->onSelected(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static synthetic lambda$showImportSourceDialog$1(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;->onSelected(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private scanCoders(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalAccessException;,
            Ljava/lang/InstantiationException;
        }
    .end annotation

    .line 3
    const-class v0, Lcom/auraudio/music/qr/annotation/QrImpl;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 4
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/qr/annotation/QrImpl;

    if-nez v0, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/qr/annotation/QrImpl;->id()Ljava/lang/String;

    move-result-object v0

    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object p1

    .line 7
    instance-of v1, p1, Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    if-eqz v1, :cond_1

    .line 8
    check-cast p1, Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    iput-object v0, p1, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->id:Ljava/lang/String;

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/qr/QrManager;->regDecoder(Lcom/auraudio/music/qr/QrManager$AbsDecoder;)V

    goto :goto_0

    .line 10
    :cond_1
    instance-of v1, p1, Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    if-eqz v1, :cond_2

    .line 11
    check-cast p1, Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    iput-object v0, p1, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->id:Ljava/lang/String;

    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/qr/QrManager;->regEncoder(Lcom/auraudio/music/qr/QrManager$AbsEncoder;)V

    :cond_2
    :goto_0
    return-void
.end method

.method private scanCoders(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/IllegalAccessException;,
            Ljava/lang/InstantiationException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/qr/QrManager;->scanCoders(Ljava/lang/Class;)V

    return-void
.end method

.method private scanPackage(Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "/"

    const-string v1, "."

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getContextClassLoader()Ljava/lang/ClassLoader;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/ClassLoader;->getResource(Ljava/lang/String;)Ljava/net/URL;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    const-string p1, "###url is null###"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    new-instance v2, Ljava/io/File;

    invoke-virtual {v0}, Ljava/net/URL;->getFile()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/auraudio/music/qr/a;

    invoke-direct {v0, p0, v2, p1}, Lcom/auraudio/music/qr/a;-><init>(Lcom/auraudio/music/qr/QrManager;Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    .line 6
    :cond_1
    array-length v2, v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_2

    aget-object v5, v0, v4

    .line 7
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    .line 8
    invoke-virtual {v5, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v6

    invoke-virtual {v5, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    .line 9
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 10
    :try_start_0
    invoke-direct {p0, v5}, Lcom/auraudio/music/qr/QrManager;->scanCoders(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v5

    .line 11
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method private scanPackage(Ljava/lang/String;Landroid/content/Context;)V
    .locals 2

    .line 12
    const-string v0, "."

    const-string v1, "/"

    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 13
    invoke-static {p1, p2}, Lcom/auraudio/music/qr/util/ClassesReader;->read(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Class;

    .line 15
    :try_start_0
    invoke-direct {p0, p2}, Lcom/auraudio/music/qr/QrManager;->scanCoders(Ljava/lang/Class;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    .line 16
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public createQrcode(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/auraudio/xqrcode/a;->e(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public createQrcodeByEncoder(Ljava/lang/String;[BIILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/qr/QrManager$BusinessException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->encoderMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->generateContent([B)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1, p3, p4, p5}, Lcom/auraudio/music/qr/QrManager;->createQrcode(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_1
    new-instance p2, Lcom/auraudio/music/qr/QrManager$BusinessException;

    .line 55
    .line 56
    new-instance p3, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string p4, "encoder not found, id:"

    .line 62
    .line 63
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-direct {p2, p1}, Lcom/auraudio/music/qr/QrManager$BusinessException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p2
.end method

.method public decodeQrcode(Ljava/lang/String;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/qr/QrManager$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/qr/QrManager$1;-><init>(Lcom/auraudio/music/qr/QrManager;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/auraudio/xqrcode/a;->d(Ljava/lang/String;Ll7/b$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public decodeQrcodeByDecoder(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/qr/QrManager;->detectDecoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->onDecoded(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lcom/auraudio/music/qr/QrManager$BusinessException;

    .line 13
    .line 14
    const-string v0, "decoder not found"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Lcom/auraudio/music/qr/QrManager$BusinessException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public detectDecoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsDecoder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->decoderMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    .line 28
    .line 29
    invoke-virtual {v2, p1}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->canDecode(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_1
    new-instance p1, Lcom/auraudio/music/qr/QrManager$BusinessException;

    .line 43
    .line 44
    const-string v0, "decoder not found"

    .line 45
    .line 46
    invoke-direct {p1, v0}, Lcom/auraudio/music/qr/QrManager$BusinessException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public getDecoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsDecoder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->decoderMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    .line 8
    .line 9
    return-object p1
.end method

.method public getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->encoderMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 8
    .line 9
    return-object p1
.end method

.method public init()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ".qr"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/qr/QrManager;->scanPackage(Ljava/lang/String;Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->encoderMap:Ljava/util/Map;

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    new-instance v0, Lcom/auraudio/music/qr/encoder/PeqV1Encoder;

    .line 42
    .line 43
    invoke-direct {v0}, Lcom/auraudio/music/qr/encoder/PeqV1Encoder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regEncoder(Lcom/auraudio/music/qr/QrManager$AbsEncoder;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/music/qr/encoder/EqV1Encoder;

    .line 50
    .line 51
    invoke-direct {v0}, Lcom/auraudio/music/qr/encoder/EqV1Encoder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regEncoder(Lcom/auraudio/music/qr/QrManager$AbsEncoder;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Lcom/auraudio/music/qr/encoder/MsebV1Encoder;

    .line 58
    .line 59
    invoke-direct {v0}, Lcom/auraudio/music/qr/encoder/MsebV1Encoder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regEncoder(Lcom/auraudio/music/qr/QrManager$AbsEncoder;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->decoderMap:Ljava/util/Map;

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/music/qr/decoder/PeqV1Decoder;

    .line 74
    .line 75
    invoke-direct {v0}, Lcom/auraudio/music/qr/decoder/PeqV1Decoder;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regDecoder(Lcom/auraudio/music/qr/QrManager$AbsDecoder;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, Lcom/auraudio/music/qr/decoder/EqV1Decoder;

    .line 82
    .line 83
    invoke-direct {v0}, Lcom/auraudio/music/qr/decoder/EqV1Decoder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regDecoder(Lcom/auraudio/music/qr/QrManager$AbsDecoder;)V

    .line 87
    .line 88
    .line 89
    new-instance v0, Lcom/auraudio/music/qr/decoder/MsebV1Decoder;

    .line 90
    .line 91
    invoke-direct {v0}, Lcom/auraudio/music/qr/decoder/MsebV1Decoder;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regDecoder(Lcom/auraudio/music/qr/QrManager$AbsDecoder;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/music/qr/decoder/LoginForExternalDecoder;

    .line 98
    .line 99
    invoke-direct {v0}, Lcom/auraudio/music/qr/decoder/LoginForExternalDecoder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Lcom/auraudio/music/qr/QrManager;->regDecoder(Lcom/auraudio/music/qr/QrManager$AbsDecoder;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    return-void
.end method

.method public regDecoder(Lcom/auraudio/music/qr/QrManager$AbsDecoder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->decoderMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public regEncoder(Lcom/auraudio/music/qr/QrManager$AbsEncoder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager;->encoderMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setOnDecodeCallback(Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/qr/QrManager$2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/qr/QrManager$2;-><init>(Lcom/auraudio/music/qr/QrManager;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/xqrcode/a;->v(Lcom/auraudio/xqrcode/a$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public showExportDesDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p2, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const v3, 0x7f0a0258

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/widget/ListView;

    .line 36
    .line 37
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 38
    .line 39
    const v4, 0x7f130018

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(I)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-direct {v3, p2, p1, v4, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 52
    .line 53
    .line 54
    new-instance p2, Lcom/auraudio/music/qr/c;

    .line 55
    .line 56
    invoke-direct {p2, p1, p3, v0}, Lcom/auraudio/music/qr/c;-><init>(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LP6/A;->show()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public showImportSourceDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p2, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const v3, 0x7f0a0258

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/widget/ListView;

    .line 36
    .line 37
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 38
    .line 39
    const v4, 0x7f130019

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(I)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-direct {v3, p2, p1, v4, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 52
    .line 53
    .line 54
    new-instance p2, Lcom/auraudio/music/qr/b;

    .line 55
    .line 56
    invoke-direct {p2, p1, p3, v0}, Lcom/auraudio/music/qr/b;-><init>(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LP6/A;->show()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public startScan(Landroid/app/Activity;I)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/auraudio/xqrcode/a;->w(Landroid/app/Activity;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
