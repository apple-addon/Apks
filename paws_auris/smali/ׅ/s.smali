.class public final Lׅ/s;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Ljava/lang/Object;

.field public final H:Ljava/lang/Object;

.field public final K:Ljava/lang/Object;

.field public X:Ljava/lang/Object;

.field public final x:Ljava/lang/Object;

.field public final y:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public final synthetic В:I

.field public final К:Ljava/lang/Object;

.field public final Н:Ljava/lang/Object;

.field public final Р:Ljava/lang/Object;

.field public final Х:Ljava/lang/Object;

.field public final у:Ljava/lang/Object;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 10

    const/4 v0, 0x2

    iput v0, p0, Lׅ/s;->В:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 3
    const-string v0, "pa"

    const-string v2, "peq"

    const/4 v8, 0x1

    if-ne v0, v2, :cond_0

    const/4 v9, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v9, 0x0

    .line 4
    :goto_0
    new-instance v0, Lׅ/w20;

    const/4 v6, 0x0

    const/16 v7, 0x50

    const v3, 0x7f0808be

    const v4, 0x7f020129

    const/4 v5, 0x1

    const-string v2, "settings"

    move-object v1, p0

    invoke-direct/range {v0 .. v7}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->х:Ljava/lang/Object;

    .line 5
    new-instance v0, Lׅ/w20;

    xor-int/2addr v8, v9

    const/16 v7, 0x10

    const v3, 0x7f0803e2

    const v4, 0x7f020091

    const/4 v5, 0x0

    const-string v2, "musicFolders"

    move v6, v8

    invoke-direct/range {v0 .. v7}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 6
    new-instance v0, Lׅ/w20;

    const/4 v6, 0x0

    const/16 v7, 0x40

    const v3, 0x7f0801e4

    const v4, 0x7f020085

    const/4 v5, 0x1

    const-string v2, "eqPresets"

    invoke-direct/range {v0 .. v7}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 7
    new-instance v0, Lׅ/w20;

    const/4 v6, 0x1

    const/4 v7, 0x1

    const v3, 0x7f08080d

    const v4, 0x7f020104

    const-string v2, "reverbPresets"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 8
    new-instance v0, Lׅ/w20;

    const/4 v6, 0x0

    const/16 v7, 0x50

    const v3, 0x7f080425

    const v4, 0x7f020190

    const-string v2, "otherDsp"

    invoke-direct/range {v0 .. v7}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 9
    new-instance v0, Lׅ/w20;

    const/16 v7, 0x10

    const v3, 0x7f080094

    const v4, 0x7f0200e6

    const-string v2, "audioOutputs"

    move v6, v8

    invoke-direct/range {v0 .. v7}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 10
    new-instance v0, Lׅ/w20;

    const/4 v6, 0x0

    const/16 v7, 0x40

    const v3, 0x7f080908

    const v4, 0x7f02013e

    const-string v2, "skins3rdParty"

    invoke-direct/range {v0 .. v7}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 11
    new-instance v0, Lׅ/w20;

    const/4 v6, 0x1

    const/4 v7, 0x0

    const v3, 0x7f08000c

    const v4, 0x7f0200a3

    const/4 v5, 0x0

    const-string v2, "aa"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 12
    new-instance v0, Lׅ/w20;

    const v3, 0x7f08049d

    const v4, 0x7f0200dd

    const-string v2, "playlists"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 13
    new-instance v0, Lׅ/w20;

    const v3, 0x7f080927

    const v4, 0x7f020359

    const-string v2, "streams"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 14
    new-instance v0, Lׅ/w20;

    const v3, 0x7f0807c4

    const v4, 0x7f02015c

    const-string v2, "ratingsAndStats"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 15
    new-instance v0, Lׅ/w20;

    const v3, 0x7f0800c2

    const v4, 0x7f0201e8

    const-string v2, "bookmarks"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 16
    new-instance v0, Lׅ/w20;

    const/4 v7, 0x1

    const v3, 0x7f080301

    const v4, 0x7f020129

    const-string v2, "listMemory"

    invoke-direct/range {v0 .. v8}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/mg1;Lׅ/n;)V
    .locals 13

    const/4 v0, 0x0

    iput v0, p0, Lׅ/s;->В:I

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 56
    const-string v11, "name_without_number"

    const-string v12, "CASE artists._id WHEN 1000 THEN NULL ELSE artist END"

    const-string v1, "tag_status"

    const-string v2, "title_tag"

    const-string v3, "CASE albums._id WHEN 1000 THEN NULL ELSE album END"

    const-string v4, "file_type"

    const-string v5, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    const-string v6, "folder_files.aa_status"

    const-string v7, "thumb"

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v10, "path"

    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lׅ/s;->A:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 57
    iput-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 58
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x100

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 60
    new-instance v0, Landroid/database/CharArrayBuffer;

    invoke-direct {v0, v1}, Landroid/database/CharArrayBuffer;-><init>(I)V

    iput-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 61
    new-array v0, v0, [Ljava/lang/String;

    iput-object v0, p0, Lׅ/s;->х:Ljava/lang/Object;

    const/16 v0, 0xd

    .line 62
    new-array v0, v0, [Landroid/database/sqlite/SQLiteCursor;

    iput-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 63
    iput-object p1, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 64
    const-string v0, "__RestProvider"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auris/audioplayer/rest/RestProvider;

    iput-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 65
    iput-object p2, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 66
    new-instance v0, Lׅ/sl1;

    invoke-direct {v0}, Lׅ/sl1;-><init>()V

    iput-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 67
    new-instance v1, Lcom/auris/audioplayer/scanner/TagReader;

    invoke-direct {v1, p1, v0}, Lcom/auris/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;Lׅ/sl1;)V

    iput-object v1, p0, Lׅ/s;->x:Ljava/lang/Object;

    move-object/from16 v1, p3

    .line 68
    iput-object v1, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 69
    new-instance v1, Lׅ/h12;

    invoke-direct {v1, p1, v0}, Lׅ/h12;-><init>(Landroid/content/Context;Lׅ/sl1;)V

    iput-object v1, p0, Lׅ/s;->K:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/u21;Ljava/lang/Object;Landroid/os/Looper;Lׅ/О;)V
    .locals 8

    const/4 v0, 0x1

    iput v0, p0, Lׅ/s;->В:I

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 19
    iput-object p2, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 20
    iput-object p3, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 21
    iput-object p5, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 22
    new-instance p2, Lׅ/tr;

    .line 23
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    const/4 p3, -0x1

    .line 24
    iput p3, p2, Lׅ/tr;->А:I

    .line 25
    iput p3, p2, Lׅ/tr;->A:I

    .line 26
    sget-object p3, Lׅ/ur;->B:Lׅ/ur;

    iput-object p3, p2, Lׅ/tr;->Х:Lׅ/ur;

    .line 27
    iput-object p2, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 28
    new-instance p2, Lׅ/sr;

    .line 29
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p2, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 31
    new-instance p2, Lׅ/vr;

    .line 32
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x3

    .line 33
    iput-wide v0, p2, Lׅ/vr;->A:J

    const/16 p3, 0xff

    .line 34
    iput p3, p2, Lׅ/vr;->у:I

    .line 35
    iput-object p2, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 36
    instance-of p2, p1, Landroid/app/Application;

    if-nez p2, :cond_0

    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, p1

    .line 38
    :goto_0
    const-string p3, "RestLibrary"

    invoke-virtual {p2, p3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lׅ/mg1;

    if-eqz p2, :cond_2

    .line 39
    iput-object p2, p0, Lׅ/s;->А:Ljava/lang/Object;

    const p3, 0x7f0d0037

    .line 40
    invoke-static {p1, p3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    move-result-object p3

    iput-object p3, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 41
    new-instance p3, Lׅ/l10;

    .line 42
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 43
    iput-object p1, p3, Lׅ/l10;->В:Ljava/lang/Object;

    .line 44
    iput-object p2, p3, Lׅ/l10;->B:Ljava/lang/Object;

    .line 45
    const-string v6, ""

    const-string v7, ""

    const-string v0, ""

    const-string v1, ""

    const-string v2, ""

    const-string v3, ""

    const-string v4, ""

    const-string v5, ""

    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lׅ/l10;->х:Ljava/lang/Object;

    const/4 p1, 0x6

    .line 46
    new-array p2, p1, [Ljava/lang/String;

    const/4 p5, 0x0

    :goto_1
    if-ge p5, p1, :cond_1

    const-string v0, ""

    aput-object v0, p2, p5

    add-int/lit8 p5, p5, 0x1

    goto :goto_1

    :cond_1
    iput-object p2, p3, Lׅ/l10;->Х:Ljava/io/Serializable;

    .line 47
    iput-object p3, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 48
    const-string p1, ""

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 49
    filled-new-array {p1, p1, p1}, [Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/s;->х:Ljava/lang/Object;

    .line 50
    new-instance p1, Lׅ/qr;

    .line 51
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-object p1, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 53
    new-instance p1, Lׅ/x8;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p4, p2}, Lׅ/x8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    iput-object p1, p0, Lׅ/s;->K:Ljava/lang/Object;

    return-void

    .line 54
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public static final B(Lׅ/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lׅ/s;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0

    .line 11
    throw p0
.end method

.method public static synthetic C(Lׅ/s;ZJILjava/lang/String;JZ)V
    .locals 11

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v10, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move-wide v3, p2

    .line 6
    move v5, p4

    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    move-wide/from16 v7, p6

    .line 10
    .line 11
    move/from16 v9, p8

    .line 12
    .line 13
    invoke-virtual/range {v0 .. v10}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static b(ZLׅ/or;Z)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1}, Lׅ/pr;->К()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    iget p0, p1, Lׅ/pr;->В:I

    .line 17
    .line 18
    iget v2, p1, Lׅ/pr;->B:I

    .line 19
    .line 20
    iget v3, p1, Lׅ/pr;->А:I

    .line 21
    .line 22
    invoke-virtual {p1, p0, v2, v3, v1}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object p0, p1, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 28
    .line 29
    array-length v2, p0

    .line 30
    :goto_0
    if-ge v1, v2, :cond_2

    .line 31
    .line 32
    aget-object v3, p0, v1

    .line 33
    .line 34
    invoke-virtual {v3, v0}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 p0, 0x0

    .line 41
    :goto_1
    if-eqz p0, :cond_3

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {p1, v1, p0}, Lׅ/pr;->Н(Z[Lcom/auris/dsp/data/Band;)Z

    .line 45
    .line 46
    .line 47
    :cond_3
    iput-boolean p2, p1, Lׅ/or;->Р:Z

    .line 48
    .line 49
    invoke-virtual {p1}, Lׅ/pr;->K()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Lׅ/pr;->H(F)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public static c(Ljava/lang/Object;Lׅ/r;)Landroid/os/ParcelFileDescriptor;
    .locals 4

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/ParcelFileDescriptor;->createPipe()[Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 6
    .line 7
    new-instance v2, Lׅ/m;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p1, v0, p0, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    aget-object p0, v0, p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :catch_0
    new-instance p0, Ljava/io/FileNotFoundException;

    .line 21
    .line 22
    const-string p1, "failure making pipe"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static l(Ljava/lang/String;Ljava/lang/String;Lׅ/h12;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    invoke-static {p0}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_1
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-char v3, Ljava/io/File;->separatorChar:C

    .line 26
    .line 27
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-static {p0}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const/4 v3, 0x1

    .line 35
    if-nez p0, :cond_3

    .line 36
    .line 37
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    :try_start_0
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_2

    .line 46
    .line 47
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    sub-int/2addr p1, v3

    .line 59
    invoke-static {p3, v4, p1}, Lׅ/uh;->f0(Ljava/lang/StringBuilder;II)V

    .line 60
    .line 61
    .line 62
    const-string p1, ".jpg"

    .line 63
    .line 64
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance v4, Ljava/io/File;

    .line 72
    .line 73
    invoke-direct {v4, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/io/File;->length()J

    .line 77
    .line 78
    .line 79
    move-result-wide v5

    .line 80
    sget p1, Lׅ/xk0;->В:I

    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/io/File;->canRead()Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_2

    .line 87
    .line 88
    const-wide/16 v7, 0x1000

    .line 89
    .line 90
    cmp-long v9, v5, v7

    .line 91
    .line 92
    if-ltz v9, :cond_2

    .line 93
    .line 94
    int-to-long v7, p1

    .line 95
    cmp-long p1, v5, v7

    .line 96
    .line 97
    if-gtz p1, :cond_2

    .line 98
    .line 99
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :catchall_0
    move-exception p1

    .line 108
    goto :goto_1

    .line 109
    :cond_2
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 110
    .line 111
    .line 112
    move-object p1, v0

    .line 113
    :goto_0
    if-eqz p1, :cond_3

    .line 114
    .line 115
    return-object p1

    .line 116
    :goto_1
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_3
    iput v2, p2, Lׅ/h12;->C:I

    .line 121
    .line 122
    iput v2, p2, Lׅ/h12;->c:I

    .line 123
    .line 124
    iput-object v0, p2, Lׅ/h12;->С:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {p2, v1}, Lcom/auris/audioplayer/scanner/folder/DirAndSAFScanner;->В(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget p0, p2, Lׅ/h12;->C:I

    .line 130
    .line 131
    const/16 p1, 0xa

    .line 132
    .line 133
    if-eq p0, p1, :cond_5

    .line 134
    .line 135
    if-ne p0, v3, :cond_4

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    :goto_2
    return-object v0

    .line 139
    :cond_5
    :goto_3
    iget-object p0, p2, Lׅ/h12;->С:Ljava/lang/String;

    .line 140
    .line 141
    return-object p0
.end method

.method public static n(Landroid/content/Context;Lׅ/eh1;Landroid/database/CharArrayBuffer;Lׅ/q;Lׅ/wg;Lׅ/n;Ljava/lang/CharSequence;)I
    .locals 0

    .line 1
    invoke-interface {p1}, Lׅ/eh1;->y()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1, p6, p2}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    return p0

    .line 13
    :cond_0
    invoke-static {p3, p0, p4, p5}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/n;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 p1, 0x1

    .line 18
    if-eq p0, p1, :cond_3

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
    if-ne p0, p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p0, p3, Lׅ/q;->p:Ljava/lang/String;

    .line 25
    .line 26
    if-nez p0, :cond_2

    .line 27
    .line 28
    invoke-static {p6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_2

    .line 33
    .line 34
    invoke-interface {p6}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iput-object p0, p3, Lׅ/q;->p:Ljava/lang/String;

    .line 39
    .line 40
    :cond_2
    const/4 p0, 0x0

    .line 41
    :cond_3
    :goto_0
    return p0
.end method

.method public static y(Landroid/content/Context;Lׅ/q;Lׅ/wg;Lׅ/sl1;Lׅ/h12;Ljava/lang/StringBuilder;Lׅ/n;)I
    .locals 5

    .line 1
    iget-object v0, p1, Lׅ/q;->Н:Ljava/lang/String;

    .line 2
    .line 3
    iget-boolean v1, p1, Lׅ/q;->К:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v0, p1, Lׅ/q;->K:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    iget v0, p1, Lׅ/q;->О:I

    .line 15
    .line 16
    invoke-static {v0}, Lׅ/u31;->g(I)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p1, Lׅ/q;->K:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p1, Lׅ/q;->Р:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v0, v1, p4, p5}, Lׅ/s;->l(Ljava/lang/String;Ljava/lang/String;Lׅ/h12;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    if-eqz p4, :cond_3

    .line 31
    .line 32
    invoke-interface {p6, p1, p4}, Lׅ/n;->В(Lׅ/q;Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result p5

    .line 36
    if-eqz p5, :cond_0

    .line 37
    .line 38
    iput-object p4, p1, Lׅ/q;->о:Ljava/lang/String;

    .line 39
    .line 40
    return v3

    .line 41
    :cond_0
    invoke-static {p0, p4, p2, p3}, Lׅ/cy0;->d(Landroid/content/Context;Ljava/lang/String;Lׅ/wg;Lׅ/sl1;)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_3

    .line 46
    .line 47
    sget-object p2, Lׅ/xg;->В:Landroid/graphics/Bitmap;

    .line 48
    .line 49
    if-eq p0, p2, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0, v4}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 52
    .line 53
    .line 54
    iput-object p4, p1, Lׅ/q;->о:Ljava/lang/String;

    .line 55
    .line 56
    iput-object p0, p1, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 57
    .line 58
    return v2

    .line 59
    :cond_1
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-interface {p6, p1, v0}, Lׅ/n;->В(Lׅ/q;Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result p4

    .line 65
    if-eqz p4, :cond_2

    .line 66
    .line 67
    iput-object v0, p1, Lׅ/q;->о:Ljava/lang/String;

    .line 68
    .line 69
    return v3

    .line 70
    :cond_2
    invoke-static {p0, v0, p2, p3}, Lׅ/cy0;->d(Landroid/content/Context;Ljava/lang/String;Lׅ/wg;Lׅ/sl1;)Landroid/graphics/Bitmap;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_3

    .line 75
    .line 76
    sget-object p2, Lׅ/xg;->В:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    if-eq p0, p2, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0, v4}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p1, Lׅ/q;->о:Ljava/lang/String;

    .line 84
    .line 85
    iput-object p0, p1, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 86
    .line 87
    return v2

    .line 88
    :cond_3
    return v4
.end method

.method public static final А(Lׅ/s;)V
    .locals 15

    .line 1
    iget-object v1, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Lׅ/sr;

    .line 7
    .line 8
    iget-boolean v0, v0, Lׅ/sr;->А:Z

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/tr;

    .line 15
    .line 16
    iget-wide v2, v0, Lׅ/tr;->В:J

    .line 17
    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    cmp-long v0, v2, v4

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/s;->р()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    cmp-long v0, v2, v4

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lׅ/О;

    .line 35
    .line 36
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lׅ/u21;

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/u21;->P:Lׅ/or;

    .line 53
    .line 54
    invoke-virtual {v0}, Lׅ/pr;->К()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    const/4 v9, 0x1

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    move-object p0, v0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    const/4 v0, 0x0

    .line 67
    const/4 v9, 0x0

    .line 68
    :goto_0
    invoke-virtual {p0}, Lׅ/s;->р()J

    .line 69
    .line 70
    .line 71
    move-result-wide v5

    .line 72
    const-string v8, ""

    .line 73
    .line 74
    sget-object v12, Lׅ/ur;->B:Lׅ/ur;

    .line 75
    .line 76
    const/4 v13, 0x0

    .line 77
    const/4 v14, 0x0

    .line 78
    const/4 v3, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    const/4 v10, 0x0

    .line 82
    const/4 v11, 0x0

    .line 83
    move-object v2, p0

    .line 84
    invoke-virtual/range {v2 .. v14}, Lׅ/s;->х(ZZJILjava/lang/String;ZLjava/lang/Object;ILׅ/ur;IZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    :cond_1
    monitor-exit v1

    .line 88
    return-void

    .line 89
    :goto_1
    monitor-exit v1

    .line 90
    throw p0
.end method

.method public static К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/n;)I
    .locals 7

    .line 1
    invoke-static {p1}, Lׅ/uh;->Х(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p3, p0, v0}, Lׅ/n;->В(Lׅ/q;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/q;->о:Ljava/lang/String;

    .line 12
    .line 13
    const/4 p0, 0x4

    .line 14
    return p0

    .line 15
    :cond_0
    iget-object v1, p1, Landroid/database/CharArrayBuffer;->data:[C

    .line 16
    .line 17
    iget v3, p1, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static/range {v1 .. v6}, Lcom/auris/audioplayer/jni/NativeUtils;->native_open_fd([CIIIIZ)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 p3, 0x0

    .line 28
    if-ltz p1, :cond_1

    .line 29
    .line 30
    :try_start_0
    invoke-static {p1, p2}, Lׅ/cy0;->e(ILׅ/wg;)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-static {p1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p0, v0

    .line 40
    invoke-static {p1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    move-object p2, p3

    .line 45
    :goto_0
    const/4 p1, 0x0

    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    sget-object v1, Lׅ/xg;->В:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    if-eq p2, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lׅ/q;->о:Ljava/lang/String;

    .line 56
    .line 57
    iput-object p2, p0, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    return p0

    .line 61
    :cond_2
    iput-object p3, p0, Lׅ/q;->о:Ljava/lang/String;

    .line 62
    .line 63
    return p1
.end method

.method public static у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;
    .locals 3

    .line 1
    iget-object v0, p3, Landroid/database/CharArrayBuffer;->data:[C

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_1
    array-length v2, v0

    .line 9
    if-gez v2, :cond_0

    .line 10
    .line 11
    array-length v0, v0

    .line 12
    :goto_0
    iget v2, p3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 13
    .line 14
    if-le v0, v2, :cond_2

    .line 15
    .line 16
    move v0, v2

    .line 17
    :cond_2
    iput v0, p3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_3
    invoke-static {p0}, Lׅ/qq0;->q(Landroid/content/Context;)Ljava/io/File;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p3, p0}, Lׅ/uh;->B(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p3}, Lׅ/uh;->В(Landroid/database/CharArrayBuffer;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p3, p1}, Lׅ/uh;->B(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p3}, Lׅ/uh;->В(Landroid/database/CharArrayBuffer;)V

    .line 45
    .line 46
    .line 47
    instance-of p0, p2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    if-eqz p0, :cond_6

    .line 50
    .line 51
    check-cast p2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    iget p1, p3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 58
    .line 59
    add-int/2addr p1, p0

    .line 60
    iget-object v0, p3, Landroid/database/CharArrayBuffer;->data:[C

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    array-length v0, v0

    .line 65
    if-le p1, v0, :cond_5

    .line 66
    .line 67
    :cond_4
    invoke-static {p3, p1}, Lׅ/uh;->a(Landroid/database/CharArrayBuffer;I)V

    .line 68
    .line 69
    .line 70
    :cond_5
    iget-object v0, p3, Landroid/database/CharArrayBuffer;->data:[C

    .line 71
    .line 72
    iget v2, p3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 73
    .line 74
    invoke-virtual {p2, v1, p0, v0, v2}, Ljava/lang/StringBuilder;->getChars(II[CI)V

    .line 75
    .line 76
    .line 77
    iput p1, p3, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_6
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p3, p0}, Lׅ/uh;->B(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    const-string p0, ".jpg"

    .line 88
    .line 89
    invoke-static {p3, p0}, Lׅ/uh;->B(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-object p3
.end method


# virtual methods
.method public A()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    :cond_1
    if-ge v3, v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    check-cast v4, Lׅ/w20;

    .line 29
    .line 30
    iget-boolean v4, v4, Lׅ/w20;->A:Z

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_2
    :goto_0
    return v1
.end method

.method public H()J
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Lׅ/tr;

    .line 7
    .line 8
    iget-wide v1, v1, Lׅ/tr;->В:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-wide v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public K()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/w20;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/w20;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/w20;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/w20;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/w20;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v0, 0x0

    .line 53
    return v0

    .line 54
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 55
    return v0
.end method

.method public O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/w20;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/w20;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/w20;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/w20;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/w20;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    iget-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lׅ/w20;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_0

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    return v0

    .line 63
    :cond_0
    const/4 v0, 0x0

    .line 64
    return v0
.end method

.method public P()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Lׅ/tr;

    .line 7
    .line 8
    iget v1, v1, Lׅ/tr;->А:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public X()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/vr;

    .line 4
    .line 5
    iget-wide v1, v0, Lׅ/vr;->А:J

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v5, v1, v3

    .line 10
    .line 11
    if-eqz v5, :cond_0

    .line 12
    .line 13
    iget-wide v1, v0, Lׅ/vr;->B:J

    .line 14
    .line 15
    cmp-long v5, v1, v3

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "__RestProvider"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 35
    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v1, Lcom/auris/audioplayer/rest/RestProvider;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-wide v5, v0, Lׅ/vr;->А:J

    .line 49
    .line 50
    cmp-long v2, v5, v3

    .line 51
    .line 52
    if-nez v2, :cond_1

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    invoke-virtual {p0, v1, v2}, Lׅ/s;->x(Landroid/database/sqlite/SQLiteDatabase;Z)J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    iput-wide v5, v0, Lׅ/vr;->А:J

    .line 60
    .line 61
    :cond_1
    iget-wide v5, v0, Lׅ/vr;->B:J

    .line 62
    .line 63
    cmp-long v2, v5, v3

    .line 64
    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    invoke-virtual {p0, v1, v2}, Lׅ/s;->x(Landroid/database/sqlite/SQLiteDatabase;Z)J

    .line 69
    .line 70
    .line 71
    move-result-wide v1

    .line 72
    iput-wide v1, v0, Lׅ/vr;->B:J

    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public a(ZZLׅ/v81;Lׅ/qr;Lׅ/or;ZI)Z
    .locals 25

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    move/from16 v6, p6

    .line 8
    .line 9
    iget v3, v0, Lׅ/pw0;->B:I

    .line 10
    .line 11
    const/4 v7, 0x1

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    move/from16 v3, p1

    .line 15
    .line 16
    invoke-static {v3, v2, v7}, Lׅ/s;->b(ZLׅ/or;Z)V

    .line 17
    .line 18
    .line 19
    return v7

    .line 20
    :cond_0
    invoke-virtual {v1, v0}, Lׅ/qr;->B(Lׅ/v81;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v8, 0x0

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    :goto_0
    const/4 v7, 0x0

    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :cond_1
    invoke-virtual {v1, v0}, Lׅ/qr;->В(Lׅ/v81;)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/high16 v4, 0x10000

    .line 35
    .line 36
    and-int/2addr v4, v3

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v4, 0x0

    .line 42
    :goto_1
    if-nez p2, :cond_3

    .line 43
    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    invoke-static {v8, v2, v7}, Lׅ/s;->b(ZLׅ/or;Z)V

    .line 47
    .line 48
    .line 49
    return v7

    .line 50
    :cond_3
    and-int/lit16 v3, v3, 0xfff

    .line 51
    .line 52
    iget v5, v0, Lׅ/pw0;->B:I

    .line 53
    .line 54
    const/16 v9, 0x8

    .line 55
    .line 56
    if-lt v5, v9, :cond_13

    .line 57
    .line 58
    invoke-virtual {v0, v9}, Lׅ/pw0;->Х(I)I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    invoke-virtual {v2}, Lׅ/pr;->К()Z

    .line 67
    .line 68
    .line 69
    new-instance v11, Lcom/auris/dsp/data/Band;

    .line 70
    .line 71
    const/16 v16, 0x0

    .line 72
    .line 73
    const/16 v17, 0x0

    .line 74
    .line 75
    const/4 v12, 0x0

    .line 76
    const/4 v13, 0x0

    .line 77
    const/4 v14, 0x0

    .line 78
    const-string v15, ""

    .line 79
    .line 80
    invoke-direct/range {v11 .. v17}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 81
    .line 82
    .line 83
    const/16 v5, 0xc

    .line 84
    .line 85
    invoke-virtual {v1, v0, v5, v11}, Lׅ/qr;->А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const/4 v12, -0x1

    .line 90
    if-ne v5, v12, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    iget v13, v11, Lcom/auris/dsp/data/Band;->X:F

    .line 94
    .line 95
    invoke-virtual {v1, v0, v5, v11}, Lׅ/qr;->А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-ne v5, v12, :cond_5

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    iget v11, v11, Lcom/auris/dsp/data/Band;->X:F

    .line 103
    .line 104
    const/4 v14, 0x2

    .line 105
    if-eqz v4, :cond_b

    .line 106
    .line 107
    sub-int/2addr v3, v14

    .line 108
    const/16 v4, 0x40

    .line 109
    .line 110
    invoke-static {v3, v8, v4}, Lcom/auris/utils/Utils;->у(III)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    new-array v4, v3, [Lcom/auris/dsp/data/Band;

    .line 115
    .line 116
    const/4 v9, 0x0

    .line 117
    :goto_2
    if-ge v9, v3, :cond_8

    .line 118
    .line 119
    new-instance v14, Lcom/auris/dsp/data/Band;

    .line 120
    .line 121
    const/16 v19, 0x1

    .line 122
    .line 123
    const/16 v20, 0x1

    .line 124
    .line 125
    const/4 v15, 0x0

    .line 126
    const/16 v16, 0x0

    .line 127
    .line 128
    const/16 v17, 0x0

    .line 129
    .line 130
    const-string v18, ""

    .line 131
    .line 132
    invoke-direct/range {v14 .. v20}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 133
    .line 134
    .line 135
    iget-boolean v15, v14, Lcom/auris/dsp/data/Band;->y:Z

    .line 136
    .line 137
    if-eq v15, v6, :cond_6

    .line 138
    .line 139
    iput-boolean v6, v14, Lcom/auris/dsp/data/Band;->y:Z

    .line 140
    .line 141
    invoke-virtual {v14}, Lcom/auris/dsp/data/Band;->Х()V

    .line 142
    .line 143
    .line 144
    :cond_6
    invoke-virtual {v1, v0, v5, v14}, Lׅ/qr;->А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-ne v5, v12, :cond_7

    .line 149
    .line 150
    const/4 v4, 0x0

    .line 151
    goto :goto_3

    .line 152
    :cond_7
    aput-object v14, v4, v9

    .line 153
    .line 154
    add-int/lit8 v9, v9, 0x1

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_8
    :goto_3
    if-nez v4, :cond_9

    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_9
    invoke-virtual {v2, v8, v4}, Lׅ/pr;->Н(Z[Lcom/auris/dsp/data/Band;)Z

    .line 162
    .line 163
    .line 164
    iget-object v0, v2, Lׅ/pr;->x:Lcom/auris/dsp/data/Band;

    .line 165
    .line 166
    invoke-virtual {v0, v13}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 167
    .line 168
    .line 169
    iget-object v0, v2, Lׅ/pr;->y:Lcom/auris/dsp/data/Band;

    .line 170
    .line 171
    invoke-virtual {v0, v11}, Lcom/auris/dsp/data/Band;->у(F)Z

    .line 172
    .line 173
    .line 174
    move-object v0, v2

    .line 175
    :cond_a
    const/4 v1, 0x1

    .line 176
    goto/16 :goto_9

    .line 177
    .line 178
    :cond_b
    const/4 v4, 0x5

    .line 179
    if-ge v3, v4, :cond_c

    .line 180
    .line 181
    goto/16 :goto_0

    .line 182
    .line 183
    :cond_c
    const/16 v4, 0x10

    .line 184
    .line 185
    new-array v15, v4, [I

    .line 186
    .line 187
    new-array v4, v4, [F

    .line 188
    .line 189
    new-instance v16, Lcom/auris/dsp/data/Band;

    .line 190
    .line 191
    const/16 v21, 0x1

    .line 192
    .line 193
    const/16 v22, 0x0

    .line 194
    .line 195
    const/16 v17, 0x0

    .line 196
    .line 197
    const/16 v18, 0x0

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    const-string v20, ""

    .line 202
    .line 203
    invoke-direct/range {v16 .. v22}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v14, v16

    .line 207
    .line 208
    const/16 v7, 0x22

    .line 209
    .line 210
    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    const/4 v7, 0x2

    .line 215
    const/16 v23, 0x0

    .line 216
    .line 217
    const/16 v24, 0x0

    .line 218
    .line 219
    :goto_4
    if-ge v7, v3, :cond_11

    .line 220
    .line 221
    invoke-virtual {v1, v0, v5, v14}, Lׅ/qr;->А(Lׅ/v81;ILcom/auris/dsp/data/Band;)I

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    if-ne v5, v12, :cond_d

    .line 226
    .line 227
    goto/16 :goto_0

    .line 228
    .line 229
    :cond_d
    invoke-virtual {v14}, Lcom/auris/dsp/data/Band;->B()I

    .line 230
    .line 231
    .line 232
    move-result v16

    .line 233
    array-length v12, v15

    .line 234
    const/high16 v17, 0x3fe00000    # 1.75f

    .line 235
    .line 236
    if-ne v8, v12, :cond_e

    .line 237
    .line 238
    int-to-float v12, v8

    .line 239
    mul-float v12, v12, v17

    .line 240
    .line 241
    float-to-int v12, v12

    .line 242
    invoke-static {v9, v12}, Ljava/lang/Math;->max(II)I

    .line 243
    .line 244
    .line 245
    move-result v12

    .line 246
    new-array v9, v12, [I

    .line 247
    .line 248
    invoke-static {v8, v12}, Ljava/lang/Math;->min(II)I

    .line 249
    .line 250
    .line 251
    move-result v12

    .line 252
    const/4 v0, 0x0

    .line 253
    invoke-static {v15, v0, v9, v0, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 254
    .line 255
    .line 256
    move-object v15, v9

    .line 257
    goto :goto_5

    .line 258
    :cond_e
    move-object v9, v15

    .line 259
    :goto_5
    add-int/lit8 v0, v8, 0x1

    .line 260
    .line 261
    aput v16, v15, v8

    .line 262
    .line 263
    iget v8, v14, Lcom/auris/dsp/data/Band;->X:F

    .line 264
    .line 265
    array-length v12, v4

    .line 266
    move/from16 v15, v24

    .line 267
    .line 268
    if-ne v15, v12, :cond_f

    .line 269
    .line 270
    int-to-float v12, v15

    .line 271
    mul-float v12, v12, v17

    .line 272
    .line 273
    float-to-int v12, v12

    .line 274
    move/from16 v16, v0

    .line 275
    .line 276
    const/16 v0, 0x8

    .line 277
    .line 278
    invoke-static {v0, v12}, Ljava/lang/Math;->max(II)I

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    new-array v0, v12, [F

    .line 283
    .line 284
    invoke-static {v15, v12}, Ljava/lang/Math;->min(II)I

    .line 285
    .line 286
    .line 287
    move-result v12

    .line 288
    move/from16 v17, v7

    .line 289
    .line 290
    const/4 v7, 0x0

    .line 291
    invoke-static {v4, v7, v0, v7, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 292
    .line 293
    .line 294
    move-object v4, v0

    .line 295
    goto :goto_6

    .line 296
    :cond_f
    move/from16 v16, v0

    .line 297
    .line 298
    move/from16 v17, v7

    .line 299
    .line 300
    const/4 v7, 0x0

    .line 301
    move-object v0, v4

    .line 302
    :goto_6
    add-int/lit8 v24, v15, 0x1

    .line 303
    .line 304
    aput v8, v4, v15

    .line 305
    .line 306
    invoke-virtual {v14}, Lcom/auris/dsp/data/Band;->B()I

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    const/4 v8, -0x1

    .line 311
    if-lt v8, v4, :cond_10

    .line 312
    .line 313
    :goto_7
    return v7

    .line 314
    :cond_10
    iget-boolean v4, v14, Lcom/auris/dsp/data/Band;->К:Z

    .line 315
    .line 316
    move/from16 v12, v23

    .line 317
    .line 318
    or-int v23, v4, v12

    .line 319
    .line 320
    add-int/lit8 v4, v17, 0x1

    .line 321
    .line 322
    move v7, v4

    .line 323
    move-object v15, v9

    .line 324
    move/from16 v8, v16

    .line 325
    .line 326
    const/16 v9, 0x8

    .line 327
    .line 328
    const/4 v12, -0x1

    .line 329
    move-object v4, v0

    .line 330
    move-object/from16 v0, p3

    .line 331
    .line 332
    goto :goto_4

    .line 333
    :cond_11
    move/from16 v12, v23

    .line 334
    .line 335
    move/from16 v5, v24

    .line 336
    .line 337
    const/4 v7, 0x0

    .line 338
    move-object v0, v2

    .line 339
    if-lez v5, :cond_a

    .line 340
    .line 341
    move v2, v11

    .line 342
    move v1, v13

    .line 343
    move-object v3, v15

    .line 344
    invoke-virtual/range {v0 .. v6}, Lׅ/pr;->В(FF[I[FIZ)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-eqz v1, :cond_a

    .line 349
    .line 350
    iget-object v1, v0, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 351
    .line 352
    array-length v2, v1

    .line 353
    const/4 v8, 0x0

    .line 354
    :goto_8
    if-ge v8, v2, :cond_a

    .line 355
    .line 356
    aget-object v3, v1, v8

    .line 357
    .line 358
    iget-boolean v4, v3, Lcom/auris/dsp/data/Band;->A:Z

    .line 359
    .line 360
    if-eqz v4, :cond_12

    .line 361
    .line 362
    invoke-virtual {v3, v12}, Lcom/auris/dsp/data/Band;->К(Z)Z

    .line 363
    .line 364
    .line 365
    :cond_12
    add-int/lit8 v8, v8, 0x1

    .line 366
    .line 367
    goto :goto_8

    .line 368
    :goto_9
    iput-boolean v1, v0, Lׅ/or;->Р:Z

    .line 369
    .line 370
    invoke-virtual {v0}, Lׅ/pr;->K()V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v10}, Lׅ/pr;->H(F)V

    .line 374
    .line 375
    .line 376
    return v1

    .line 377
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 378
    .line 379
    const-string v1, "Failed requirement."

    .line 380
    .line 381
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw v0
.end method

.method public d(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/x8;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/sr;

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-boolean p1, v1, Lׅ/sr;->А:Z

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v2, v3, v3, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    iget p1, v1, Lׅ/sr;->B:I

    .line 33
    .line 34
    add-int/lit8 p1, p1, 0x1

    .line 35
    .line 36
    iput p1, v1, Lׅ/sr;->B:I

    .line 37
    .line 38
    const/4 p1, 0x2

    .line 39
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 40
    .line 41
    .line 42
    const-wide/16 v1, 0x3e8

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public e()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/sr;

    .line 4
    .line 5
    iget v1, v0, Lׅ/sr;->В:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    add-int/2addr v1, v2

    .line 9
    iput v1, v0, Lׅ/sr;->В:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/s;->Х()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/x8;

    .line 17
    .line 18
    const-wide/16 v3, 0x3e8

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public f(IJLׅ/q;Lׅ/wg;)I
    .locals 10

    .line 1
    const-string v1, ""

    .line 2
    .line 3
    const-string v2, "AAResolver"

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, [Landroid/database/sqlite/SQLiteCursor;

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/s;->х:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v4, v0

    .line 13
    check-cast v4, [Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/mg1;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    packed-switch p1, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-object v6, v5

    .line 27
    goto :goto_1

    .line 28
    :pswitch_0
    invoke-virtual {v0}, Lׅ/mg1;->getYears()Lׅ/vj1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    move-object v6, v0

    .line 33
    goto :goto_1

    .line 34
    :pswitch_1
    invoke-virtual {v0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :pswitch_2
    invoke-virtual {v0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :pswitch_3
    invoke-virtual {v0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :pswitch_4
    invoke-virtual {v0}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_0

    .line 54
    :pswitch_5
    invoke-virtual {v0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    goto :goto_0

    .line 59
    :pswitch_6
    invoke-virtual {v0}, Lׅ/mg1;->getFoldersHier()Lׅ/cg1;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    goto :goto_0

    .line 64
    :pswitch_7
    invoke-virtual {v0}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_0

    .line 69
    :pswitch_8
    invoke-virtual {v0}, Lׅ/mg1;->getAlbumsByArtist()Lׅ/ue1;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    goto :goto_0

    .line 74
    :pswitch_9
    invoke-virtual {v0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_0

    .line 79
    :pswitch_a
    invoke-virtual {v0}, Lׅ/mg1;->getRawFiles()Lׅ/xi1;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    goto :goto_0

    .line 84
    :pswitch_b
    invoke-virtual {v0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    goto :goto_0

    .line 89
    :goto_1
    const/4 v0, 0x0

    .line 90
    if-nez v6, :cond_0

    .line 91
    .line 92
    return v0

    .line 93
    :cond_0
    iput-object v6, p4, Lׅ/q;->H:Lׅ/qg1;

    .line 94
    .line 95
    :try_start_0
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    aput-object v7, v4, v0

    .line 100
    .line 101
    aget-object v0, v3, p1

    .line 102
    .line 103
    if-eqz v0, :cond_2

    .line 104
    .line 105
    invoke-virtual {v0, v4}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    .line 107
    .line 108
    :try_start_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_2

    .line 113
    .line 114
    invoke-virtual {v0}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-nez v7, :cond_2

    .line 119
    .line 120
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->getCount()I
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    .line 122
    .line 123
    move-object v5, v0

    .line 124
    goto :goto_3

    .line 125
    :catchall_0
    move-exception v0

    .line 126
    move-object p1, v0

    .line 127
    goto/16 :goto_7

    .line 128
    .line 129
    :catch_0
    move-exception v0

    .line 130
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    if-eqz v0, :cond_1

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_1
    move-object v0, v1

    .line 138
    :goto_2
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    :cond_2
    :goto_3
    if-nez v5, :cond_3

    .line 142
    .line 143
    iget-object v0, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, [Ljava/lang/String;

    .line 146
    .line 147
    invoke-interface {v6}, Lׅ/qg1;->J0()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    const/4 v7, 0x7

    .line 152
    aput-object v5, v0, v7

    .line 153
    .line 154
    invoke-interface {v6}, Lׅ/qg1;->К()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    const/16 v7, 0x8

    .line 159
    .line 160
    aput-object v5, v0, v7

    .line 161
    .line 162
    iget-object v5, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v5, Lcom/auris/audioplayer/rest/RestProvider;

    .line 165
    .line 166
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-interface {v6, v5, v0, v4, p1}, Lׅ/qg1;->f0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    instance-of v0, v5, Landroid/database/sqlite/SQLiteCursor;

    .line 175
    .line 176
    if-eqz v0, :cond_3

    .line 177
    .line 178
    move-object v0, v5

    .line 179
    check-cast v0, Landroid/database/sqlite/SQLiteCursor;

    .line 180
    .line 181
    aput-object v0, v3, p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 182
    .line 183
    :cond_3
    move-object v6, v5

    .line 184
    if-eqz v6, :cond_8

    .line 185
    .line 186
    :try_start_3
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_5

    .line 191
    .line 192
    move-object v3, p0

    .line 193
    move v7, p1

    .line 194
    move-wide v8, p2

    .line 195
    move-object v5, p4

    .line 196
    move-object v4, p5

    .line 197
    invoke-virtual/range {v3 .. v9}, Lׅ/s;->g(Lׅ/wg;Lׅ/q;Landroid/database/Cursor;IJ)I

    .line 198
    .line 199
    .line 200
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 201
    :try_start_4
    instance-of p2, v6, Landroid/database/sqlite/SQLiteCursor;

    .line 202
    .line 203
    if-eqz p2, :cond_4

    .line 204
    .line 205
    invoke-interface {v6}, Landroid/database/Cursor;->deactivate()V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_4
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 210
    .line 211
    .line 212
    :goto_4
    return p1

    .line 213
    :catchall_1
    move-exception v0

    .line 214
    move-object p1, v0

    .line 215
    goto :goto_5

    .line 216
    :cond_5
    instance-of p1, v6, Landroid/database/sqlite/SQLiteCursor;

    .line 217
    .line 218
    if-eqz p1, :cond_6

    .line 219
    .line 220
    invoke-interface {v6}, Landroid/database/Cursor;->deactivate()V

    .line 221
    .line 222
    .line 223
    goto :goto_8

    .line 224
    :cond_6
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 225
    .line 226
    .line 227
    goto :goto_8

    .line 228
    :goto_5
    instance-of p2, v6, Landroid/database/sqlite/SQLiteCursor;

    .line 229
    .line 230
    if-eqz p2, :cond_7

    .line 231
    .line 232
    invoke-interface {v6}, Landroid/database/Cursor;->deactivate()V

    .line 233
    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_7
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 237
    .line 238
    .line 239
    :goto_6
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 240
    :goto_7
    invoke-static {v2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 241
    .line 242
    .line 243
    :cond_8
    :goto_8
    const/4 p1, 0x3

    .line 244
    return p1

    .line 245
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public g(Lׅ/wg;Lׅ/q;Landroid/database/Cursor;IJ)I
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v1, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    iget-object v4, v0, Lׅ/s;->y:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v10, v4

    .line 12
    check-cast v10, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    iget-object v4, v0, Lׅ/s;->у:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v6, v4

    .line 17
    check-cast v6, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    iget-object v4, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 20
    .line 21
    move-object v12, v4

    .line 22
    check-cast v12, Lׅ/n;

    .line 23
    .line 24
    iget-object v4, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v13, v4

    .line 27
    check-cast v13, Landroid/database/CharArrayBuffer;

    .line 28
    .line 29
    const/4 v14, 0x3

    .line 30
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 31
    .line 32
    .line 33
    move-result v15

    .line 34
    const/4 v4, 0x4

    .line 35
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const/4 v7, 0x0

    .line 40
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    const/16 v9, 0x8

    .line 45
    .line 46
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    const/4 v11, 0x5

    .line 51
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 52
    .line 53
    .line 54
    move-result v16

    .line 55
    const/4 v14, 0x6

    .line 56
    const/16 v18, 0x4

    .line 57
    .line 58
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const/16 v14, 0x9

    .line 63
    .line 64
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v14

    .line 68
    const/16 v11, 0xa

    .line 69
    .line 70
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    const/16 v7, 0xb

    .line 75
    .line 76
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    move-object/from16 v22, v6

    .line 81
    .line 82
    const/4 v6, 0x7

    .line 83
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    iput v15, v2, Lׅ/q;->О:I

    .line 88
    .line 89
    move-object/from16 v23, v7

    .line 90
    .line 91
    iget-object v7, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v7, Landroid/content/Context;

    .line 94
    .line 95
    move-object/from16 v24, v7

    .line 96
    .line 97
    move/from16 v25, v9

    .line 98
    .line 99
    if-eqz v4, :cond_4

    .line 100
    .line 101
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v26

    .line 105
    if-lez v26, :cond_4

    .line 106
    .line 107
    invoke-static {v4}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v26

    .line 111
    if-eqz v26, :cond_0

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    const/4 v7, 0x0

    .line 115
    invoke-virtual {v4, v7}, Ljava/lang/String;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    const/16 v7, 0x2f

    .line 120
    .line 121
    if-eq v9, v7, :cond_2

    .line 122
    .line 123
    invoke-static {v14}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-nez v7, :cond_1

    .line 128
    .line 129
    new-instance v7, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-static {v14}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    goto :goto_0

    .line 149
    :cond_1
    const/4 v4, 0x0

    .line 150
    goto :goto_0

    .line 151
    :cond_2
    const-string v9, "com.auris.audioplayer"

    .line 152
    .line 153
    invoke-virtual {v4, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    const/4 v14, 0x1

    .line 158
    if-le v9, v14, :cond_4

    .line 159
    .line 160
    add-int/lit8 v14, v9, -0x1

    .line 161
    .line 162
    invoke-virtual {v4, v14}, Ljava/lang/String;->charAt(I)C

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    move/from16 v28, v9

    .line 167
    .line 168
    const/16 v9, 0x5f

    .line 169
    .line 170
    if-eq v14, v9, :cond_3

    .line 171
    .line 172
    if-ne v14, v7, :cond_4

    .line 173
    .line 174
    :cond_3
    new-instance v7, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-static/range {v24 .. v24}, Lׅ/qq0;->q(Landroid/content/Context;)Ljava/io/File;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    add-int/lit8 v9, v28, 0x16

    .line 187
    .line 188
    invoke-virtual {v4, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    :cond_4
    :goto_0
    iput-object v4, v2, Lׅ/q;->Н:Ljava/lang/String;

    .line 200
    .line 201
    const/4 v7, 0x5

    .line 202
    if-eq v3, v7, :cond_6

    .line 203
    .line 204
    const/4 v7, 0x6

    .line 205
    if-ne v3, v7, :cond_5

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_5
    move-object v4, v2

    .line 209
    const/4 v7, 0x0

    .line 210
    move-object/from16 v2, p1

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_6
    :goto_1
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-nez v4, :cond_5

    .line 218
    .line 219
    iget-object v1, v2, Lׅ/q;->Н:Ljava/lang/String;

    .line 220
    .line 221
    invoke-static {v1}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_7

    .line 226
    .line 227
    const/4 v7, 0x0

    .line 228
    iput-boolean v7, v2, Lׅ/q;->К:Z

    .line 229
    .line 230
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v1, Landroid/content/Context;

    .line 233
    .line 234
    iget-object v3, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 235
    .line 236
    move-object v4, v3

    .line 237
    check-cast v4, Lׅ/sl1;

    .line 238
    .line 239
    iget-object v3, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 240
    .line 241
    move-object v5, v3

    .line 242
    check-cast v5, Lׅ/h12;

    .line 243
    .line 244
    iget-object v3, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 245
    .line 246
    move-object v7, v3

    .line 247
    check-cast v7, Lׅ/n;

    .line 248
    .line 249
    move-object/from16 v3, p1

    .line 250
    .line 251
    move-object/from16 v6, v22

    .line 252
    .line 253
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/wg;Lׅ/sl1;Lׅ/h12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    return v1

    .line 258
    :cond_7
    :goto_2
    const/16 v17, 0x3

    .line 259
    .line 260
    goto/16 :goto_1f

    .line 261
    .line 262
    :goto_3
    iput-object v5, v4, Lׅ/q;->K:Ljava/lang/String;

    .line 263
    .line 264
    invoke-static {v15}, Lׅ/u31;->g(I)Z

    .line 265
    .line 266
    .line 267
    move-result v9

    .line 268
    const/4 v14, 0x2

    .line 269
    if-eqz v9, :cond_c

    .line 270
    .line 271
    sget-object v8, Lׅ/m30;->f:Lׅ/xu1;

    .line 272
    .line 273
    iget-boolean v8, v8, Lׅ/ih;->А:Z

    .line 274
    .line 275
    if-eqz v8, :cond_9

    .line 276
    .line 277
    const/4 v8, 0x1

    .line 278
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    iput-object v1, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 283
    .line 284
    const/4 v9, 0x0

    .line 285
    iput-object v9, v4, Lׅ/q;->Р:Ljava/lang/String;

    .line 286
    .line 287
    iput-object v6, v4, Lׅ/q;->P:Ljava/lang/String;

    .line 288
    .line 289
    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    if-nez v1, :cond_8

    .line 294
    .line 295
    iget-object v1, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 296
    .line 297
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    if-nez v1, :cond_8

    .line 302
    .line 303
    goto :goto_5

    .line 304
    :cond_8
    iput-object v9, v4, Lׅ/q;->P:Ljava/lang/String;

    .line 305
    .line 306
    iput-object v9, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 307
    .line 308
    goto :goto_4

    .line 309
    :cond_9
    const/4 v9, 0x0

    .line 310
    :goto_4
    iput-object v11, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 311
    .line 312
    iget-object v1, v4, Lׅ/q;->H:Lׅ/qg1;

    .line 313
    .line 314
    instance-of v1, v1, Lׅ/tf1;

    .line 315
    .line 316
    if-nez v1, :cond_a

    .line 317
    .line 318
    iput-object v6, v4, Lׅ/q;->P:Ljava/lang/String;

    .line 319
    .line 320
    :cond_a
    :goto_5
    and-int/lit8 v1, v16, 0x1

    .line 321
    .line 322
    if-eqz v1, :cond_b

    .line 323
    .line 324
    :goto_6
    const/4 v1, 0x1

    .line 325
    goto :goto_7

    .line 326
    :cond_b
    const/4 v1, 0x0

    .line 327
    :goto_7
    move/from16 v19, v1

    .line 328
    .line 329
    goto/16 :goto_c

    .line 330
    .line 331
    :cond_c
    const/4 v9, 0x0

    .line 332
    const/4 v11, 0x1

    .line 333
    if-eq v8, v11, :cond_11

    .line 334
    .line 335
    if-nez v5, :cond_d

    .line 336
    .line 337
    const/4 v11, 0x1

    .line 338
    goto :goto_b

    .line 339
    :cond_d
    iget-object v1, v0, Lׅ/s;->x:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v1, Lcom/auris/audioplayer/scanner/TagReader;

    .line 342
    .line 343
    const/16 v6, 0x107

    .line 344
    .line 345
    invoke-virtual {v1, v5, v15, v6}, Lcom/auris/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    if-lez v6, :cond_e

    .line 350
    .line 351
    and-int/lit8 v8, v6, 0x1

    .line 352
    .line 353
    if-eqz v8, :cond_e

    .line 354
    .line 355
    iget-object v1, v1, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 356
    .line 357
    iput-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 358
    .line 359
    goto :goto_8

    .line 360
    :cond_e
    const/4 v6, 0x0

    .line 361
    :goto_8
    and-int/lit8 v1, v6, 0x1

    .line 362
    .line 363
    if-eqz v1, :cond_7

    .line 364
    .line 365
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v1, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 368
    .line 369
    iget-object v1, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 370
    .line 371
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-eqz v1, :cond_f

    .line 376
    .line 377
    invoke-static {v5}, Lׅ/uh;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    iput-object v1, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 382
    .line 383
    goto :goto_9

    .line 384
    :cond_f
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 385
    .line 386
    check-cast v1, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 387
    .line 388
    iget-object v1, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 389
    .line 390
    iput-object v1, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 391
    .line 392
    :goto_9
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast v1, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 395
    .line 396
    iget-object v8, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 397
    .line 398
    iput-object v8, v4, Lׅ/q;->Р:Ljava/lang/String;

    .line 399
    .line 400
    iget-object v1, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 401
    .line 402
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    if-nez v1, :cond_10

    .line 407
    .line 408
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 409
    .line 410
    check-cast v1, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 411
    .line 412
    iget-object v1, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 413
    .line 414
    goto :goto_a

    .line 415
    :cond_10
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v1, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 418
    .line 419
    iget-object v1, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 420
    .line 421
    :goto_a
    iput-object v1, v4, Lׅ/q;->P:Ljava/lang/String;

    .line 422
    .line 423
    and-int/lit8 v1, v6, 0x4

    .line 424
    .line 425
    if-eqz v1, :cond_b

    .line 426
    .line 427
    goto :goto_6

    .line 428
    :cond_11
    :goto_b
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v8

    .line 432
    iput-object v8, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 433
    .line 434
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v1

    .line 438
    iput-object v1, v4, Lׅ/q;->Р:Ljava/lang/String;

    .line 439
    .line 440
    iput-object v6, v4, Lׅ/q;->P:Ljava/lang/String;

    .line 441
    .line 442
    and-int/lit8 v1, v16, 0x1

    .line 443
    .line 444
    if-eqz v1, :cond_b

    .line 445
    .line 446
    goto :goto_6

    .line 447
    :goto_c
    const/4 v11, 0x1

    .line 448
    if-ne v3, v14, :cond_12

    .line 449
    .line 450
    iput-boolean v11, v4, Lׅ/q;->К:Z

    .line 451
    .line 452
    :cond_12
    iget-object v1, v4, Lׅ/q;->H:Lׅ/qg1;

    .line 453
    .line 454
    instance-of v3, v1, Lׅ/tf1;

    .line 455
    .line 456
    const-wide/16 v20, 0x0

    .line 457
    .line 458
    if-nez v3, :cond_21

    .line 459
    .line 460
    and-int/lit8 v3, v25, 0x2

    .line 461
    .line 462
    if-eqz v3, :cond_13

    .line 463
    .line 464
    const/16 v25, 0x1

    .line 465
    .line 466
    goto :goto_d

    .line 467
    :cond_13
    const/16 v25, 0x0

    .line 468
    .line 469
    :goto_d
    iget-object v3, v4, Lׅ/q;->P:Ljava/lang/String;

    .line 470
    .line 471
    iget-object v6, v4, Lׅ/q;->Р:Ljava/lang/String;

    .line 472
    .line 473
    iget-object v8, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 474
    .line 475
    instance-of v7, v1, Lׅ/ph1;

    .line 476
    .line 477
    if-nez v7, :cond_14

    .line 478
    .line 479
    :goto_e
    move-object v3, v2

    .line 480
    move-object v2, v4

    .line 481
    move-object v11, v10

    .line 482
    move/from16 v27, v15

    .line 483
    .line 484
    move-object/from16 v14, v23

    .line 485
    .line 486
    move-object/from16 v8, v24

    .line 487
    .line 488
    const/4 v7, 0x3

    .line 489
    const/4 v15, 0x1

    .line 490
    const/16 v24, 0x2

    .line 491
    .line 492
    const/16 v26, 0x0

    .line 493
    .line 494
    move-object/from16 v23, v5

    .line 495
    .line 496
    goto/16 :goto_16

    .line 497
    .line 498
    :cond_14
    const-wide/16 v27, 0x3e8

    .line 499
    .line 500
    cmp-long v7, p5, v27

    .line 501
    .line 502
    if-nez v7, :cond_15

    .line 503
    .line 504
    invoke-interface {v1}, Lׅ/qg1;->o0()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v3

    .line 508
    move-object v6, v9

    .line 509
    move-object v7, v6

    .line 510
    :goto_f
    move-object v8, v3

    .line 511
    goto :goto_10

    .line 512
    :cond_15
    move-object v7, v6

    .line 513
    move-object v6, v8

    .line 514
    goto :goto_f

    .line 515
    :goto_10
    invoke-static {v8}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    if-eqz v3, :cond_16

    .line 520
    .line 521
    goto :goto_e

    .line 522
    :cond_16
    move-object v3, v5

    .line 523
    move-object v5, v1

    .line 524
    check-cast v5, Lׅ/ph1;

    .line 525
    .line 526
    const/4 v9, 0x0

    .line 527
    move-object v11, v10

    .line 528
    const/16 v27, 0x1

    .line 529
    .line 530
    const/4 v10, -0x1

    .line 531
    move/from16 v27, v15

    .line 532
    .line 533
    move-object/from16 v14, v23

    .line 534
    .line 535
    const/4 v15, 0x1

    .line 536
    move-object/from16 v23, v3

    .line 537
    .line 538
    move-object/from16 v3, v24

    .line 539
    .line 540
    const/16 v24, 0x2

    .line 541
    .line 542
    invoke-interface/range {v5 .. v11}, Lׅ/ph1;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 543
    .line 544
    .line 545
    move-result-object v7

    .line 546
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 547
    .line 548
    .line 549
    move-result v6

    .line 550
    if-eqz v6, :cond_17

    .line 551
    .line 552
    :goto_11
    move-object v8, v3

    .line 553
    const/4 v7, 0x3

    .line 554
    :goto_12
    const/16 v26, 0x0

    .line 555
    .line 556
    move-object v3, v2

    .line 557
    move-object v2, v4

    .line 558
    goto/16 :goto_16

    .line 559
    .line 560
    :cond_17
    invoke-interface {v5}, Lׅ/ph1;->s0()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v5

    .line 564
    invoke-static {v3, v5, v7, v13}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 565
    .line 566
    .line 567
    move-result-object v5

    .line 568
    if-nez v5, :cond_18

    .line 569
    .line 570
    goto :goto_11

    .line 571
    :cond_18
    iget-object v6, v5, Landroid/database/CharArrayBuffer;->data:[C

    .line 572
    .line 573
    iget v8, v5, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 574
    .line 575
    const/4 v9, 0x0

    .line 576
    invoke-static {v6, v9, v8}, Lcom/auris/audioplayer/jni/NativeUtils;->native_file_size_ar([CII)J

    .line 577
    .line 578
    .line 579
    move-result-wide v28

    .line 580
    cmp-long v6, v28, v20

    .line 581
    .line 582
    if-gez v6, :cond_19

    .line 583
    .line 584
    const/4 v6, 0x4

    .line 585
    goto :goto_13

    .line 586
    :cond_19
    if-nez v6, :cond_1a

    .line 587
    .line 588
    sget-object v1, Lׅ/xg;->B:Landroid/graphics/Bitmap;

    .line 589
    .line 590
    iput-object v1, v4, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 591
    .line 592
    invoke-static {v5}, Lׅ/uh;->Х(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    iput-object v1, v4, Lׅ/q;->о:Ljava/lang/String;

    .line 597
    .line 598
    move-object v8, v3

    .line 599
    const/4 v7, 0x2

    .line 600
    goto :goto_12

    .line 601
    :cond_1a
    invoke-static {v4, v5, v2, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/n;)I

    .line 602
    .line 603
    .line 604
    move-result v5

    .line 605
    if-eq v5, v15, :cond_1b

    .line 606
    .line 607
    const/4 v6, 0x4

    .line 608
    if-ne v5, v6, :cond_1c

    .line 609
    .line 610
    const/16 v18, 0x4

    .line 611
    .line 612
    :cond_1b
    move-object v8, v3

    .line 613
    const/16 v26, 0x0

    .line 614
    .line 615
    move-object v3, v2

    .line 616
    move-object v2, v4

    .line 617
    goto :goto_15

    .line 618
    :cond_1c
    :goto_13
    instance-of v5, v1, Lׅ/eh1;

    .line 619
    .line 620
    if-eqz v5, :cond_1e

    .line 621
    .line 622
    iget-object v5, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 623
    .line 624
    check-cast v5, Landroid/content/Context;

    .line 625
    .line 626
    check-cast v1, Lׅ/eh1;

    .line 627
    .line 628
    iget-object v8, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 629
    .line 630
    check-cast v8, Landroid/database/CharArrayBuffer;

    .line 631
    .line 632
    iget-object v10, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 633
    .line 634
    check-cast v10, Lׅ/n;

    .line 635
    .line 636
    move-object v6, v2

    .line 637
    move-object v2, v1

    .line 638
    move-object v1, v5

    .line 639
    move-object v5, v6

    .line 640
    move-object v6, v8

    .line 641
    move-object v8, v3

    .line 642
    move-object v3, v6

    .line 643
    move-object v6, v10

    .line 644
    const/16 v18, 0x4

    .line 645
    .line 646
    const/16 v26, 0x0

    .line 647
    .line 648
    invoke-static/range {v1 .. v7}, Lׅ/s;->n(Landroid/content/Context;Lׅ/eh1;Landroid/database/CharArrayBuffer;Lׅ/q;Lׅ/wg;Lׅ/n;Ljava/lang/CharSequence;)I

    .line 649
    .line 650
    .line 651
    move-result v1

    .line 652
    move-object v2, v4

    .line 653
    move-object v3, v5

    .line 654
    if-eqz v1, :cond_1d

    .line 655
    .line 656
    move v7, v1

    .line 657
    goto :goto_16

    .line 658
    :cond_1d
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v1

    .line 662
    iput-object v1, v2, Lׅ/q;->p:Ljava/lang/String;

    .line 663
    .line 664
    goto :goto_14

    .line 665
    :cond_1e
    move-object v8, v3

    .line 666
    const/16 v18, 0x4

    .line 667
    .line 668
    const/16 v26, 0x0

    .line 669
    .line 670
    move-object v3, v2

    .line 671
    move-object v2, v4

    .line 672
    :goto_14
    const/4 v7, 0x0

    .line 673
    goto :goto_16

    .line 674
    :goto_15
    move v7, v5

    .line 675
    :goto_16
    const/4 v1, 0x3

    .line 676
    if-eqz v7, :cond_1f

    .line 677
    .line 678
    if-eq v7, v1, :cond_1f

    .line 679
    .line 680
    return v7

    .line 681
    :cond_1f
    iget-object v4, v2, Lׅ/q;->H:Lׅ/qg1;

    .line 682
    .line 683
    instance-of v5, v4, Lׅ/xg1;

    .line 684
    .line 685
    if-eqz v5, :cond_20

    .line 686
    .line 687
    if-eq v7, v1, :cond_20

    .line 688
    .line 689
    if-nez v25, :cond_20

    .line 690
    .line 691
    check-cast v4, Lׅ/xg1;

    .line 692
    .line 693
    invoke-interface {v4}, Lׅ/xg1;->u0()Z

    .line 694
    .line 695
    .line 696
    move-result v1

    .line 697
    if-eqz v1, :cond_20

    .line 698
    .line 699
    return v26

    .line 700
    :cond_20
    iget-object v1, v0, Lׅ/s;->А:Ljava/lang/Object;

    .line 701
    .line 702
    check-cast v1, Lׅ/mg1;

    .line 703
    .line 704
    invoke-virtual {v1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 705
    .line 706
    .line 707
    move-result-object v1

    .line 708
    iput-object v1, v2, Lׅ/q;->H:Lׅ/qg1;

    .line 709
    .line 710
    iput-object v14, v2, Lׅ/q;->P:Ljava/lang/String;

    .line 711
    .line 712
    goto :goto_17

    .line 713
    :cond_21
    move-object v3, v2

    .line 714
    move-object v2, v4

    .line 715
    move-object/from16 v23, v5

    .line 716
    .line 717
    move-object v11, v10

    .line 718
    move/from16 v27, v15

    .line 719
    .line 720
    move-object/from16 v8, v24

    .line 721
    .line 722
    const/4 v15, 0x1

    .line 723
    const/16 v24, 0x2

    .line 724
    .line 725
    const/16 v26, 0x0

    .line 726
    .line 727
    const/4 v7, 0x0

    .line 728
    :goto_17
    if-eqz v23, :cond_34

    .line 729
    .line 730
    and-int/lit8 v1, v16, 0x2

    .line 731
    .line 732
    if-eqz v1, :cond_22

    .line 733
    .line 734
    const/4 v14, 0x1

    .line 735
    goto :goto_18

    .line 736
    :cond_22
    const/4 v14, 0x0

    .line 737
    :goto_18
    iget-object v1, v2, Lׅ/q;->H:Lׅ/qg1;

    .line 738
    .line 739
    check-cast v1, Lׅ/tf1;

    .line 740
    .line 741
    iget-object v5, v2, Lׅ/q;->р:Ljava/lang/String;

    .line 742
    .line 743
    iget-object v6, v2, Lׅ/q;->Р:Ljava/lang/String;

    .line 744
    .line 745
    iget-object v7, v2, Lׅ/q;->P:Ljava/lang/String;

    .line 746
    .line 747
    move-object v1, v8

    .line 748
    move-object v10, v11

    .line 749
    move-object/from16 v8, v23

    .line 750
    .line 751
    move/from16 v9, v27

    .line 752
    .line 753
    const/4 v4, 0x0

    .line 754
    const/4 v11, 0x4

    .line 755
    invoke-static/range {v5 .. v10}, Lׅ/u31;->Х(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 756
    .line 757
    .line 758
    move-result-object v10

    .line 759
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 760
    .line 761
    .line 762
    move-result v5

    .line 763
    if-eqz v5, :cond_23

    .line 764
    .line 765
    :goto_19
    const/4 v4, 0x3

    .line 766
    goto/16 :goto_1e

    .line 767
    .line 768
    :cond_23
    const-string v5, "selected_aa"

    .line 769
    .line 770
    invoke-static {v1, v5, v10, v13}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 771
    .line 772
    .line 773
    move-result-object v5

    .line 774
    if-nez v5, :cond_24

    .line 775
    .line 776
    goto :goto_19

    .line 777
    :cond_24
    iget-object v6, v5, Landroid/database/CharArrayBuffer;->data:[C

    .line 778
    .line 779
    iget v7, v5, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 780
    .line 781
    invoke-static {v6, v4, v7}, Lcom/auris/audioplayer/jni/NativeUtils;->native_file_size_ar([CII)J

    .line 782
    .line 783
    .line 784
    move-result-wide v6

    .line 785
    cmp-long v16, v6, v20

    .line 786
    .line 787
    if-gez v16, :cond_25

    .line 788
    .line 789
    goto :goto_1a

    .line 790
    :cond_25
    if-nez v16, :cond_26

    .line 791
    .line 792
    sget-object v1, Lׅ/xg;->B:Landroid/graphics/Bitmap;

    .line 793
    .line 794
    iput-object v1, v2, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 795
    .line 796
    invoke-static {v5}, Lׅ/uh;->Х(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v1

    .line 800
    iput-object v1, v2, Lׅ/q;->о:Ljava/lang/String;

    .line 801
    .line 802
    const/4 v4, 0x2

    .line 803
    goto/16 :goto_1e

    .line 804
    .line 805
    :cond_26
    invoke-static {v2, v5, v3, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/n;)I

    .line 806
    .line 807
    .line 808
    move-result v5

    .line 809
    if-eq v5, v15, :cond_31

    .line 810
    .line 811
    if-ne v5, v11, :cond_27

    .line 812
    .line 813
    goto/16 :goto_1d

    .line 814
    .line 815
    :cond_27
    :goto_1a
    if-eqz v19, :cond_29

    .line 816
    .line 817
    invoke-interface {v12, v2, v8}, Lׅ/n;->В(Lׅ/q;Ljava/lang/String;)Z

    .line 818
    .line 819
    .line 820
    move-result v5

    .line 821
    if-eqz v5, :cond_28

    .line 822
    .line 823
    iput-object v8, v2, Lׅ/q;->о:Ljava/lang/String;

    .line 824
    .line 825
    const/4 v4, 0x4

    .line 826
    goto/16 :goto_1e

    .line 827
    .line 828
    :cond_28
    invoke-virtual {v0, v8, v9, v3}, Lׅ/s;->о(Ljava/lang/String;ILׅ/wg;)Landroid/graphics/Bitmap;

    .line 829
    .line 830
    .line 831
    move-result-object v5

    .line 832
    if-eqz v5, :cond_29

    .line 833
    .line 834
    invoke-virtual {v5, v4}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 835
    .line 836
    .line 837
    iput-object v5, v2, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 838
    .line 839
    iput-object v8, v2, Lׅ/q;->о:Ljava/lang/String;

    .line 840
    .line 841
    const/4 v4, 0x1

    .line 842
    goto/16 :goto_1e

    .line 843
    .line 844
    :cond_29
    const-string v5, "album_art"

    .line 845
    .line 846
    invoke-static {v1, v5, v10, v13}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 847
    .line 848
    .line 849
    move-result-object v8

    .line 850
    if-eqz v8, :cond_2f

    .line 851
    .line 852
    sget-object v1, Lׅ/b40;->z:Lׅ/xu1;

    .line 853
    .line 854
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 855
    .line 856
    if-eqz v1, :cond_2d

    .line 857
    .line 858
    invoke-static {v2, v8, v3, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/n;)I

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    if-eq v1, v15, :cond_2c

    .line 863
    .line 864
    if-ne v1, v11, :cond_2a

    .line 865
    .line 866
    goto :goto_1b

    .line 867
    :cond_2a
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 868
    .line 869
    check-cast v1, Landroid/content/Context;

    .line 870
    .line 871
    iget-object v5, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 872
    .line 873
    check-cast v5, Lׅ/sl1;

    .line 874
    .line 875
    iget-object v6, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 876
    .line 877
    check-cast v6, Lׅ/h12;

    .line 878
    .line 879
    iget-object v7, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 880
    .line 881
    check-cast v7, Lׅ/n;

    .line 882
    .line 883
    move-object v4, v5

    .line 884
    move-object v5, v6

    .line 885
    move-object/from16 v6, v22

    .line 886
    .line 887
    const/16 v26, 0x0

    .line 888
    .line 889
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/wg;Lׅ/sl1;Lׅ/h12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 890
    .line 891
    .line 892
    move-result v4

    .line 893
    if-eq v4, v15, :cond_32

    .line 894
    .line 895
    if-ne v4, v11, :cond_2b

    .line 896
    .line 897
    goto :goto_1e

    .line 898
    :cond_2b
    move-object/from16 v2, p2

    .line 899
    .line 900
    goto :goto_1c

    .line 901
    :cond_2c
    :goto_1b
    move v4, v1

    .line 902
    goto :goto_1e

    .line 903
    :cond_2d
    move-object/from16 v6, v22

    .line 904
    .line 905
    const/16 v26, 0x0

    .line 906
    .line 907
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 908
    .line 909
    check-cast v1, Landroid/content/Context;

    .line 910
    .line 911
    iget-object v2, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 912
    .line 913
    move-object v4, v2

    .line 914
    check-cast v4, Lׅ/sl1;

    .line 915
    .line 916
    iget-object v2, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 917
    .line 918
    move-object v5, v2

    .line 919
    check-cast v5, Lׅ/h12;

    .line 920
    .line 921
    iget-object v2, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 922
    .line 923
    move-object v7, v2

    .line 924
    check-cast v7, Lׅ/n;

    .line 925
    .line 926
    move-object/from16 v3, p1

    .line 927
    .line 928
    move-object/from16 v2, p2

    .line 929
    .line 930
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/wg;Lׅ/sl1;Lׅ/h12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 931
    .line 932
    .line 933
    move-result v4

    .line 934
    if-eq v4, v15, :cond_32

    .line 935
    .line 936
    if-ne v4, v11, :cond_2e

    .line 937
    .line 938
    goto :goto_1e

    .line 939
    :cond_2e
    invoke-static {v2, v8, v3, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/wg;Lׅ/n;)I

    .line 940
    .line 941
    .line 942
    move-result v4

    .line 943
    if-eq v4, v15, :cond_32

    .line 944
    .line 945
    if-ne v4, v11, :cond_30

    .line 946
    .line 947
    goto :goto_1e

    .line 948
    :cond_2f
    move-object/from16 v6, v22

    .line 949
    .line 950
    const/16 v26, 0x0

    .line 951
    .line 952
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 953
    .line 954
    check-cast v1, Landroid/content/Context;

    .line 955
    .line 956
    iget-object v4, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 957
    .line 958
    check-cast v4, Lׅ/sl1;

    .line 959
    .line 960
    iget-object v5, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 961
    .line 962
    check-cast v5, Lׅ/h12;

    .line 963
    .line 964
    iget-object v7, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 965
    .line 966
    check-cast v7, Lׅ/n;

    .line 967
    .line 968
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/wg;Lׅ/sl1;Lׅ/h12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 969
    .line 970
    .line 971
    move-result v4

    .line 972
    if-eq v4, v15, :cond_32

    .line 973
    .line 974
    if-ne v4, v11, :cond_30

    .line 975
    .line 976
    goto :goto_1e

    .line 977
    :cond_30
    :goto_1c
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v1

    .line 981
    iput-object v1, v2, Lׅ/q;->p:Ljava/lang/String;

    .line 982
    .line 983
    const/4 v4, 0x0

    .line 984
    goto :goto_1e

    .line 985
    :cond_31
    :goto_1d
    move v4, v5

    .line 986
    :cond_32
    :goto_1e
    if-nez v4, :cond_33

    .line 987
    .line 988
    if-eqz v14, :cond_33

    .line 989
    .line 990
    goto/16 :goto_2

    .line 991
    .line 992
    :goto_1f
    return v17

    .line 993
    :cond_33
    return v4

    .line 994
    :cond_34
    return v7
.end method

.method public h(JZ)J
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v5, v0

    .line 4
    check-cast v5, [Ljava/lang/String;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    aput-object p1, v5, v0

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lׅ/vr;

    .line 16
    .line 17
    iget-object p2, p1, Lׅ/vr;->K:Landroid/database/sqlite/SQLiteCursor;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {p2, v5}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p2, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {p2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p1, Lׅ/vr;->K:Landroid/database/sqlite/SQLiteCursor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :goto_0
    const-string v0, "DSPIPresetState"

    .line 48
    .line 49
    const-string v2, ""

    .line 50
    .line 51
    invoke-static {v0, v2, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_1
    move-object p2, v1

    .line 55
    :goto_2
    if-nez p2, :cond_2

    .line 56
    .line 57
    iget-object p2, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const-string v0, "__RestProvider"

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    const-string v0, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 72
    .line 73
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    move-object v1, p2

    .line 77
    check-cast v1, Lcom/auris/audioplayer/rest/RestProvider;

    .line 78
    .line 79
    iget-object p2, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p2, Lׅ/mg1;

    .line 82
    .line 83
    invoke-virtual {p2}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    const-string v0, "with_files"

    .line 96
    .line 97
    const-string v2, "1"

    .line 98
    .line 99
    invoke-virtual {p2, v0, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    const-string v6, "1 LIMIT 100"

    .line 108
    .line 109
    const/4 v7, 0x0

    .line 110
    sget-object v3, Lׅ/l10;->X:[Ljava/lang/String;

    .line 111
    .line 112
    const-string v4, "eq_preset_songs.file_id=?"

    .line 113
    .line 114
    invoke-virtual/range {v1 .. v7}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    instance-of v0, p2, Landroid/database/sqlite/SQLiteCursor;

    .line 119
    .line 120
    if-eqz v0, :cond_2

    .line 121
    .line 122
    move-object v0, p2

    .line 123
    check-cast v0, Landroid/database/sqlite/SQLiteCursor;

    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_2

    .line 130
    .line 131
    iget-object v1, p1, Lׅ/vr;->K:Landroid/database/sqlite/SQLiteCursor;

    .line 132
    .line 133
    if-eq v1, p2, :cond_2

    .line 134
    .line 135
    invoke-static {v1}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 136
    .line 137
    .line 138
    iput-object v0, p1, Lׅ/vr;->K:Landroid/database/sqlite/SQLiteCursor;

    .line 139
    .line 140
    :cond_2
    if-eqz p2, :cond_3

    .line 141
    .line 142
    invoke-static {p2, p3}, Lׅ/qq0;->O(Landroid/database/Cursor;Z)J

    .line 143
    .line 144
    .line 145
    move-result-wide v0

    .line 146
    goto :goto_3

    .line 147
    :cond_3
    const-wide/16 v0, 0x0

    .line 148
    .line 149
    :goto_3
    iget-object p1, p1, Lׅ/vr;->K:Landroid/database/sqlite/SQLiteCursor;

    .line 150
    .line 151
    if-eqz p2, :cond_4

    .line 152
    .line 153
    if-ne p2, p1, :cond_4

    .line 154
    .line 155
    invoke-interface {p2}, Landroid/database/Cursor;->deactivate()V

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_4
    invoke-static {p2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 160
    .line 161
    .line 162
    :goto_4
    return-wide v0
.end method

.method public i()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/tr;

    .line 4
    .line 5
    iget v2, v0, Lׅ/tr;->А:I

    .line 6
    .line 7
    const/16 v3, 0x14

    .line 8
    .line 9
    if-eq v2, v3, :cond_0

    .line 10
    .line 11
    const/16 v3, 0xa

    .line 12
    .line 13
    if-ne v2, v3, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-wide v2, v0, Lׅ/tr;->В:J

    .line 16
    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    cmp-long v6, v2, v4

    .line 20
    .line 21
    if-eqz v6, :cond_1

    .line 22
    .line 23
    new-instance v10, Landroid/content/ContentValues;

    .line 24
    .line 25
    invoke-direct {v10}, Landroid/content/ContentValues;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "eq_presets.data_blob"

    .line 29
    .line 30
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v10, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v7, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 38
    .line 39
    iget-object v2, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lׅ/mg1;

    .line 42
    .line 43
    invoke-virtual {v2}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    iget-wide v2, v0, Lׅ/tr;->В:J

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    new-array v9, v0, [J

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    aput-wide v2, v9, v0

    .line 58
    .line 59
    const/4 v11, 0x0

    .line 60
    const/16 v12, 0x10

    .line 61
    .line 62
    invoke-direct/range {v7 .. v12}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lׅ/w81;

    .line 66
    .line 67
    new-instance v2, Lׅ/k10;

    .line 68
    .line 69
    const/4 v3, 0x7

    .line 70
    invoke-direct {v2, v3, v4, v5}, Lׅ/k10;-><init>(IJ)V

    .line 71
    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    const v4, 0x7f0d00ff

    .line 75
    .line 76
    .line 77
    invoke-direct {v0, v4, v2, v3}, Lׅ/w81;-><init>(ILׅ/yw0;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, v7, Lcom/auris/audioplayer/rest/library/UriAndIds;->K:Lׅ/g12;

    .line 81
    .line 82
    iget-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lcom/auris/widget/MsgBus;

    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    const/4 v4, 0x0

    .line 88
    const v2, 0x7f0d006d

    .line 89
    .line 90
    .line 91
    move-object v1, p0

    .line 92
    move-object v5, v7

    .line 93
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method

.method public j()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/sr;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/vr;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lׅ/tr;

    .line 12
    .line 13
    iget-wide v3, v2, Lׅ/tr;->В:J

    .line 14
    .line 15
    const-wide/16 v5, 0x0

    .line 16
    .line 17
    cmp-long v7, v3, v5

    .line 18
    .line 19
    if-nez v7, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v3, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, Lׅ/x8;

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 28
    .line 29
    .line 30
    iget-wide v3, v2, Lׅ/tr;->В:J

    .line 31
    .line 32
    iget-wide v5, v1, Lׅ/vr;->Х:J

    .line 33
    .line 34
    cmp-long v7, v3, v5

    .line 35
    .line 36
    if-nez v7, :cond_1

    .line 37
    .line 38
    iget v5, v0, Lׅ/sr;->B:I

    .line 39
    .line 40
    iget v6, v1, Lׅ/vr;->X:I

    .line 41
    .line 42
    if-ne v5, v6, :cond_1

    .line 43
    .line 44
    :goto_0
    return-void

    .line 45
    :cond_1
    iget-object v5, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v5, Lׅ/qr;

    .line 48
    .line 49
    iget-object v6, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v6, Lׅ/u21;

    .line 52
    .line 53
    iget-object v6, v6, Lׅ/u21;->P:Lׅ/or;

    .line 54
    .line 55
    invoke-virtual {v5, v6}, Lׅ/qr;->Х(Lׅ/pr;)Lׅ/v81;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const/16 v6, 0x20

    .line 60
    .line 61
    ushr-long v6, v3, v6

    .line 62
    .line 63
    long-to-int v7, v6

    .line 64
    long-to-int v4, v3

    .line 65
    iget-object v3, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v3, Lcom/auris/widget/MsgBus;

    .line 68
    .line 69
    const v6, 0x7f0d0468

    .line 70
    .line 71
    .line 72
    invoke-interface {v3, v6, v7, v4, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget v0, v0, Lׅ/sr;->B:I

    .line 76
    .line 77
    iput v0, v1, Lׅ/vr;->X:I

    .line 78
    .line 79
    iget-wide v2, v2, Lׅ/tr;->В:J

    .line 80
    .line 81
    iput-wide v2, v1, Lׅ/vr;->Х:J

    .line 82
    .line 83
    iput-object v5, v1, Lׅ/vr;->х:Ljava/lang/Object;

    .line 84
    .line 85
    return-void
.end method

.method public k()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/u21;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/sr;

    .line 8
    .line 9
    iget v2, v1, Lׅ/sr;->В:I

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lׅ/vr;

    .line 14
    .line 15
    iget v4, v3, Lׅ/vr;->x:I

    .line 16
    .line 17
    if-ne v2, v4, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p0}, Lׅ/s;->Х()V

    .line 21
    .line 22
    .line 23
    iget-boolean v2, v0, Lׅ/u21;->р:Z

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-boolean v2, v0, Lׅ/u21;->О:Z

    .line 29
    .line 30
    sget-object v4, Lׅ/rr;->Н:Lׅ/qi0;

    .line 31
    .line 32
    invoke-virtual {v4, v2}, Lׅ/ih;->у(Z)V

    .line 33
    .line 34
    .line 35
    iget-boolean v2, v0, Lׅ/u21;->p:Z

    .line 36
    .line 37
    sget-object v4, Lׅ/rr;->H:Lׅ/qi0;

    .line 38
    .line 39
    invoke-virtual {v4, v2}, Lׅ/ih;->у(Z)V

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-virtual {v0}, Lׅ/u21;->g()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    sget-object v4, Lׅ/rr;->р:Lׅ/qi0;

    .line 47
    .line 48
    invoke-virtual {v4, v2}, Lׅ/ih;->у(Z)V

    .line 49
    .line 50
    .line 51
    iget-wide v4, v3, Lׅ/vr;->y:J

    .line 52
    .line 53
    sget-object v2, Lׅ/rr;->P:Lׅ/ui0;

    .line 54
    .line 55
    invoke-virtual {v2, v4, v5}, Lׅ/zn0;->у(J)V

    .line 56
    .line 57
    .line 58
    iget-boolean v2, v1, Lׅ/sr;->А:Z

    .line 59
    .line 60
    sget-object v4, Lׅ/rr;->о:Lׅ/qi0;

    .line 61
    .line 62
    invoke-virtual {v4, v2}, Lׅ/ih;->у(Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/u21;->H()F

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    sget-object v4, Lׅ/rr;->p:Lׅ/ri0;

    .line 70
    .line 71
    invoke-virtual {v4, v2}, Lׅ/t50;->у(F)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lׅ/u21;->h()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    sget-object v4, Lׅ/rr;->O:Lׅ/qi0;

    .line 79
    .line 80
    invoke-virtual {v4, v2}, Lׅ/ih;->у(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/u21;->A()F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    sget-object v2, Lׅ/rr;->О:Lׅ/ri0;

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Lׅ/t50;->у(F)V

    .line 90
    .line 91
    .line 92
    sget-object v0, Lׅ/rr;->K:Lׅ/rr;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    invoke-virtual {v0, v2}, Lׅ/y40;->С(Z)V

    .line 96
    .line 97
    .line 98
    iget v0, v1, Lׅ/sr;->В:I

    .line 99
    .line 100
    iput v0, v3, Lׅ/vr;->x:I

    .line 101
    .line 102
    return-void
.end method

.method public m(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    check-cast v3, Lׅ/w20;

    .line 19
    .line 20
    iput-boolean p1, v3, Lׅ/w20;->A:Z

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public o(ZZJILjava/lang/String;JZZ)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p5

    .line 4
    .line 5
    move-object/from16 v7, p6

    .line 6
    .line 7
    move-wide/from16 v8, p7

    .line 8
    .line 9
    iget-object v2, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lׅ/u21;

    .line 12
    .line 13
    invoke-virtual {v2}, Lׅ/u21;->c()V

    .line 14
    .line 15
    .line 16
    const/4 v11, 0x0

    .line 17
    const-wide/16 v12, 0x0

    .line 18
    .line 19
    cmp-long v14, v8, v12

    .line 20
    .line 21
    if-eqz v14, :cond_1

    .line 22
    .line 23
    iget-object v2, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v2, Lׅ/vr;

    .line 26
    .line 27
    iget-wide v3, v2, Lׅ/vr;->A:J

    .line 28
    .line 29
    cmp-long v5, v3, v8

    .line 30
    .line 31
    if-nez v5, :cond_0

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    :cond_0
    iput-wide v8, v2, Lׅ/vr;->A:J

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v2, 0x0

    .line 40
    :goto_0
    const/16 v3, 0xff

    .line 41
    .line 42
    if-eq v0, v3, :cond_3

    .line 43
    .line 44
    invoke-static {v0}, Lׅ/su0;->H(I)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    iget-object v3, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v3, Lׅ/vr;

    .line 55
    .line 56
    iget v4, v3, Lׅ/vr;->у:I

    .line 57
    .line 58
    if-ne v0, v4, :cond_2

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/vr;->К:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    :cond_2
    iget-object v3, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v3, Lׅ/vr;

    .line 71
    .line 72
    iput v0, v3, Lׅ/vr;->у:I

    .line 73
    .line 74
    iput-object v7, v3, Lׅ/vr;->К:Ljava/lang/String;

    .line 75
    .line 76
    const/4 v15, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    const/4 v15, 0x0

    .line 79
    :goto_1
    iget-object v3, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 80
    .line 81
    monitor-enter v3

    .line 82
    :try_start_0
    iget-object v4, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v4, Lׅ/u21;

    .line 85
    .line 86
    iget-object v4, v4, Lׅ/u21;->P:Lׅ/or;

    .line 87
    .line 88
    invoke-virtual {v4}, Lׅ/pr;->К()Z

    .line 89
    .line 90
    .line 91
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_c

    .line 92
    monitor-exit v3

    .line 93
    if-eqz p9, :cond_6

    .line 94
    .line 95
    iget-object v3, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v3, Lׅ/vr;

    .line 98
    .line 99
    cmp-long v5, p3, v12

    .line 100
    .line 101
    if-nez v5, :cond_5

    .line 102
    .line 103
    if-eqz v4, :cond_4

    .line 104
    .line 105
    iget-wide v5, v3, Lׅ/vr;->B:J

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    iget-wide v5, v3, Lׅ/vr;->А:J

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_5
    move-wide/from16 v5, p3

    .line 112
    .line 113
    :goto_2
    iput-wide v5, v3, Lׅ/vr;->y:J

    .line 114
    .line 115
    :cond_6
    cmp-long v3, p3, v12

    .line 116
    .line 117
    if-eqz v3, :cond_a

    .line 118
    .line 119
    if-nez p1, :cond_8

    .line 120
    .line 121
    if-eqz v2, :cond_7

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_7
    const/4 v2, 0x0

    .line 125
    :goto_3
    move/from16 v3, p2

    .line 126
    .line 127
    move/from16 v6, p10

    .line 128
    .line 129
    move v10, v4

    .line 130
    move-wide/from16 v4, p3

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    :goto_4
    const/4 v2, 0x1

    .line 134
    goto :goto_3

    .line 135
    :goto_5
    :try_start_1
    invoke-virtual/range {v1 .. v6}, Lׅ/s;->С(ZZJZ)Z

    .line 136
    .line 137
    .line 138
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 139
    if-eqz v2, :cond_9

    .line 140
    .line 141
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v0, Lׅ/u21;

    .line 144
    .line 145
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 146
    .line 147
    .line 148
    if-eqz v15, :cond_1c

    .line 149
    .line 150
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 151
    .line 152
    monitor-enter v2

    .line 153
    :try_start_2
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Lׅ/tr;

    .line 156
    .line 157
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 158
    .line 159
    monitor-exit v2

    .line 160
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 161
    .line 162
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v3, Landroid/content/Context;

    .line 165
    .line 166
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v4, Lׅ/vr;

    .line 169
    .line 170
    iget v5, v4, Lׅ/vr;->у:I

    .line 171
    .line 172
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :catchall_0
    move-exception v0

    .line 179
    monitor-exit v2

    .line 180
    throw v0

    .line 181
    :cond_9
    if-nez p1, :cond_b

    .line 182
    .line 183
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v0, Lׅ/u21;

    .line 186
    .line 187
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 188
    .line 189
    .line 190
    if-eqz v15, :cond_1c

    .line 191
    .line 192
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 193
    .line 194
    monitor-enter v2

    .line 195
    :try_start_3
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v0, Lׅ/tr;

    .line 198
    .line 199
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 200
    .line 201
    monitor-exit v2

    .line 202
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 203
    .line 204
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v3, Landroid/content/Context;

    .line 207
    .line 208
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v4, Lׅ/vr;

    .line 211
    .line 212
    iget v5, v4, Lׅ/vr;->у:I

    .line 213
    .line 214
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :catchall_1
    move-exception v0

    .line 221
    monitor-exit v2

    .line 222
    throw v0

    .line 223
    :catchall_2
    move-exception v0

    .line 224
    goto/16 :goto_a

    .line 225
    .line 226
    :cond_a
    move v10, v4

    .line 227
    :cond_b
    :try_start_4
    iget-object v2, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 228
    .line 229
    check-cast v2, Lׅ/vr;

    .line 230
    .line 231
    iget-wide v2, v2, Lׅ/vr;->y:J

    .line 232
    .line 233
    cmp-long v4, v2, v12

    .line 234
    .line 235
    if-eqz v4, :cond_c

    .line 236
    .line 237
    const/16 v16, 0x1

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_c
    const/16 v16, 0x0

    .line 241
    .line 242
    :goto_6
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v2, Lׅ/tr;

    .line 245
    .line 246
    iget-wide v2, v2, Lׅ/tr;->В:J

    .line 247
    .line 248
    cmp-long v4, v2, v12

    .line 249
    .line 250
    if-eqz v4, :cond_d

    .line 251
    .line 252
    const/16 v17, 0x1

    .line 253
    .line 254
    goto :goto_7

    .line 255
    :cond_d
    const/16 v17, 0x0

    .line 256
    .line 257
    :goto_7
    if-eqz v14, :cond_f

    .line 258
    .line 259
    const-wide/16 v2, -0x3

    .line 260
    .line 261
    cmp-long v4, v8, v2

    .line 262
    .line 263
    if-eqz v4, :cond_f

    .line 264
    .line 265
    if-eqz v17, :cond_e

    .line 266
    .line 267
    if-eqz p1, :cond_f

    .line 268
    .line 269
    if-nez v16, :cond_f

    .line 270
    .line 271
    :cond_e
    invoke-virtual {v1, v8, v9, v10}, Lׅ/s;->h(JZ)J

    .line 272
    .line 273
    .line 274
    move-result-wide v4

    .line 275
    cmp-long v2, v4, v12

    .line 276
    .line 277
    if-eqz v2, :cond_f

    .line 278
    .line 279
    const/4 v2, 0x1

    .line 280
    move/from16 v3, p2

    .line 281
    .line 282
    move/from16 v6, p10

    .line 283
    .line 284
    invoke-virtual/range {v1 .. v6}, Lׅ/s;->С(ZZJZ)Z

    .line 285
    .line 286
    .line 287
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 288
    if-eqz v2, :cond_f

    .line 289
    .line 290
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v0, Lׅ/u21;

    .line 293
    .line 294
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 295
    .line 296
    .line 297
    if-eqz v15, :cond_1c

    .line 298
    .line 299
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 300
    .line 301
    monitor-enter v2

    .line 302
    :try_start_5
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v0, Lׅ/tr;

    .line 305
    .line 306
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 307
    .line 308
    monitor-exit v2

    .line 309
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 310
    .line 311
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v3, Landroid/content/Context;

    .line 314
    .line 315
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v4, Lׅ/vr;

    .line 318
    .line 319
    iget v5, v4, Lׅ/vr;->у:I

    .line 320
    .line 321
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    return-void

    .line 327
    :catchall_3
    move-exception v0

    .line 328
    monitor-exit v2

    .line 329
    throw v0

    .line 330
    :cond_f
    if-nez v15, :cond_11

    .line 331
    .line 332
    if-eqz v17, :cond_11

    .line 333
    .line 334
    if-eqz p1, :cond_10

    .line 335
    .line 336
    if-eqz v16, :cond_11

    .line 337
    .line 338
    :cond_10
    :try_start_6
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v2, Lׅ/tr;

    .line 341
    .line 342
    iget-object v2, v2, Lׅ/tr;->Х:Lׅ/ur;

    .line 343
    .line 344
    sget-object v3, Lׅ/ur;->A:Lׅ/ur;

    .line 345
    .line 346
    if-eq v2, v3, :cond_12

    .line 347
    .line 348
    :cond_11
    iget-object v2, v1, Lׅ/s;->H:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v2, Lׅ/l10;

    .line 351
    .line 352
    invoke-virtual {v2, v7, v0, v10}, Lׅ/l10;->y(Ljava/lang/String;IZ)J

    .line 353
    .line 354
    .line 355
    move-result-wide v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 356
    cmp-long v0, v2, v12

    .line 357
    .line 358
    if-eqz v0, :cond_12

    .line 359
    .line 360
    move/from16 p4, p1

    .line 361
    .line 362
    move/from16 p5, p2

    .line 363
    .line 364
    move/from16 p8, p10

    .line 365
    .line 366
    move-object/from16 p3, v1

    .line 367
    .line 368
    move-wide/from16 p6, v2

    .line 369
    .line 370
    :try_start_7
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 371
    .line 372
    .line 373
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 374
    if-eqz v0, :cond_12

    .line 375
    .line 376
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 377
    .line 378
    check-cast v0, Lׅ/u21;

    .line 379
    .line 380
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 381
    .line 382
    .line 383
    if-eqz v15, :cond_1c

    .line 384
    .line 385
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 386
    .line 387
    monitor-enter v2

    .line 388
    :try_start_8
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 389
    .line 390
    check-cast v0, Lׅ/tr;

    .line 391
    .line 392
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 393
    .line 394
    monitor-exit v2

    .line 395
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 396
    .line 397
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 398
    .line 399
    check-cast v3, Landroid/content/Context;

    .line 400
    .line 401
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v4, Lׅ/vr;

    .line 404
    .line 405
    iget v5, v4, Lׅ/vr;->у:I

    .line 406
    .line 407
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    return-void

    .line 413
    :catchall_4
    move-exception v0

    .line 414
    monitor-exit v2

    .line 415
    throw v0

    .line 416
    :catchall_5
    move-exception v0

    .line 417
    move-object/from16 v1, p3

    .line 418
    .line 419
    goto/16 :goto_a

    .line 420
    .line 421
    :cond_12
    if-eqz v17, :cond_15

    .line 422
    .line 423
    :try_start_9
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v0, Lׅ/tr;

    .line 426
    .line 427
    iget-object v2, v0, Lׅ/tr;->Х:Lׅ/ur;

    .line 428
    .line 429
    sget-object v3, Lׅ/ur;->X:Lׅ/ur;

    .line 430
    .line 431
    if-eq v2, v3, :cond_15

    .line 432
    .line 433
    if-nez p1, :cond_13

    .line 434
    .line 435
    if-eqz p2, :cond_14

    .line 436
    .line 437
    :cond_13
    iget-wide v2, v0, Lׅ/tr;->В:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 438
    .line 439
    move/from16 p4, p1

    .line 440
    .line 441
    move/from16 p5, p2

    .line 442
    .line 443
    move/from16 p8, p10

    .line 444
    .line 445
    move-object/from16 p3, v1

    .line 446
    .line 447
    move-wide/from16 p6, v2

    .line 448
    .line 449
    :try_start_a
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 450
    .line 451
    .line 452
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 453
    move-object/from16 v1, p3

    .line 454
    .line 455
    if-eqz v0, :cond_14

    .line 456
    .line 457
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v0, Lׅ/u21;

    .line 460
    .line 461
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 462
    .line 463
    .line 464
    if-eqz v15, :cond_1c

    .line 465
    .line 466
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 467
    .line 468
    monitor-enter v2

    .line 469
    :try_start_b
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 470
    .line 471
    check-cast v0, Lׅ/tr;

    .line 472
    .line 473
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 474
    .line 475
    monitor-exit v2

    .line 476
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 477
    .line 478
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 479
    .line 480
    check-cast v3, Landroid/content/Context;

    .line 481
    .line 482
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 483
    .line 484
    check-cast v4, Lׅ/vr;

    .line 485
    .line 486
    iget v5, v4, Lׅ/vr;->у:I

    .line 487
    .line 488
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 489
    .line 490
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    return-void

    .line 494
    :catchall_6
    move-exception v0

    .line 495
    monitor-exit v2

    .line 496
    throw v0

    .line 497
    :cond_14
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 498
    .line 499
    check-cast v0, Lׅ/u21;

    .line 500
    .line 501
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 502
    .line 503
    .line 504
    if-eqz v15, :cond_1c

    .line 505
    .line 506
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 507
    .line 508
    monitor-enter v2

    .line 509
    :try_start_c
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 510
    .line 511
    check-cast v0, Lׅ/tr;

    .line 512
    .line 513
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 514
    .line 515
    monitor-exit v2

    .line 516
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 517
    .line 518
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 519
    .line 520
    check-cast v3, Landroid/content/Context;

    .line 521
    .line 522
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 523
    .line 524
    check-cast v4, Lׅ/vr;

    .line 525
    .line 526
    iget v5, v4, Lׅ/vr;->у:I

    .line 527
    .line 528
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 529
    .line 530
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    return-void

    .line 534
    :catchall_7
    move-exception v0

    .line 535
    monitor-exit v2

    .line 536
    throw v0

    .line 537
    :cond_15
    :try_start_d
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 538
    .line 539
    monitor-enter v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 540
    :try_start_e
    invoke-virtual {v1}, Lׅ/s;->р()J

    .line 541
    .line 542
    .line 543
    move-result-wide v3

    .line 544
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 545
    .line 546
    check-cast v0, Lׅ/vr;

    .line 547
    .line 548
    iget-wide v5, v0, Lׅ/vr;->y:J
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 549
    .line 550
    cmp-long v0, v5, v12

    .line 551
    .line 552
    if-eqz v0, :cond_16

    .line 553
    .line 554
    move-wide v3, v5

    .line 555
    :cond_16
    cmp-long v0, v3, v12

    .line 556
    .line 557
    if-eqz v0, :cond_17

    .line 558
    .line 559
    move/from16 p4, p1

    .line 560
    .line 561
    move/from16 p5, p2

    .line 562
    .line 563
    move/from16 p8, p10

    .line 564
    .line 565
    move-object/from16 p3, v1

    .line 566
    .line 567
    move-wide/from16 p6, v3

    .line 568
    .line 569
    :try_start_f
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 570
    .line 571
    .line 572
    move-result v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 573
    move-wide/from16 v5, p6

    .line 574
    .line 575
    if-eqz v0, :cond_18

    .line 576
    .line 577
    :try_start_10
    monitor-exit v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 578
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 579
    .line 580
    check-cast v0, Lׅ/u21;

    .line 581
    .line 582
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 583
    .line 584
    .line 585
    if-eqz v15, :cond_1c

    .line 586
    .line 587
    iget-object v0, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 588
    .line 589
    monitor-enter v0

    .line 590
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 591
    .line 592
    check-cast v2, Lׅ/tr;

    .line 593
    .line 594
    iget-object v2, v2, Lׅ/tr;->B:Ljava/lang/String;

    .line 595
    .line 596
    monitor-exit v0

    .line 597
    sget-object v0, Lׅ/mo;->В:Lׅ/mo;

    .line 598
    .line 599
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 600
    .line 601
    check-cast v3, Landroid/content/Context;

    .line 602
    .line 603
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 604
    .line 605
    check-cast v4, Lׅ/vr;

    .line 606
    .line 607
    iget v5, v4, Lׅ/vr;->у:I

    .line 608
    .line 609
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 610
    .line 611
    invoke-virtual {v0, v3, v5, v4, v2}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    return-void

    .line 615
    :catchall_8
    move-exception v0

    .line 616
    move-object/from16 v1, p3

    .line 617
    .line 618
    goto/16 :goto_9

    .line 619
    .line 620
    :cond_17
    move-wide v5, v3

    .line 621
    :cond_18
    :try_start_11
    invoke-virtual {v1}, Lׅ/s;->X()V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v1}, Lׅ/s;->р()J

    .line 625
    .line 626
    .line 627
    move-result-wide v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 628
    cmp-long v0, v5, v3

    .line 629
    .line 630
    if-eqz v0, :cond_19

    .line 631
    .line 632
    cmp-long v0, v3, v12

    .line 633
    .line 634
    if-eqz v0, :cond_19

    .line 635
    .line 636
    move/from16 p4, p1

    .line 637
    .line 638
    move/from16 p5, p2

    .line 639
    .line 640
    move/from16 p8, p10

    .line 641
    .line 642
    move-object/from16 p3, v1

    .line 643
    .line 644
    move-wide/from16 p6, v3

    .line 645
    .line 646
    :try_start_12
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 647
    .line 648
    .line 649
    move-result v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .line 650
    if-eqz v0, :cond_19

    .line 651
    .line 652
    :try_start_13
    monitor-exit v2
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    .line 653
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 654
    .line 655
    check-cast v0, Lׅ/u21;

    .line 656
    .line 657
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 658
    .line 659
    .line 660
    if-eqz v15, :cond_1c

    .line 661
    .line 662
    iget-object v0, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 663
    .line 664
    monitor-enter v0

    .line 665
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 666
    .line 667
    check-cast v2, Lׅ/tr;

    .line 668
    .line 669
    iget-object v2, v2, Lׅ/tr;->B:Ljava/lang/String;

    .line 670
    .line 671
    monitor-exit v0

    .line 672
    sget-object v0, Lׅ/mo;->В:Lׅ/mo;

    .line 673
    .line 674
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 675
    .line 676
    check-cast v3, Landroid/content/Context;

    .line 677
    .line 678
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 679
    .line 680
    check-cast v4, Lׅ/vr;

    .line 681
    .line 682
    iget v5, v4, Lׅ/vr;->у:I

    .line 683
    .line 684
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 685
    .line 686
    invoke-virtual {v0, v3, v5, v4, v2}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    return-void

    .line 690
    :cond_19
    :try_start_14
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 691
    .line 692
    check-cast v0, Lׅ/vr;

    .line 693
    .line 694
    const/4 v3, 0x0

    .line 695
    iput-object v3, v0, Lׅ/vr;->х:Ljava/lang/Object;

    .line 696
    .line 697
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 698
    .line 699
    check-cast v0, Lׅ/tr;

    .line 700
    .line 701
    iput v11, v0, Lׅ/tr;->х:I

    .line 702
    .line 703
    iput-object v3, v0, Lׅ/tr;->B:Ljava/lang/String;

    .line 704
    .line 705
    const/4 v3, -0x1

    .line 706
    iput v3, v0, Lׅ/tr;->А:I

    .line 707
    .line 708
    iput-wide v12, v0, Lׅ/tr;->В:J

    .line 709
    .line 710
    iput v3, v0, Lׅ/tr;->A:I

    .line 711
    .line 712
    sget-object v3, Lׅ/ur;->B:Lׅ/ur;

    .line 713
    .line 714
    iput-object v3, v0, Lׅ/tr;->Х:Lׅ/ur;

    .line 715
    .line 716
    if-nez p10, :cond_1a

    .line 717
    .line 718
    if-nez v10, :cond_1a

    .line 719
    .line 720
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 721
    .line 722
    check-cast v0, Lׅ/u21;

    .line 723
    .line 724
    iget-object v0, v0, Lׅ/u21;->P:Lׅ/or;

    .line 725
    .line 726
    invoke-virtual {v0}, Lׅ/pr;->К()Z

    .line 727
    .line 728
    .line 729
    move-result v0

    .line 730
    if-eqz v0, :cond_1b

    .line 731
    .line 732
    goto :goto_8

    .line 733
    :catchall_9
    move-exception v0

    .line 734
    goto :goto_9

    .line 735
    :cond_1a
    :goto_8
    const/4 v11, 0x1

    .line 736
    :cond_1b
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 737
    .line 738
    check-cast v0, Lׅ/u21;

    .line 739
    .line 740
    const/4 v3, 0x1

    .line 741
    invoke-virtual {v0, v11, v3}, Lׅ/u21;->F(ZZ)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    .line 742
    .line 743
    .line 744
    :try_start_15
    monitor-exit v2
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    .line 745
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 746
    .line 747
    check-cast v0, Lׅ/u21;

    .line 748
    .line 749
    invoke-virtual {v0}, Lׅ/u21;->B()V

    .line 750
    .line 751
    .line 752
    if-eqz v15, :cond_1c

    .line 753
    .line 754
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 755
    .line 756
    monitor-enter v2

    .line 757
    :try_start_16
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 758
    .line 759
    check-cast v0, Lׅ/tr;

    .line 760
    .line 761
    iget-object v0, v0, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_a

    .line 762
    .line 763
    monitor-exit v2

    .line 764
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 765
    .line 766
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 767
    .line 768
    check-cast v3, Landroid/content/Context;

    .line 769
    .line 770
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 771
    .line 772
    check-cast v4, Lׅ/vr;

    .line 773
    .line 774
    iget v5, v4, Lׅ/vr;->у:I

    .line 775
    .line 776
    iget-object v4, v4, Lׅ/vr;->К:Ljava/lang/String;

    .line 777
    .line 778
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 779
    .line 780
    .line 781
    return-void

    .line 782
    :catchall_a
    move-exception v0

    .line 783
    monitor-exit v2

    .line 784
    throw v0

    .line 785
    :cond_1c
    return-void

    .line 786
    :goto_9
    :try_start_17
    monitor-exit v2

    .line 787
    throw v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_2

    .line 788
    :goto_a
    iget-object v2, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 789
    .line 790
    check-cast v2, Lׅ/u21;

    .line 791
    .line 792
    invoke-virtual {v2}, Lׅ/u21;->B()V

    .line 793
    .line 794
    .line 795
    if-eqz v15, :cond_1d

    .line 796
    .line 797
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 798
    .line 799
    monitor-enter v2

    .line 800
    :try_start_18
    iget-object v3, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 801
    .line 802
    check-cast v3, Lׅ/tr;

    .line 803
    .line 804
    iget-object v3, v3, Lׅ/tr;->B:Ljava/lang/String;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_b

    .line 805
    .line 806
    monitor-exit v2

    .line 807
    sget-object v2, Lׅ/mo;->В:Lׅ/mo;

    .line 808
    .line 809
    iget-object v4, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 810
    .line 811
    check-cast v4, Landroid/content/Context;

    .line 812
    .line 813
    iget-object v5, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 814
    .line 815
    check-cast v5, Lׅ/vr;

    .line 816
    .line 817
    iget v6, v5, Lׅ/vr;->у:I

    .line 818
    .line 819
    iget-object v5, v5, Lׅ/vr;->К:Ljava/lang/String;

    .line 820
    .line 821
    invoke-virtual {v2, v4, v6, v5, v3}, Lׅ/mo;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 822
    .line 823
    .line 824
    goto :goto_b

    .line 825
    :catchall_b
    move-exception v0

    .line 826
    monitor-exit v2

    .line 827
    throw v0

    .line 828
    :cond_1d
    :goto_b
    throw v0

    .line 829
    :catchall_c
    move-exception v0

    .line 830
    monitor-exit v3

    .line 831
    throw v0
.end method

.method public p(Ljava/lang/String;[IZ)Landroid/os/ParcelFileDescriptor;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/sl1;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v4, v2}, Lcom/auris/audioplayer/scanner/TagReader;->B(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/os/ParcelFileDescriptor;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    return-object v2

    .line 33
    :cond_0
    move-object v2, v3

    .line 34
    :cond_1
    iget-object v4, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, Lcom/auris/audioplayer/rest/RestProvider;

    .line 37
    .line 38
    invoke-virtual {v4}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string v5, "AAResolver"

    .line 43
    .line 44
    if-nez v4, :cond_2

    .line 45
    .line 46
    const-string p1, "FAIL !context"

    .line 47
    .line 48
    invoke-static {v5, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    return-object v3

    .line 52
    :cond_2
    invoke-static {v4, p1}, Lׅ/u31;->l(Landroid/content/Context;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    const/4 v6, -0x1

    .line 57
    if-eq v4, v6, :cond_8

    .line 58
    .line 59
    iget-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lcom/auris/audioplayer/scanner/TagReader;

    .line 62
    .line 63
    if-eqz p3, :cond_3

    .line 64
    .line 65
    const/16 p3, 0x307

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/16 p3, 0x207

    .line 69
    .line 70
    :goto_0
    invoke-virtual {v0, p1, v4, p3}, Lcom/auris/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-lez p1, :cond_4

    .line 75
    .line 76
    and-int/lit8 p1, p1, 0x4

    .line 77
    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    iget-object p1, v0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/auris/audioplayer/scanner/TagAndMeta;->hasAA()Z

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    if-eqz p3, :cond_4

    .line 87
    .line 88
    move-object v3, p1

    .line 89
    :cond_4
    const/4 p1, 0x0

    .line 90
    if-eqz v3, :cond_7

    .line 91
    .line 92
    if-eqz p2, :cond_5

    .line 93
    .line 94
    invoke-virtual {v3}, Lcom/auris/audioplayer/scanner/TagAndMeta;->getAASize()I

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    aput p3, p2, p1

    .line 99
    .line 100
    :cond_5
    invoke-virtual {v3}, Lcom/auris/audioplayer/scanner/TagAndMeta;->detachAAFD()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-ltz p1, :cond_6

    .line 105
    .line 106
    invoke-static {p1}, Landroid/os/ParcelFileDescriptor;->adoptFd(I)Landroid/os/ParcelFileDescriptor;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    goto :goto_1

    .line 111
    :cond_6
    iget-object p1, v3, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 112
    .line 113
    if-eqz p1, :cond_b

    .line 114
    .line 115
    array-length p2, p1

    .line 116
    if-lez p2, :cond_b

    .line 117
    .line 118
    :try_start_0
    new-instance p2, Lׅ/l;

    .line 119
    .line 120
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-static {p1, p2}, Lׅ/s;->c(Ljava/lang/Object;Lׅ/r;)Landroid/os/ParcelFileDescriptor;

    .line 124
    .line 125
    .line 126
    move-result-object v2
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 127
    goto :goto_1

    .line 128
    :cond_7
    if-eqz p2, :cond_b

    .line 129
    .line 130
    aput p1, p2, p1

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_8
    invoke-static {p1}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    const-wide/16 v6, 0x0

    .line 138
    .line 139
    if-eqz p2, :cond_a

    .line 140
    .line 141
    const-string p2, "r"

    .line 142
    .line 143
    invoke-virtual {v0, v1, p1, p2, v3}, Lׅ/sl1;->P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-eqz p1, :cond_9

    .line 148
    .line 149
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getStatSize()J

    .line 150
    .line 151
    .line 152
    move-result-wide p2

    .line 153
    cmp-long v0, p2, v6

    .line 154
    .line 155
    if-nez v0, :cond_9

    .line 156
    .line 157
    invoke-static {p1}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 158
    .line 159
    .line 160
    return-object v3

    .line 161
    :cond_9
    return-object p1

    .line 162
    :cond_a
    new-instance p2, Ljava/io/File;

    .line 163
    .line 164
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 168
    .line 169
    .line 170
    move-result-wide v0

    .line 171
    cmp-long p1, v0, v6

    .line 172
    .line 173
    if-eqz p1, :cond_b

    .line 174
    .line 175
    const/high16 p1, 0x10000000

    .line 176
    .line 177
    :try_start_1
    invoke-static {p2, p1}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    .line 178
    .line 179
    .line 180
    move-result-object p1
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 181
    return-object p1

    .line 182
    :catch_0
    move-exception p1

    .line 183
    const-string p2, ""

    .line 184
    .line 185
    invoke-static {v5, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 186
    .line 187
    .line 188
    :catch_1
    :cond_b
    :goto_1
    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/s;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    new-instance v2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v3, "ExportImportOptions@"

    .line 30
    .line 31
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, " "

    .line 38
    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public x(Landroid/database/sqlite/SQLiteDatabase;Z)J
    .locals 11

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string v0, "1"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "0"

    .line 7
    .line 8
    :goto_0
    const/16 v1, 0xb

    .line 9
    .line 10
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 11
    .line 12
    const-string v2, "SELECT"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    aput-object v2, v1, v3

    .line 16
    .line 17
    const-string v2, "eq_presets._id"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    aput-object v2, v1, v3

    .line 21
    .line 22
    const-string v2, "FROM"

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    aput-object v2, v1, v3

    .line 26
    .line 27
    const-string v2, "eq_presets"

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    aput-object v2, v1, v3

    .line 31
    .line 32
    const-string v2, "WHERE"

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    aput-object v2, v1, v3

    .line 36
    .line 37
    const-string v2, "preset=0"

    .line 38
    .line 39
    const/4 v3, 0x5

    .line 40
    aput-object v2, v1, v3

    .line 41
    .line 42
    const-string v2, "AND"

    .line 43
    .line 44
    const/4 v3, 0x6

    .line 45
    aput-object v2, v1, v3

    .line 46
    .line 47
    const-string v2, "parametric="

    .line 48
    .line 49
    const/4 v3, 0x7

    .line 50
    aput-object v2, v1, v3

    .line 51
    .line 52
    const/16 v2, 0x8

    .line 53
    .line 54
    aput-object v0, v1, v2

    .line 55
    .line 56
    const-string v0, "ORDER BY"

    .line 57
    .line 58
    const/16 v2, 0x9

    .line 59
    .line 60
    aput-object v0, v1, v2

    .line 61
    .line 62
    const-string v0, "_id"

    .line 63
    .line 64
    const/16 v2, 0xa

    .line 65
    .line 66
    aput-object v0, v1, v2

    .line 67
    .line 68
    invoke-static {v1}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "RestEqPresets"

    .line 73
    .line 74
    const-wide/16 v2, 0x0

    .line 75
    .line 76
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 77
    .line 78
    .line 79
    move-result-wide v0

    .line 80
    cmp-long v4, v0, v2

    .line 81
    .line 82
    if-nez v4, :cond_2

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 85
    .line 86
    .line 87
    :try_start_0
    iget-object v0, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v1, v0

    .line 90
    check-cast v1, Landroid/content/Context;

    .line 91
    .line 92
    if-eqz p2, :cond_1

    .line 93
    .line 94
    const v0, 0x7f080458

    .line 95
    .line 96
    .line 97
    const v5, 0x7f080458

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    const v0, 0x7f080258

    .line 102
    .line 103
    .line 104
    const v5, 0x7f080258

    .line 105
    .line 106
    .line 107
    :goto_1
    const-string v7, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 108
    .line 109
    const/4 v9, 0x0

    .line 110
    const/4 v10, 0x0

    .line 111
    const/4 v3, 0x0

    .line 112
    const/4 v4, 0x0

    .line 113
    const/4 v8, 0x0

    .line 114
    move-object v2, p1

    .line 115
    move v6, p2

    .line 116
    :try_start_1
    invoke-static/range {v1 .. v10}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 117
    .line 118
    .line 119
    move-result-wide p1

    .line 120
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 124
    .line 125
    .line 126
    return-wide p1

    .line 127
    :catchall_0
    move-exception v0

    .line 128
    :goto_2
    move-object p1, v0

    .line 129
    goto :goto_3

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    move-object v2, p1

    .line 132
    goto :goto_2

    .line 133
    :goto_3
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 134
    .line 135
    .line 136
    throw p1

    .line 137
    :cond_2
    return-wide v0
.end method

.method public В()V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lׅ/sr;

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Lׅ/vr;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/u21;

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/s;->X()V

    .line 16
    .line 17
    .line 18
    :try_start_0
    iget-boolean v3, v0, Lׅ/u21;->р:Z

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v3, Lׅ/rr;->Н:Lׅ/qi0;

    .line 24
    .line 25
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Lׅ/u21;->V(Z)V

    .line 28
    .line 29
    .line 30
    sget-object v3, Lׅ/rr;->H:Lׅ/qi0;

    .line 31
    .line 32
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Lׅ/u21;->i0(Z)V

    .line 35
    .line 36
    .line 37
    :goto_0
    sget-object v3, Lׅ/rr;->р:Lׅ/qi0;

    .line 38
    .line 39
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lׅ/u21;->Y(Z)V

    .line 42
    .line 43
    .line 44
    sget-object v3, Lׅ/rr;->p:Lׅ/ri0;

    .line 45
    .line 46
    iget v3, v3, Lׅ/t50;->А:F

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Lׅ/u21;->f0(F)Z

    .line 49
    .line 50
    .line 51
    sget-object v3, Lׅ/rr;->О:Lׅ/ri0;

    .line 52
    .line 53
    iget v3, v3, Lׅ/t50;->А:F

    .line 54
    .line 55
    invoke-virtual {v0, v3}, Lׅ/u21;->I(F)Z

    .line 56
    .line 57
    .line 58
    sget-object v3, Lׅ/rr;->O:Lׅ/qi0;

    .line 59
    .line 60
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 61
    .line 62
    invoke-virtual {v0, v3}, Lׅ/u21;->a0(Z)V

    .line 63
    .line 64
    .line 65
    sget-object v3, Lׅ/rr;->о:Lׅ/qi0;

    .line 66
    .line 67
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 68
    .line 69
    invoke-virtual {v0, v3}, Lׅ/u21;->G(Z)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lׅ/rr;->P:Lׅ/ui0;

    .line 73
    .line 74
    iget-wide v3, v0, Lׅ/zn0;->B:J

    .line 75
    .line 76
    iput-wide v3, v2, Lׅ/vr;->y:J

    .line 77
    .line 78
    const-wide/16 v5, 0x0

    .line 79
    .line 80
    cmp-long v0, v3, v5

    .line 81
    .line 82
    if-nez v0, :cond_2

    .line 83
    .line 84
    sget-object v0, Lׅ/b40;->A1:Lׅ/av1;

    .line 85
    .line 86
    iget v0, v0, Lׅ/qg0;->А:I

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    if-ne v0, v3, :cond_1

    .line 90
    .line 91
    iget-wide v3, v2, Lׅ/vr;->B:J

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    goto :goto_2

    .line 96
    :cond_1
    iget-wide v3, v2, Lׅ/vr;->А:J

    .line 97
    .line 98
    :goto_1
    iput-wide v3, v2, Lׅ/vr;->y:J

    .line 99
    .line 100
    :cond_2
    const/4 v5, 0x0

    .line 101
    const/4 v13, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    const-wide/16 v6, 0x0

    .line 104
    .line 105
    const/16 v8, 0xff

    .line 106
    .line 107
    const/4 v9, 0x0

    .line 108
    const-wide/16 v10, 0x0

    .line 109
    .line 110
    const/4 v12, 0x0

    .line 111
    move-object v3, p0

    .line 112
    invoke-virtual/range {v3 .. v13}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Lׅ/s;->Х()V

    .line 116
    .line 117
    .line 118
    iget v0, v1, Lׅ/sr;->В:I

    .line 119
    .line 120
    iput v0, v2, Lׅ/vr;->x:I

    .line 121
    .line 122
    return-void

    .line 123
    :goto_2
    invoke-virtual {p0}, Lׅ/s;->Х()V

    .line 124
    .line 125
    .line 126
    iget v1, v1, Lׅ/sr;->В:I

    .line 127
    .line 128
    iput v1, v2, Lׅ/vr;->x:I

    .line 129
    .line 130
    throw v0
.end method

.method public Н()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/w20;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/w20;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/w20;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/w20;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/w20;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    iget-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lׅ/w20;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_1

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/w20;

    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/w20;->В()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    const/4 v0, 0x0

    .line 73
    return v0

    .line 74
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 75
    return v0
.end method

.method public О()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lׅ/s;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v1

    .line 10
    monitor-exit v0

    .line 11
    throw v1
.end method

.method public Р()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/u21;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/u21;->P:Lׅ/or;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/pr;->К()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/u21;->P:Lׅ/or;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lׅ/u31;->r(Lׅ/pr;Z)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const-string v0, ""

    .line 23
    .line 24
    :cond_0
    return-object v0

    .line 25
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, Lׅ/u21;->P:Lׅ/or;

    .line 31
    .line 32
    iget-object v2, v2, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 33
    .line 34
    array-length v3, v2

    .line 35
    const/4 v4, 0x0

    .line 36
    :goto_0
    if-ge v4, v3, :cond_3

    .line 37
    .line 38
    aget-object v5, v2, v4

    .line 39
    .line 40
    iget-boolean v6, v5, Lcom/auris/dsp/data/Band;->A:Z

    .line 41
    .line 42
    if-eqz v6, :cond_2

    .line 43
    .line 44
    invoke-virtual {v5}, Lcom/auris/dsp/data/Band;->B()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget-object v6, v5, Lcom/auris/dsp/data/Band;->x:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    :goto_1
    const/16 v6, 0x3d

    .line 58
    .line 59
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget v5, v5, Lcom/auris/dsp/data/Band;->X:F

    .line 63
    .line 64
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const/16 v5, 0x3b

    .line 68
    .line 69
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    const-string v2, "preamp="

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-object v0, v0, Lׅ/u21;->P:Lׅ/or;

    .line 81
    .line 82
    iget v0, v0, Lׅ/pr;->A:F

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method

.method public С(ZZJZ)Z
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v2

    .line 6
    const/4 v14, 0x1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lׅ/tr;

    .line 12
    .line 13
    iget-wide v3, v0, Lׅ/tr;->В:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    cmp-long v0, v3, p3

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    monitor-exit v2

    .line 20
    return v14

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    monitor-exit v2

    .line 23
    throw v0

    .line 24
    :cond_0
    monitor-exit v2

    .line 25
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lׅ/vr;

    .line 28
    .line 29
    iget v2, v0, Lׅ/vr;->у:I

    .line 30
    .line 31
    iget-wide v3, v0, Lׅ/vr;->A:J

    .line 32
    .line 33
    iget-object v0, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v5, "__RestProvider"

    .line 42
    .line 43
    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v5, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 48
    .line 49
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Lcom/auris/audioplayer/rest/RestProvider;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, v1, Lׅ/s;->х:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v6, v0

    .line 64
    check-cast v6, [Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v7, 0x0

    .line 71
    aput-object v0, v6, v7

    .line 72
    .line 73
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    aput-object v0, v6, v14

    .line 78
    .line 79
    invoke-static/range {p3 .. p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const/4 v3, 0x2

    .line 84
    aput-object v0, v6, v3

    .line 85
    .line 86
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Lׅ/vr;

    .line 89
    .line 90
    iget-object v0, v0, Lׅ/vr;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    invoke-virtual {v0, v6}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :try_start_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-eqz v8, :cond_1

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    if-nez v8, :cond_1

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->getCount()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :catchall_1
    move-exception v0

    .line 115
    const-string v8, "DSPIPresetState"

    .line 116
    .line 117
    const-string v9, ""

    .line 118
    .line 119
    invoke-static {v8, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 120
    .line 121
    .line 122
    :cond_1
    move-object v0, v4

    .line 123
    :goto_0
    const/16 v8, 0xe

    .line 124
    .line 125
    const/16 v9, 0xd

    .line 126
    .line 127
    const/16 v10, 0xc

    .line 128
    .line 129
    const/16 v11, 0xb

    .line 130
    .line 131
    const/4 v12, 0x3

    .line 132
    const/4 v13, 0x4

    .line 133
    if-nez v0, :cond_2

    .line 134
    .line 135
    const/16 v0, 0x35

    .line 136
    .line 137
    new-array v0, v0, [Ljava/lang/CharSequence;

    .line 138
    .line 139
    const-string v15, "SELECT"

    .line 140
    .line 141
    aput-object v15, v0, v7

    .line 142
    .line 143
    const-string v15, "eq_presets.name"

    .line 144
    .line 145
    aput-object v15, v0, v14

    .line 146
    .line 147
    const-string v15, ","

    .line 148
    .line 149
    aput-object v15, v0, v3

    .line 150
    .line 151
    const-string v16, "eq_presets._data"

    .line 152
    .line 153
    aput-object v16, v0, v12

    .line 154
    .line 155
    aput-object v15, v0, v13

    .line 156
    .line 157
    const-string v16, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 158
    .line 159
    const/16 v17, 0x5

    .line 160
    .line 161
    aput-object v16, v0, v17

    .line 162
    .line 163
    const/16 v16, 0x6

    .line 164
    .line 165
    aput-object v15, v0, v16

    .line 166
    .line 167
    const-string v16, "device"

    .line 168
    .line 169
    const/16 v17, 0x7

    .line 170
    .line 171
    aput-object v16, v0, v17

    .line 172
    .line 173
    const/16 v17, 0x8

    .line 174
    .line 175
    aput-object v15, v0, v17

    .line 176
    .line 177
    const-string v17, "eq_preset_songs.file_id"

    .line 178
    .line 179
    const/16 v18, 0x9

    .line 180
    .line 181
    aput-object v17, v0, v18

    .line 182
    .line 183
    const/16 v18, 0xa

    .line 184
    .line 185
    aput-object v15, v0, v18

    .line 186
    .line 187
    const-string v18, "bind_to_wired"

    .line 188
    .line 189
    aput-object v18, v0, v11

    .line 190
    .line 191
    aput-object v15, v0, v10

    .line 192
    .line 193
    const-string v18, "bind_to_speaker"

    .line 194
    .line 195
    aput-object v18, v0, v9

    .line 196
    .line 197
    aput-object v15, v0, v8

    .line 198
    .line 199
    const-string v18, "bind_to_bt"

    .line 200
    .line 201
    const/16 v19, 0xf

    .line 202
    .line 203
    aput-object v18, v0, v19

    .line 204
    .line 205
    const/16 v18, 0x10

    .line 206
    .line 207
    aput-object v15, v0, v18

    .line 208
    .line 209
    const-string v18, "bind_to_usb"

    .line 210
    .line 211
    const/16 v19, 0x11

    .line 212
    .line 213
    aput-object v18, v0, v19

    .line 214
    .line 215
    const/16 v18, 0x12

    .line 216
    .line 217
    aput-object v15, v0, v18

    .line 218
    .line 219
    const-string v18, "bind_to_other"

    .line 220
    .line 221
    const/16 v19, 0x13

    .line 222
    .line 223
    aput-object v18, v0, v19

    .line 224
    .line 225
    const/16 v18, 0x14

    .line 226
    .line 227
    aput-object v15, v0, v18

    .line 228
    .line 229
    const-string v18, "bind_to_cc"

    .line 230
    .line 231
    const/16 v19, 0x15

    .line 232
    .line 233
    aput-object v18, v0, v19

    .line 234
    .line 235
    const/16 v18, 0x16

    .line 236
    .line 237
    aput-object v15, v0, v18

    .line 238
    .line 239
    const-string v18, "device_address"

    .line 240
    .line 241
    const/16 v19, 0x17

    .line 242
    .line 243
    aput-object v18, v0, v19

    .line 244
    .line 245
    const/16 v18, 0x18

    .line 246
    .line 247
    aput-object v15, v0, v18

    .line 248
    .line 249
    const-string v18, "parametric"

    .line 250
    .line 251
    const/16 v19, 0x19

    .line 252
    .line 253
    aput-object v18, v0, v19

    .line 254
    .line 255
    const/16 v18, 0x1a

    .line 256
    .line 257
    aput-object v15, v0, v18

    .line 258
    .line 259
    const-string v18, "eq_presets.type"

    .line 260
    .line 261
    const/16 v19, 0x1b

    .line 262
    .line 263
    aput-object v18, v0, v19

    .line 264
    .line 265
    const/16 v18, 0x1c

    .line 266
    .line 267
    aput-object v15, v0, v18

    .line 268
    .line 269
    const-string v15, "preset"

    .line 270
    .line 271
    const/16 v18, 0x1d

    .line 272
    .line 273
    aput-object v15, v0, v18

    .line 274
    .line 275
    const-string v15, "FROM"

    .line 276
    .line 277
    const/16 v18, 0x1e

    .line 278
    .line 279
    aput-object v15, v0, v18

    .line 280
    .line 281
    const-string v15, "eq_presets"

    .line 282
    .line 283
    const/16 v18, 0x1f

    .line 284
    .line 285
    aput-object v15, v0, v18

    .line 286
    .line 287
    const-string v15, "LEFT JOIN"

    .line 288
    .line 289
    const/16 v18, 0x20

    .line 290
    .line 291
    aput-object v15, v0, v18

    .line 292
    .line 293
    const-string v18, "eq_preset_devices"

    .line 294
    .line 295
    const/16 v19, 0x21

    .line 296
    .line 297
    aput-object v18, v0, v19

    .line 298
    .line 299
    const-string v18, "ON"

    .line 300
    .line 301
    const/16 v19, 0x22

    .line 302
    .line 303
    aput-object v18, v0, v19

    .line 304
    .line 305
    const-string v19, "eq_preset_devices.preset_id"

    .line 306
    .line 307
    const/16 v20, 0x23

    .line 308
    .line 309
    aput-object v19, v0, v20

    .line 310
    .line 311
    const-string v19, "="

    .line 312
    .line 313
    const/16 v20, 0x24

    .line 314
    .line 315
    aput-object v19, v0, v20

    .line 316
    .line 317
    const-string v20, "eq_presets._id"

    .line 318
    .line 319
    const/16 v21, 0x25

    .line 320
    .line 321
    aput-object v20, v0, v21

    .line 322
    .line 323
    const-string v21, "AND"

    .line 324
    .line 325
    const/16 v22, 0x26

    .line 326
    .line 327
    aput-object v21, v0, v22

    .line 328
    .line 329
    const/16 v22, 0x27

    .line 330
    .line 331
    aput-object v16, v0, v22

    .line 332
    .line 333
    const-string v16, "=?"

    .line 334
    .line 335
    const/16 v22, 0x28

    .line 336
    .line 337
    aput-object v16, v0, v22

    .line 338
    .line 339
    const/16 v22, 0x29

    .line 340
    .line 341
    aput-object v15, v0, v22

    .line 342
    .line 343
    const-string v15, "eq_preset_songs"

    .line 344
    .line 345
    const/16 v22, 0x2a

    .line 346
    .line 347
    aput-object v15, v0, v22

    .line 348
    .line 349
    const/16 v15, 0x2b

    .line 350
    .line 351
    aput-object v18, v0, v15

    .line 352
    .line 353
    const-string v15, "eq_preset_songs.preset_id"

    .line 354
    .line 355
    const/16 v18, 0x2c

    .line 356
    .line 357
    aput-object v15, v0, v18

    .line 358
    .line 359
    const/16 v15, 0x2d

    .line 360
    .line 361
    aput-object v19, v0, v15

    .line 362
    .line 363
    const/16 v15, 0x2e

    .line 364
    .line 365
    aput-object v20, v0, v15

    .line 366
    .line 367
    const/16 v15, 0x2f

    .line 368
    .line 369
    aput-object v21, v0, v15

    .line 370
    .line 371
    const/16 v15, 0x30

    .line 372
    .line 373
    aput-object v17, v0, v15

    .line 374
    .line 375
    const/16 v15, 0x31

    .line 376
    .line 377
    aput-object v16, v0, v15

    .line 378
    .line 379
    const-string v15, "WHERE"

    .line 380
    .line 381
    const/16 v17, 0x32

    .line 382
    .line 383
    aput-object v15, v0, v17

    .line 384
    .line 385
    const/16 v15, 0x33

    .line 386
    .line 387
    aput-object v20, v0, v15

    .line 388
    .line 389
    const/16 v15, 0x34

    .line 390
    .line 391
    aput-object v16, v0, v15

    .line 392
    .line 393
    invoke-static {v0}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v5, v0, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    instance-of v5, v0, Landroid/database/sqlite/SQLiteCursor;

    .line 402
    .line 403
    if-eqz v5, :cond_2

    .line 404
    .line 405
    move-object v5, v0

    .line 406
    check-cast v5, Landroid/database/sqlite/SQLiteCursor;

    .line 407
    .line 408
    invoke-virtual {v5}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    if-nez v6, :cond_2

    .line 413
    .line 414
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 415
    .line 416
    check-cast v6, Lׅ/vr;

    .line 417
    .line 418
    iget-object v6, v6, Lׅ/vr;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 419
    .line 420
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result v6

    .line 424
    if-nez v6, :cond_2

    .line 425
    .line 426
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v6, Lׅ/vr;

    .line 429
    .line 430
    iget-object v6, v6, Lׅ/vr;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 431
    .line 432
    invoke-static {v6}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 433
    .line 434
    .line 435
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 436
    .line 437
    check-cast v6, Lׅ/vr;

    .line 438
    .line 439
    iput-object v5, v6, Lׅ/vr;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 440
    .line 441
    :cond_2
    move-object v15, v0

    .line 442
    if-eqz v15, :cond_10

    .line 443
    .line 444
    invoke-interface {v15}, Landroid/database/Cursor;->moveToFirst()Z

    .line 445
    .line 446
    .line 447
    move-result v0

    .line 448
    if-eqz v0, :cond_10

    .line 449
    .line 450
    invoke-interface {v15, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v5

    .line 454
    invoke-interface {v15, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    if-nez v0, :cond_3

    .line 459
    .line 460
    invoke-interface {v15, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    if-eqz v0, :cond_5

    .line 465
    .line 466
    new-instance v3, Lׅ/v81;

    .line 467
    .line 468
    invoke-direct {v3, v0}, Lׅ/v81;-><init>([B)V

    .line 469
    .line 470
    .line 471
    move-object v0, v3

    .line 472
    goto :goto_1

    .line 473
    :cond_3
    invoke-interface {v15, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    if-eqz v0, :cond_4

    .line 478
    .line 479
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 480
    .line 481
    .line 482
    move-result v3

    .line 483
    if-nez v3, :cond_5

    .line 484
    .line 485
    :cond_4
    move-object v0, v4

    .line 486
    :cond_5
    :goto_1
    if-nez v0, :cond_6

    .line 487
    .line 488
    new-instance v0, Lׅ/v81;

    .line 489
    .line 490
    new-array v3, v7, [B

    .line 491
    .line 492
    invoke-direct {v0, v3}, Lׅ/v81;-><init>([B)V

    .line 493
    .line 494
    .line 495
    :cond_6
    move-object v3, v0

    .line 496
    sget-object v6, Lׅ/ur;->B:Lׅ/ur;

    .line 497
    .line 498
    invoke-interface {v15, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    const-wide/16 v16, 0x0

    .line 503
    .line 504
    if-eqz v0, :cond_7

    .line 505
    .line 506
    move-wide/from16 v18, v16

    .line 507
    .line 508
    goto :goto_2

    .line 509
    :cond_7
    invoke-interface {v15, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 510
    .line 511
    .line 512
    move-result-wide v18

    .line 513
    :goto_2
    const/16 v13, 0xff

    .line 514
    .line 515
    cmp-long v0, v18, v16

    .line 516
    .line 517
    if-eqz v0, :cond_8

    .line 518
    .line 519
    iget-object v0, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 520
    .line 521
    check-cast v0, Landroid/content/Context;

    .line 522
    .line 523
    const v2, 0x7f01012a

    .line 524
    .line 525
    .line 526
    invoke-static {v0, v2}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    sget-object v6, Lׅ/ur;->X:Lׅ/ur;

    .line 531
    .line 532
    move v11, v0

    .line 533
    :goto_3
    const/16 v2, 0xff

    .line 534
    .line 535
    goto :goto_7

    .line 536
    :cond_8
    invoke-interface {v15, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 537
    .line 538
    .line 539
    move-result v0

    .line 540
    if-eqz v0, :cond_9

    .line 541
    .line 542
    const/16 v0, 0xff

    .line 543
    .line 544
    goto :goto_4

    .line 545
    :cond_9
    invoke-interface {v15, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    :goto_4
    if-eq v0, v13, :cond_b

    .line 550
    .line 551
    iget-object v6, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 552
    .line 553
    check-cast v6, Landroid/content/Context;

    .line 554
    .line 555
    invoke-static {v6, v2}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    sget-object v6, Lׅ/ur;->A:Lׅ/ur;

    .line 560
    .line 561
    invoke-interface {v15, v11}, Landroid/database/Cursor;->isNull(I)Z

    .line 562
    .line 563
    .line 564
    move-result v12

    .line 565
    if-eqz v12, :cond_a

    .line 566
    .line 567
    goto :goto_5

    .line 568
    :cond_a
    invoke-interface {v15, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v4

    .line 572
    :goto_5
    move v11, v2

    .line 573
    move v2, v0

    .line 574
    goto :goto_7

    .line 575
    :cond_b
    if-eq v2, v13, :cond_c

    .line 576
    .line 577
    add-int/lit8 v0, v2, 0x5

    .line 578
    .line 579
    :try_start_2
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 580
    .line 581
    .line 582
    move-result v0

    .line 583
    if-eqz v0, :cond_c

    .line 584
    .line 585
    iget-object v0, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 586
    .line 587
    check-cast v0, Landroid/content/Context;

    .line 588
    .line 589
    invoke-static {v0, v2}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 590
    .line 591
    .line 592
    move-result v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 593
    :try_start_3
    sget-object v6, Lׅ/ur;->A:Lׅ/ur;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 594
    .line 595
    goto :goto_7

    .line 596
    :catchall_2
    move-exception v0

    .line 597
    goto :goto_6

    .line 598
    :catchall_3
    move-exception v0

    .line 599
    const/4 v11, 0x0

    .line 600
    :goto_6
    const-string v2, "DSPIPresetState"

    .line 601
    .line 602
    const-string v12, ""

    .line 603
    .line 604
    invoke-static {v2, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 605
    .line 606
    .line 607
    goto :goto_3

    .line 608
    :cond_c
    const/16 v2, 0xff

    .line 609
    .line 610
    const/4 v11, 0x0

    .line 611
    :goto_7
    invoke-interface {v15, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 612
    .line 613
    .line 614
    move-result v0

    .line 615
    if-eqz v0, :cond_d

    .line 616
    .line 617
    const/4 v7, 0x1

    .line 618
    :cond_d
    invoke-interface {v15, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 619
    .line 620
    .line 621
    move-result v12

    .line 622
    invoke-interface {v15, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    const/4 v9, -0x1

    .line 627
    if-eqz v0, :cond_e

    .line 628
    .line 629
    goto :goto_8

    .line 630
    :cond_e
    :try_start_4
    invoke-interface {v15, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 631
    .line 632
    .line 633
    move-result v9
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_0

    .line 634
    goto :goto_8

    .line 635
    :catch_0
    move-exception v0

    .line 636
    const-string v8, "DataUtilsKt"

    .line 637
    .line 638
    const-string v10, "index=14"

    .line 639
    .line 640
    invoke-static {v8, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 641
    .line 642
    .line 643
    :goto_8
    if-eqz v7, :cond_f

    .line 644
    .line 645
    iget-object v0, v1, Lׅ/s;->x:Ljava/lang/Object;

    .line 646
    .line 647
    check-cast v0, Lׅ/О;

    .line 648
    .line 649
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    check-cast v0, Ljava/lang/Boolean;

    .line 654
    .line 655
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    if-nez v0, :cond_f

    .line 660
    .line 661
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 662
    .line 663
    check-cast v0, Lׅ/vr;

    .line 664
    .line 665
    iget-wide v3, v0, Lׅ/vr;->А:J

    .line 666
    .line 667
    const-wide/16 v7, 0x0

    .line 668
    .line 669
    const/4 v9, 0x0

    .line 670
    const/4 v2, 0x0

    .line 671
    const/16 v5, 0xff

    .line 672
    .line 673
    const/4 v6, 0x0

    .line 674
    invoke-static/range {v1 .. v9}, Lׅ/s;->C(Lׅ/s;ZJILjava/lang/String;JZ)V

    .line 675
    .line 676
    .line 677
    return v14

    .line 678
    :cond_f
    move-object/from16 v1, p0

    .line 679
    .line 680
    move/from16 v13, p5

    .line 681
    .line 682
    move-object v14, v4

    .line 683
    move v8, v7

    .line 684
    move v10, v11

    .line 685
    move-object/from16 v17, v15

    .line 686
    .line 687
    move v15, v2

    .line 688
    move-object v7, v5

    .line 689
    move-object v11, v6

    .line 690
    move v6, v9

    .line 691
    move/from16 v2, p1

    .line 692
    .line 693
    move-wide/from16 v4, p3

    .line 694
    .line 695
    move-object v9, v3

    .line 696
    move/from16 v3, p2

    .line 697
    .line 698
    invoke-virtual/range {v1 .. v13}, Lׅ/s;->х(ZZJILjava/lang/String;ZLjava/lang/Object;ILׅ/ur;IZ)V

    .line 699
    .line 700
    .line 701
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 702
    .line 703
    monitor-enter v2

    .line 704
    :try_start_5
    iget-object v0, v1, Lׅ/s;->у:Ljava/lang/Object;

    .line 705
    .line 706
    check-cast v0, Lׅ/sr;

    .line 707
    .line 708
    iput-object v14, v0, Lׅ/sr;->A:Ljava/lang/String;

    .line 709
    .line 710
    iput v15, v0, Lׅ/sr;->х:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 711
    .line 712
    monitor-exit v2

    .line 713
    const/4 v14, 0x1

    .line 714
    goto :goto_9

    .line 715
    :catchall_4
    move-exception v0

    .line 716
    monitor-exit v2

    .line 717
    throw v0

    .line 718
    :cond_10
    move-object/from16 v17, v15

    .line 719
    .line 720
    const/4 v14, 0x0

    .line 721
    :goto_9
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 722
    .line 723
    check-cast v0, Lׅ/vr;

    .line 724
    .line 725
    iget-object v0, v0, Lׅ/vr;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 726
    .line 727
    move-object/from16 v2, v17

    .line 728
    .line 729
    if-eqz v17, :cond_11

    .line 730
    .line 731
    if-ne v2, v0, :cond_11

    .line 732
    .line 733
    invoke-interface {v2}, Landroid/database/Cursor;->deactivate()V

    .line 734
    .line 735
    .line 736
    goto :goto_a

    .line 737
    :cond_11
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 738
    .line 739
    .line 740
    :goto_a
    return v14
.end method

.method public Х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/x8;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public о(Ljava/lang/String;ILׅ/wg;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/auris/audioplayer/scanner/TagReader;

    .line 4
    .line 5
    const/16 v1, 0x300

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, v1}, Lcom/auris/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-lez p1, :cond_0

    .line 12
    .line 13
    and-int/lit8 p2, p1, 0x1

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, v0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 18
    .line 19
    iput-object p2, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    and-int/lit8 p1, p1, 0x4

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    :try_start_0
    iget-object p1, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 30
    .line 31
    invoke-virtual {p1, p3}, Lcom/auris/audioplayer/scanner/TagAndMeta;->getAABitmapAndClean(Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    sget-object p2, Lׅ/xg;->В:Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    if-eq p1, p2, :cond_1

    .line 40
    .line 41
    return-object p1

    .line 42
    :catch_0
    move-exception p1

    .line 43
    const-string p2, "AAResolver"

    .line 44
    .line 45
    const-string p3, ""

    .line 46
    .line 47
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    :cond_1
    const/4 p1, 0x0

    .line 51
    return-object p1
.end method

.method public р()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/vr;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/u21;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/u21;->P:Lׅ/or;

    .line 10
    .line 11
    invoke-virtual {v1}, Lׅ/pr;->К()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-wide v0, v0, Lׅ/vr;->B:J

    .line 18
    .line 19
    return-wide v0

    .line 20
    :cond_0
    iget-wide v0, v0, Lׅ/vr;->А:J

    .line 21
    .line 22
    return-wide v0
.end method

.method public с(ZZILjava/lang/Object;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/u21;

    .line 4
    .line 5
    :try_start_0
    instance-of v1, p4, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object p1, p4

    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    .line 12
    iget-object p2, v0, Lׅ/u21;->P:Lׅ/or;

    .line 13
    .line 14
    iget-boolean p3, v0, Lׅ/u21;->О:Z

    .line 15
    .line 16
    invoke-static {p1, p2, p3}, Lׅ/lp1;->a(Ljava/lang/String;Lׅ/pr;Z)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :catch_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of v1, p4, Lׅ/v81;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    move-object v5, p4

    .line 29
    check-cast v5, Lׅ/v81;

    .line 30
    .line 31
    iget-object v1, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v6, v1

    .line 34
    check-cast v6, Lׅ/qr;

    .line 35
    .line 36
    iget-object v7, v0, Lׅ/u21;->P:Lׅ/or;

    .line 37
    .line 38
    iget-boolean v8, v0, Lׅ/u21;->О:Z

    .line 39
    .line 40
    move-object v2, p0

    .line 41
    move v3, p1

    .line 42
    move v4, p2

    .line 43
    move v9, p3

    .line 44
    invoke-virtual/range {v2 .. v9}, Lׅ/s;->a(ZZLׅ/v81;Lׅ/qr;Lׅ/or;ZI)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0}, Lׅ/u21;->k0()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string p3, "data="

    .line 58
    .line 59
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    const-string p3, "DSPIPresetState"

    .line 70
    .line 71
    invoke-static {p3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 72
    .line 73
    .line 74
    :cond_1
    const/4 p1, 0x0

    .line 75
    return p1
.end method

.method public х(ZZJILjava/lang/String;ZLjava/lang/Object;ILׅ/ur;IZ)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p3

    .line 4
    .line 5
    move-object/from16 v0, p8

    .line 6
    .line 7
    move/from16 v4, p9

    .line 8
    .line 9
    move-object/from16 v5, p10

    .line 10
    .line 11
    move/from16 v6, p11

    .line 12
    .line 13
    const-wide/16 v7, 0x0

    .line 14
    .line 15
    cmp-long v9, v2, v7

    .line 16
    .line 17
    if-nez v9, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v7, v1, Lׅ/s;->x:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v7, Lׅ/О;

    .line 23
    .line 24
    invoke-virtual {v7}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    check-cast v7, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    iget-object v8, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 35
    .line 36
    monitor-enter v8

    .line 37
    :try_start_0
    iget-object v9, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v9, Lׅ/u21;

    .line 40
    .line 41
    iget-object v9, v9, Lׅ/u21;->P:Lׅ/or;

    .line 42
    .line 43
    invoke-virtual {v9}, Lׅ/pr;->К()Z

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    const/4 v10, 0x0

    .line 48
    const/4 v11, 0x1

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    if-nez p2, :cond_1

    .line 52
    .line 53
    iget-object v12, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v12, Lׅ/vr;

    .line 56
    .line 57
    iget-object v12, v12, Lׅ/vr;->х:Ljava/lang/Object;

    .line 58
    .line 59
    if-eqz v12, :cond_1

    .line 60
    .line 61
    invoke-virtual {v12, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v12

    .line 65
    if-eqz v12, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto/16 :goto_5

    .line 70
    .line 71
    :cond_1
    iget-object v12, v1, Lׅ/s;->K:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v12, Lׅ/x8;

    .line 74
    .line 75
    const/4 v13, 0x2

    .line 76
    invoke-virtual {v12, v13}, Landroid/os/Handler;->hasMessages(I)Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-eqz v12, :cond_2

    .line 81
    .line 82
    invoke-virtual {v1}, Lׅ/s;->j()V

    .line 83
    .line 84
    .line 85
    :cond_2
    move/from16 v12, p7

    .line 86
    .line 87
    invoke-virtual {v1, v12, v7, v6, v0}, Lׅ/s;->с(ZZILjava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-eqz v7, :cond_3

    .line 92
    .line 93
    iget-object v7, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v7, Lׅ/vr;

    .line 96
    .line 97
    iput-object v0, v7, Lׅ/vr;->х:Ljava/lang/Object;

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    const/4 v7, 0x1

    .line 101
    goto :goto_2

    .line 102
    :cond_3
    const/4 v0, 0x1

    .line 103
    :goto_0
    const/4 v7, 0x0

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Lׅ/vr;

    .line 108
    .line 109
    const/4 v7, 0x0

    .line 110
    iput-object v7, v0, Lׅ/vr;->х:Ljava/lang/Object;

    .line 111
    .line 112
    :goto_1
    const/4 v0, 0x0

    .line 113
    goto :goto_0

    .line 114
    :goto_2
    iget-object v12, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v12, Lׅ/u21;

    .line 117
    .line 118
    iget-object v12, v12, Lׅ/u21;->P:Lׅ/or;

    .line 119
    .line 120
    invoke-virtual {v12}, Lׅ/pr;->К()Z

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    if-nez p6, :cond_5

    .line 125
    .line 126
    const-string v13, ""

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_5
    move-object/from16 v13, p6

    .line 130
    .line 131
    :goto_3
    if-nez p1, :cond_6

    .line 132
    .line 133
    iget-object v14, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v14, Lׅ/tr;

    .line 136
    .line 137
    iget-object v14, v14, Lׅ/tr;->B:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v13, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v14

    .line 143
    if-nez v14, :cond_8

    .line 144
    .line 145
    :cond_6
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lׅ/tr;

    .line 148
    .line 149
    invoke-virtual {v1}, Lׅ/s;->р()J

    .line 150
    .line 151
    .line 152
    move-result-wide v14

    .line 153
    cmp-long v16, v2, v14

    .line 154
    .line 155
    if-nez v16, :cond_7

    .line 156
    .line 157
    const-string v13, ""

    .line 158
    .line 159
    :cond_7
    iput-object v13, v0, Lׅ/tr;->B:Ljava/lang/String;

    .line 160
    .line 161
    const/4 v0, 0x1

    .line 162
    :cond_8
    if-nez p1, :cond_9

    .line 163
    .line 164
    iget-object v13, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v13, Lׅ/tr;

    .line 167
    .line 168
    iget v13, v13, Lׅ/tr;->х:I

    .line 169
    .line 170
    if-eq v4, v13, :cond_a

    .line 171
    .line 172
    :cond_9
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v0, Lׅ/tr;

    .line 175
    .line 176
    iput v4, v0, Lׅ/tr;->х:I

    .line 177
    .line 178
    const/4 v0, 0x1

    .line 179
    :cond_a
    if-nez p1, :cond_b

    .line 180
    .line 181
    iget-object v4, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast v4, Lׅ/tr;

    .line 184
    .line 185
    iget-wide v13, v4, Lׅ/tr;->В:J

    .line 186
    .line 187
    cmp-long v4, v2, v13

    .line 188
    .line 189
    if-eqz v4, :cond_c

    .line 190
    .line 191
    :cond_b
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v0, Lׅ/tr;

    .line 194
    .line 195
    iput-wide v2, v0, Lׅ/tr;->В:J

    .line 196
    .line 197
    iput v6, v0, Lׅ/tr;->А:I

    .line 198
    .line 199
    move/from16 v2, p5

    .line 200
    .line 201
    iput v2, v0, Lׅ/tr;->A:I

    .line 202
    .line 203
    const/4 v0, 0x1

    .line 204
    :cond_c
    if-nez p1, :cond_d

    .line 205
    .line 206
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v2, Lׅ/tr;

    .line 209
    .line 210
    iget-object v2, v2, Lׅ/tr;->Х:Lׅ/ur;

    .line 211
    .line 212
    if-eq v5, v2, :cond_e

    .line 213
    .line 214
    :cond_d
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v0, Lׅ/tr;

    .line 217
    .line 218
    iput-object v5, v0, Lׅ/tr;->Х:Lׅ/ur;

    .line 219
    .line 220
    const/4 v0, 0x1

    .line 221
    :cond_e
    if-eqz v0, :cond_14

    .line 222
    .line 223
    invoke-virtual {v1}, Lׅ/s;->e()V

    .line 224
    .line 225
    .line 226
    if-nez p12, :cond_f

    .line 227
    .line 228
    if-eqz v7, :cond_10

    .line 229
    .line 230
    if-nez v12, :cond_f

    .line 231
    .line 232
    if-eqz v9, :cond_10

    .line 233
    .line 234
    :cond_f
    const/4 v10, 0x1

    .line 235
    :cond_10
    if-nez v7, :cond_11

    .line 236
    .line 237
    if-eqz v10, :cond_13

    .line 238
    .line 239
    :cond_11
    if-eqz v10, :cond_12

    .line 240
    .line 241
    const/high16 v0, 0x10100000

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_12
    const/high16 v0, 0x10000000

    .line 245
    .line 246
    :goto_4
    iget-object v2, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v2, Lׅ/u21;

    .line 249
    .line 250
    const/high16 v3, 0x200000

    .line 251
    .line 252
    or-int/2addr v0, v3

    .line 253
    invoke-virtual {v2, v0}, Lׅ/u21;->s(I)V

    .line 254
    .line 255
    .line 256
    :cond_13
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v0, Lׅ/u21;

    .line 259
    .line 260
    invoke-virtual {v0, v10, v11}, Lׅ/u21;->F(ZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 261
    .line 262
    .line 263
    :cond_14
    monitor-exit v8

    .line 264
    return-void

    .line 265
    :goto_5
    monitor-exit v8

    .line 266
    throw v0
.end method
