.class public final Lׅ/cc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/coroutines/CoroutineContext$Key;
.implements Lׅ/ko1;
.implements Lׅ/uq;


# static fields
.field public static final A:Lׅ/cc0;

.field public static final synthetic B:Lׅ/cc0;

.field public static final H:Lׅ/cc0;

.field public static final K:Lׅ/cc0;

.field public static final X:Lׅ/cc0;

.field public static final x:Lׅ/cc0;

.field public static final y:Lׅ/cc0;

.field public static final Р:Lׅ/cc0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/cc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/cc0;->B:Lׅ/cc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/cc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/cc0;->A:Lׅ/cc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/cc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/cc0;->X:Lׅ/cc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/cc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/cc0;->x:Lׅ/cc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/cc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/cc0;->y:Lׅ/cc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/cc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/cc0;->K:Lׅ/cc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/cc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/cc0;->H:Lׅ/cc0;

    .line 49
    .line 50
    new-instance v0, Lׅ/cc0;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/cc0;->Р:Lׅ/cc0;

    .line 56
    .line 57
    return-void
.end method

.method public static final B(Lׅ/lb2;)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auris/audioplayer/scanner/folder/DirAndSAFScanner;->о:Z

    .line 2
    .line 3
    sget-object v0, Lcom/auris/audioplayer/scanner/folder/DirAndSAFScanner;->o:Lׅ/vb1;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/util/HashSet;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit v1

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v1

    .line 19
    throw p0
.end method

.method public static А(I)Lׅ/l50;
    .locals 1

    .line 1
    sget-object v0, Lׅ/l50;->о:Lkotlin/enums/EnumEntries;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/collections/CollectionsKt;->Р(ILjava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/l50;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final В(Landroid/content/res/Resources;IZ)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, " "

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "kHz?"

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    move-object p0, v1

    .line 21
    :cond_1
    const/16 v1, 0x20

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-ne v0, v1, :cond_3

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_2
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-ne v2, v1, :cond_4

    .line 43
    .line 44
    :cond_3
    return-object p0

    .line 45
    :cond_4
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    return-object p0

    .line 50
    :goto_1
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {p1, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string v0, "PSMetaHelper"

    .line 59
    .line 60
    invoke-static {v0, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    if-eqz p2, :cond_5

    .line 64
    .line 65
    const-string p0, "?"

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const-string p0, " ?"

    .line 69
    .line 70
    :goto_2
    return-object p0
.end method


# virtual methods
.method public onScrollLimit(IIIZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onScrollProgress(IIII)V
    .locals 0

    .line 1
    return-void
.end method
