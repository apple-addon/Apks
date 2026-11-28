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
    new-instance v0, Lׅ/k10;

    const/4 v6, 0x0

    const/16 v7, 0x50

    const v3, 0x7f08095d

    const v4, 0x7f020129

    const/4 v5, 0x1

    const-string v2, "settings"

    move-object v1, p0

    invoke-direct/range {v0 .. v7}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->х:Ljava/lang/Object;

    .line 5
    new-instance v0, Lׅ/k10;

    xor-int/2addr v8, v9

    const/16 v7, 0x10

    const v3, 0x7f08046c

    const v4, 0x7f020091

    const/4 v5, 0x0

    const-string v2, "musicFolders"

    move v6, v8

    invoke-direct/range {v0 .. v7}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 6
    new-instance v0, Lׅ/k10;

    const/4 v6, 0x0

    const/16 v7, 0x40

    const v3, 0x7f080252

    const v4, 0x7f020085

    const/4 v5, 0x1

    const-string v2, "eqPresets"

    invoke-direct/range {v0 .. v7}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 7
    new-instance v0, Lׅ/k10;

    const/4 v6, 0x1

    const/4 v7, 0x1

    const v3, 0x7f0808a6

    const v4, 0x7f020104

    const-string v2, "reverbPresets"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 8
    new-instance v0, Lׅ/k10;

    const/4 v6, 0x0

    const/16 v7, 0x50

    const v3, 0x7f0804af

    const v4, 0x7f020190

    const-string v2, "otherDsp"

    invoke-direct/range {v0 .. v7}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 9
    new-instance v0, Lׅ/k10;

    const/16 v7, 0x10

    const v3, 0x7f0800f7

    const v4, 0x7f0200e6

    const-string v2, "audioOutputs"

    move v6, v8

    invoke-direct/range {v0 .. v7}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 10
    new-instance v0, Lׅ/k10;

    const/4 v6, 0x0

    const/16 v7, 0x40

    const v3, 0x7f0809c9

    const v4, 0x7f02013e

    const-string v2, "skins3rdParty"

    invoke-direct/range {v0 .. v7}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZI)V

    iput-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 11
    new-instance v0, Lׅ/k10;

    const/4 v6, 0x1

    const/4 v7, 0x0

    const v3, 0x7f08000c

    const v4, 0x7f0200a3

    const/4 v5, 0x0

    const-string v2, "aa"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 12
    new-instance v0, Lׅ/k10;

    const v3, 0x7f080527

    const v4, 0x7f0200dd

    const-string v2, "playlists"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 13
    new-instance v0, Lׅ/k10;

    const v3, 0x7f0809e8

    const v4, 0x7f020359

    const-string v2, "streams"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 14
    new-instance v0, Lׅ/k10;

    const v3, 0x7f080859

    const v4, 0x7f02015c

    const-string v2, "ratingsAndStats"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 15
    new-instance v0, Lׅ/k10;

    const v3, 0x7f080132

    const v4, 0x7f0201e8

    const-string v2, "bookmarks"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 16
    new-instance v0, Lׅ/k10;

    const/4 v7, 0x1

    const v3, 0x7f08038e

    const v4, 0x7f020129

    const-string v2, "listMemory"

    invoke-direct/range {v0 .. v8}, Lׅ/k10;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    iput-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/bf1;Lׅ/n;)V
    .locals 13

    const/4 v0, 0x0

    iput v0, p0, Lׅ/s;->В:I

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 50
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

    .line 51
    iput-object v0, p0, Lׅ/s;->X:Ljava/lang/Object;

    .line 52
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x100

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 53
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 54
    new-instance v0, Landroid/database/CharArrayBuffer;

    invoke-direct {v0, v1}, Landroid/database/CharArrayBuffer;-><init>(I)V

    iput-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 55
    new-array v0, v0, [Ljava/lang/String;

    iput-object v0, p0, Lׅ/s;->х:Ljava/lang/Object;

    const/16 v0, 0xd

    .line 56
    new-array v0, v0, [Landroid/database/sqlite/SQLiteCursor;

    iput-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 57
    iput-object p1, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 58
    const-string v0, "__RestProvider"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    iput-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 59
    iput-object p2, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 60
    new-instance v0, Lׅ/gk1;

    invoke-direct {v0}, Lׅ/gk1;-><init>()V

    iput-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 61
    new-instance v1, Lcom/maxmpz/audioplayer/scanner/TagReader;

    invoke-direct {v1, p1, v0}, Lcom/maxmpz/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    iput-object v1, p0, Lׅ/s;->x:Ljava/lang/Object;

    move-object/from16 v1, p3

    .line 62
    iput-object v1, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 63
    new-instance v1, Lׅ/d12;

    invoke-direct {v1, p1, v0}, Lׅ/d12;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    iput-object v1, p0, Lׅ/s;->K:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/t11;Ljava/lang/Object;Landroid/os/Looper;Lׅ/О;)V
    .locals 2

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
    new-instance p2, Lׅ/mq;

    .line 23
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    const/4 p3, -0x1

    .line 24
    iput p3, p2, Lׅ/mq;->А:I

    .line 25
    iput p3, p2, Lׅ/mq;->A:I

    .line 26
    sget-object p3, Lׅ/nq;->B:Lׅ/nq;

    iput-object p3, p2, Lׅ/mq;->Х:Lׅ/nq;

    .line 27
    iput-object p2, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 28
    new-instance p2, Lׅ/lq;

    .line 29
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p2, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 31
    new-instance p2, Lׅ/oq;

    .line 32
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x3

    .line 33
    iput-wide v0, p2, Lׅ/oq;->х:J

    const/16 p3, 0xff

    .line 34
    iput p3, p2, Lׅ/oq;->К:I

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

    check-cast p2, Lׅ/bf1;

    if-eqz p2, :cond_1

    .line 39
    iput-object p2, p0, Lׅ/s;->А:Ljava/lang/Object;

    const p3, 0x7f0d0037

    .line 40
    invoke-static {p1, p3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object p3

    iput-object p3, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 41
    new-instance p3, Lׅ/zz;

    invoke-direct {p3, p1, p2}, Lׅ/zz;-><init>(Landroid/content/Context;Lׅ/bf1;)V

    iput-object p3, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 42
    const-string p1, ""

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lׅ/s;->A:Ljava/lang/Object;

    .line 43
    filled-new-array {p1, p1, p1, p1}, [Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/s;->х:Ljava/lang/Object;

    .line 44
    new-instance p1, Lׅ/jq;

    .line 45
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 46
    iput-object p1, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 47
    new-instance p1, Lׅ/v8;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p4, p2}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    iput-object p1, p0, Lׅ/s;->K:Ljava/lang/Object;

    return-void

    .line 48
    :cond_1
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

.method public static b(ZLׅ/hq;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Lׅ/iq;->A(I)[Lcom/maxmpz/dsp/data/Band;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1}, Lׅ/iq;->К()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    iget p0, p1, Lׅ/iq;->В:I

    .line 17
    .line 18
    iget v2, p1, Lׅ/iq;->B:I

    .line 19
    .line 20
    iget v3, p1, Lׅ/iq;->А:I

    .line 21
    .line 22
    invoke-virtual {p1, p0, v2, v3, v1}, Lׅ/iq;->А(IIIZ)[Lcom/maxmpz/dsp/data/Band;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object p0, p1, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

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
    invoke-virtual {v3, v0}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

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
    invoke-virtual {p1, v1, p0}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-virtual {p1}, Lׅ/iq;->K()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lׅ/iq;->H(F)V

    .line 51
    .line 52
    .line 53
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
    sget-object v1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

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

.method public static m(Ljava/lang/String;Ljava/lang/String;Lׅ/d12;Ljava/lang/StringBuilder;)Ljava/lang/String;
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
    invoke-static {p0}, Lׅ/vp0;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {p0}, Lׅ/fk1;->c(Ljava/lang/String;)Z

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
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {p3, v4, p1}, Lׅ/vp0;->W(Ljava/lang/StringBuilder;II)V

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
    sget p1, Lׅ/gk0;->В:I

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
    iput v2, p2, Lׅ/d12;->C:I

    .line 121
    .line 122
    iput v2, p2, Lׅ/d12;->c:I

    .line 123
    .line 124
    iput-object v0, p2, Lׅ/d12;->С:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {p2, v1}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->В(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget p0, p2, Lׅ/d12;->C:I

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
    iget-object p0, p2, Lׅ/d12;->С:Ljava/lang/String;

    .line 140
    .line 141
    return-object p0
.end method

.method public static q(Landroid/content/Context;Lׅ/tf1;Landroid/database/CharArrayBuffer;Lׅ/q;Lׅ/vg;Lׅ/n;Ljava/lang/CharSequence;)I
    .locals 0

    .line 1
    invoke-interface {p1}, Lׅ/tf1;->у()Ljava/lang/String;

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
    invoke-static {p3, p0, p4, p5}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/n;)I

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
    invoke-static {p6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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

.method public static y(Landroid/content/Context;Lׅ/q;Lׅ/vg;Lׅ/gk1;Lׅ/d12;Ljava/lang/StringBuilder;Lׅ/n;)I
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
    invoke-static {v0}, Lׅ/ww0;->k(I)Z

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
    invoke-static {v0, v1, p4, p5}, Lׅ/s;->m(Ljava/lang/String;Ljava/lang/String;Lׅ/d12;Ljava/lang/StringBuilder;)Ljava/lang/String;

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
    invoke-static {p0, p4, p2, p3}, Lׅ/s21;->r(Landroid/content/Context;Ljava/lang/String;Lׅ/vg;Lׅ/gk1;)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_3

    .line 46
    .line 47
    sget-object p2, Lׅ/wg;->В:Landroid/graphics/Bitmap;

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
    invoke-static {p0, v0, p2, p3}, Lׅ/s21;->r(Landroid/content/Context;Ljava/lang/String;Lׅ/vg;Lׅ/gk1;)Landroid/graphics/Bitmap;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_3

    .line 75
    .line 76
    sget-object p2, Lׅ/wg;->В:Landroid/graphics/Bitmap;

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
    check-cast v0, Lׅ/lq;

    .line 7
    .line 8
    iget-boolean v0, v0, Lׅ/lq;->А:Z

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/mq;

    .line 15
    .line 16
    iget-wide v2, v0, Lׅ/mq;->В:J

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
    check-cast v0, Lׅ/t11;

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 53
    .line 54
    invoke-virtual {v0}, Lׅ/iq;->К()Z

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
    sget-object v12, Lׅ/nq;->B:Lׅ/nq;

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
    invoke-virtual/range {v2 .. v14}, Lׅ/s;->х(ZZJILjava/lang/String;ZLjava/lang/Object;ILׅ/nq;IZ)V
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

.method public static К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/n;)I
    .locals 7

    .line 1
    invoke-static {p1}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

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
    invoke-static/range {v1 .. v6}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_open_fd([CIIIIZ)I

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
    invoke-static {p1, p2}, Lׅ/s21;->s(ILׅ/vg;)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-static {p1}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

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
    invoke-static {p1}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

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
    sget-object v1, Lׅ/wg;->В:Landroid/graphics/Bitmap;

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
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {p0}, Lׅ/tt0;->С(Landroid/content/Context;)Ljava/io/File;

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
    invoke-static {p3, p0}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p3}, Lׅ/mr;->A(Landroid/database/CharArrayBuffer;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p3, p1}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p3}, Lׅ/mr;->A(Landroid/database/CharArrayBuffer;)V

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
    invoke-static {p3, p1}, Lׅ/mr;->С(Landroid/database/CharArrayBuffer;I)V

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
    invoke-static {p3, p0}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    const-string p0, ".jpg"

    .line 88
    .line 89
    invoke-static {p3, p0}, Lׅ/mr;->х(Landroid/database/CharArrayBuffer;Ljava/lang/String;)V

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
    check-cast v4, Lׅ/k10;

    .line 29
    .line 30
    iget-boolean v4, v4, Lׅ/k10;->A:Z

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
    check-cast v1, Lׅ/mq;

    .line 7
    .line 8
    iget-wide v1, v1, Lׅ/mq;->В:J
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
    check-cast v0, Lׅ/k10;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v1, Lׅ/mq;

    .line 7
    .line 8
    iget v1, v1, Lׅ/mq;->А:I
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
    check-cast v0, Lׅ/oq;

    .line 4
    .line 5
    iget-wide v1, v0, Lׅ/oq;->A:J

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
    iget-wide v1, v0, Lׅ/oq;->А:J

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
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 35
    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v1, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-wide v5, v0, Lׅ/oq;->A:J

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
    iput-wide v5, v0, Lׅ/oq;->A:J

    .line 60
    .line 61
    :cond_1
    iget-wide v5, v0, Lׅ/oq;->А:J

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
    iput-wide v1, v0, Lׅ/oq;->А:J

    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public a(ZZLׅ/r71;Lׅ/jq;Lׅ/hq;Z)Z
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
    iget v3, v0, Lׅ/iv0;->B:I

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
    invoke-static {v3, v2}, Lׅ/s;->b(ZLׅ/hq;)V

    .line 17
    .line 18
    .line 19
    return v7

    .line 20
    :cond_0
    invoke-virtual {v1, v0}, Lׅ/jq;->B(Lׅ/r71;)Z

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
    move-object/from16 v15, p0

    .line 28
    .line 29
    :goto_1
    const/4 v11, 0x0

    .line 30
    goto/16 :goto_9

    .line 31
    .line 32
    :cond_1
    invoke-virtual {v1, v0}, Lׅ/jq;->В(Lׅ/r71;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/high16 v4, 0x10000

    .line 37
    .line 38
    and-int/2addr v4, v3

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/4 v4, 0x0

    .line 44
    :goto_2
    if-nez p2, :cond_3

    .line 45
    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    invoke-static {v8, v2}, Lׅ/s;->b(ZLׅ/hq;)V

    .line 49
    .line 50
    .line 51
    return v7

    .line 52
    :cond_3
    and-int/lit16 v3, v3, 0xfff

    .line 53
    .line 54
    iget v5, v0, Lׅ/iv0;->B:I

    .line 55
    .line 56
    const/16 v9, 0x8

    .line 57
    .line 58
    if-lt v5, v9, :cond_14

    .line 59
    .line 60
    invoke-virtual {v0, v9}, Lׅ/iv0;->Х(I)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    invoke-virtual {v2}, Lׅ/iq;->К()Z

    .line 69
    .line 70
    .line 71
    new-instance v11, Lcom/maxmpz/dsp/data/Band;

    .line 72
    .line 73
    const/16 v16, 0x0

    .line 74
    .line 75
    const/16 v17, 0x0

    .line 76
    .line 77
    const/4 v12, 0x0

    .line 78
    const/4 v13, 0x0

    .line 79
    const/4 v14, 0x0

    .line 80
    const-string v15, ""

    .line 81
    .line 82
    invoke-direct/range {v11 .. v17}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 83
    .line 84
    .line 85
    const/16 v5, 0xc

    .line 86
    .line 87
    invoke-virtual {v1, v0, v5, v11}, Lׅ/jq;->А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    const/4 v12, -0x1

    .line 92
    if-ne v5, v12, :cond_4

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    iget v13, v11, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 96
    .line 97
    invoke-virtual {v1, v0, v5, v11}, Lׅ/jq;->А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-ne v5, v12, :cond_5

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_5
    iget v11, v11, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 105
    .line 106
    const/4 v14, 0x2

    .line 107
    if-eqz v4, :cond_b

    .line 108
    .line 109
    sub-int/2addr v3, v14

    .line 110
    const/16 v4, 0x40

    .line 111
    .line 112
    invoke-static {v3, v8, v4}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    move-object/from16 v15, p0

    .line 117
    .line 118
    iget-object v4, v15, Lׅ/s;->А:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v4, Lׅ/bf1;

    .line 121
    .line 122
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    new-array v4, v3, [Lcom/maxmpz/dsp/data/Band;

    .line 126
    .line 127
    const/4 v9, 0x0

    .line 128
    :goto_3
    if-ge v9, v3, :cond_9

    .line 129
    .line 130
    new-instance v16, Lcom/maxmpz/dsp/data/Band;

    .line 131
    .line 132
    const/16 v21, 0x1

    .line 133
    .line 134
    const/16 v22, 0x1

    .line 135
    .line 136
    const/16 v17, 0x0

    .line 137
    .line 138
    const/16 v18, 0x0

    .line 139
    .line 140
    const/16 v19, 0x0

    .line 141
    .line 142
    const-string v20, ""

    .line 143
    .line 144
    invoke-direct/range {v16 .. v22}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v7, v16

    .line 148
    .line 149
    const/16 v17, 0x1

    .line 150
    .line 151
    iget-boolean v8, v7, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 152
    .line 153
    if-eq v8, v6, :cond_6

    .line 154
    .line 155
    iput-boolean v6, v7, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 156
    .line 157
    invoke-virtual {v7}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 158
    .line 159
    .line 160
    :cond_6
    invoke-virtual {v1, v0, v5, v7}, Lׅ/jq;->А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-ne v5, v12, :cond_7

    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    goto :goto_4

    .line 168
    :cond_7
    invoke-virtual {v7}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    const/4 v12, 0x6

    .line 173
    if-le v8, v12, :cond_8

    .line 174
    .line 175
    invoke-virtual {v7, v14}, Lcom/maxmpz/dsp/data/Band;->Р(I)Z

    .line 176
    .line 177
    .line 178
    :cond_8
    aput-object v7, v4, v9

    .line 179
    .line 180
    add-int/lit8 v9, v9, 0x1

    .line 181
    .line 182
    const/4 v7, 0x1

    .line 183
    const/4 v8, 0x0

    .line 184
    const/4 v12, -0x1

    .line 185
    goto :goto_3

    .line 186
    :cond_9
    const/16 v17, 0x1

    .line 187
    .line 188
    :goto_4
    if-nez v4, :cond_a

    .line 189
    .line 190
    :goto_5
    goto/16 :goto_1

    .line 191
    .line 192
    :cond_a
    const/4 v0, 0x0

    .line 193
    invoke-virtual {v2, v0, v4}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 194
    .line 195
    .line 196
    iget-object v0, v2, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 197
    .line 198
    invoke-virtual {v0, v13}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 199
    .line 200
    .line 201
    iget-object v0, v2, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 202
    .line 203
    invoke-virtual {v0, v11}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 204
    .line 205
    .line 206
    move-object v0, v2

    .line 207
    goto/16 :goto_b

    .line 208
    .line 209
    :cond_b
    move-object/from16 v15, p0

    .line 210
    .line 211
    const/16 v17, 0x1

    .line 212
    .line 213
    const/4 v4, 0x5

    .line 214
    if-ge v3, v4, :cond_c

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_c
    const/16 v4, 0x10

    .line 218
    .line 219
    new-array v7, v4, [I

    .line 220
    .line 221
    new-array v4, v4, [F

    .line 222
    .line 223
    new-instance v18, Lcom/maxmpz/dsp/data/Band;

    .line 224
    .line 225
    const/16 v23, 0x1

    .line 226
    .line 227
    const/16 v24, 0x0

    .line 228
    .line 229
    const/16 v19, 0x0

    .line 230
    .line 231
    const/16 v20, 0x0

    .line 232
    .line 233
    const/16 v21, 0x0

    .line 234
    .line 235
    const-string v22, ""

    .line 236
    .line 237
    invoke-direct/range {v18 .. v24}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 238
    .line 239
    .line 240
    move-object/from16 v8, v18

    .line 241
    .line 242
    const/16 v12, 0x22

    .line 243
    .line 244
    invoke-static {v3, v12}, Ljava/lang/Math;->min(II)I

    .line 245
    .line 246
    .line 247
    move-result v3

    .line 248
    move-object v12, v4

    .line 249
    move v14, v5

    .line 250
    move-object v9, v7

    .line 251
    const/4 v2, 0x2

    .line 252
    const/4 v4, 0x0

    .line 253
    const/4 v5, 0x0

    .line 254
    const/4 v7, 0x0

    .line 255
    :goto_6
    if-ge v2, v3, :cond_11

    .line 256
    .line 257
    invoke-virtual {v1, v0, v14, v8}, Lׅ/jq;->А(Lׅ/r71;ILcom/maxmpz/dsp/data/Band;)I

    .line 258
    .line 259
    .line 260
    move-result v14

    .line 261
    const/4 v0, -0x1

    .line 262
    if-ne v14, v0, :cond_d

    .line 263
    .line 264
    goto :goto_5

    .line 265
    :cond_d
    invoke-virtual {v8}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    move/from16 v18, v0

    .line 270
    .line 271
    array-length v0, v9

    .line 272
    const/high16 v19, 0x3fe00000    # 1.75f

    .line 273
    .line 274
    if-ne v4, v0, :cond_e

    .line 275
    .line 276
    int-to-float v0, v4

    .line 277
    mul-float v0, v0, v19

    .line 278
    .line 279
    float-to-int v0, v0

    .line 280
    const/16 v1, 0x8

    .line 281
    .line 282
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    new-array v1, v0, [I

    .line 287
    .line 288
    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    move/from16 v20, v2

    .line 293
    .line 294
    const/4 v2, 0x0

    .line 295
    invoke-static {v9, v2, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 296
    .line 297
    .line 298
    move-object v9, v1

    .line 299
    goto :goto_7

    .line 300
    :cond_e
    move/from16 v20, v2

    .line 301
    .line 302
    move-object v1, v9

    .line 303
    :goto_7
    add-int/lit8 v0, v4, 0x1

    .line 304
    .line 305
    aput v18, v9, v4

    .line 306
    .line 307
    iget v2, v8, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 308
    .line 309
    array-length v4, v12

    .line 310
    if-ne v5, v4, :cond_f

    .line 311
    .line 312
    int-to-float v4, v5

    .line 313
    mul-float v4, v4, v19

    .line 314
    .line 315
    float-to-int v4, v4

    .line 316
    const/16 v9, 0x8

    .line 317
    .line 318
    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    new-array v9, v4, [F

    .line 323
    .line 324
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 325
    .line 326
    .line 327
    move-result v4

    .line 328
    move/from16 v18, v11

    .line 329
    .line 330
    const/4 v11, 0x0

    .line 331
    invoke-static {v12, v11, v9, v11, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 332
    .line 333
    .line 334
    move-object v12, v9

    .line 335
    goto :goto_8

    .line 336
    :cond_f
    move/from16 v18, v11

    .line 337
    .line 338
    const/4 v11, 0x0

    .line 339
    move-object v9, v12

    .line 340
    :goto_8
    add-int/lit8 v4, v5, 0x1

    .line 341
    .line 342
    aput v2, v12, v5

    .line 343
    .line 344
    invoke-virtual {v8}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    const/4 v5, -0x1

    .line 349
    if-lt v5, v2, :cond_10

    .line 350
    .line 351
    :goto_9
    return v11

    .line 352
    :cond_10
    iget-boolean v2, v8, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 353
    .line 354
    or-int/2addr v7, v2

    .line 355
    add-int/lit8 v2, v20, 0x1

    .line 356
    .line 357
    move v5, v4

    .line 358
    move-object v12, v9

    .line 359
    move/from16 v11, v18

    .line 360
    .line 361
    move v4, v0

    .line 362
    move-object v9, v1

    .line 363
    move-object/from16 v0, p3

    .line 364
    .line 365
    move-object/from16 v1, p4

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_11
    move/from16 v18, v11

    .line 369
    .line 370
    const/4 v11, 0x0

    .line 371
    move-object/from16 v0, p5

    .line 372
    .line 373
    if-lez v5, :cond_13

    .line 374
    .line 375
    move-object v3, v9

    .line 376
    move-object v4, v12

    .line 377
    move v1, v13

    .line 378
    move/from16 v2, v18

    .line 379
    .line 380
    invoke-virtual/range {v0 .. v6}, Lׅ/iq;->В(FF[I[FIZ)Z

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    if-eqz v1, :cond_13

    .line 385
    .line 386
    iget-object v1, v0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 387
    .line 388
    array-length v2, v1

    .line 389
    const/4 v8, 0x0

    .line 390
    :goto_a
    if-ge v8, v2, :cond_13

    .line 391
    .line 392
    aget-object v3, v1, v8

    .line 393
    .line 394
    iget-boolean v4, v3, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 395
    .line 396
    if-eqz v4, :cond_12

    .line 397
    .line 398
    invoke-virtual {v3, v7}, Lcom/maxmpz/dsp/data/Band;->К(Z)Z

    .line 399
    .line 400
    .line 401
    :cond_12
    add-int/lit8 v8, v8, 0x1

    .line 402
    .line 403
    goto :goto_a

    .line 404
    :cond_13
    :goto_b
    invoke-virtual {v0}, Lׅ/iq;->K()V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0, v10}, Lׅ/iq;->H(F)V

    .line 408
    .line 409
    .line 410
    return v17

    .line 411
    :cond_14
    move-object/from16 v15, p0

    .line 412
    .line 413
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 414
    .line 415
    const-string v1, "Failed requirement."

    .line 416
    .line 417
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    throw v0
.end method

.method public d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/oq;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iput-boolean v1, v0, Lׅ/oq;->B:Z

    .line 7
    .line 8
    iget-object v2, v0, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 9
    .line 10
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-object v2, v0, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 17
    .line 18
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 19
    .line 20
    .line 21
    iput-object v2, v0, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/s;->H:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lׅ/zz;

    .line 26
    .line 27
    iput-boolean v1, v0, Lׅ/zz;->B:Z

    .line 28
    .line 29
    iget-object v1, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Landroid/database/sqlite/SQLiteCursor;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Landroid/database/sqlite/SQLiteCursor;

    .line 39
    .line 40
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 41
    .line 42
    .line 43
    iput-object v2, v0, Lׅ/zz;->х:Ljava/lang/Object;

    .line 44
    .line 45
    iput-object v2, v0, Lׅ/zz;->В:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v2, v0, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 48
    .line 49
    return-void
.end method

.method public e(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/v8;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/lq;

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-boolean p1, v1, Lׅ/lq;->А:Z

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
    iget p1, v1, Lׅ/lq;->B:I

    .line 33
    .line 34
    add-int/lit8 p1, p1, 0x1

    .line 35
    .line 36
    iput p1, v1, Lׅ/lq;->B:I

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

.method public f()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/lq;

    .line 4
    .line 5
    iget v1, v0, Lׅ/lq;->В:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    add-int/2addr v1, v2

    .line 9
    iput v1, v0, Lׅ/lq;->В:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/s;->Х()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/v8;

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

.method public g(IJLׅ/q;Lׅ/vg;)I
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
    check-cast v0, Lׅ/bf1;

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
    invoke-virtual {v0}, Lׅ/bf1;->getYears()Lׅ/ki1;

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
    invoke-virtual {v0}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :pswitch_2
    invoke-virtual {v0}, Lׅ/bf1;->getComposers()Lׅ/wd1;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :pswitch_3
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :pswitch_4
    invoke-virtual {v0}, Lׅ/bf1;->getAlbumArtists()Lׅ/ad1;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_0

    .line 54
    :pswitch_5
    invoke-virtual {v0}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    goto :goto_0

    .line 59
    :pswitch_6
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    goto :goto_0

    .line 64
    :pswitch_7
    invoke-virtual {v0}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_0

    .line 69
    :pswitch_8
    invoke-virtual {v0}, Lׅ/bf1;->getAlbumsByArtist()Lׅ/jd1;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    goto :goto_0

    .line 74
    :pswitch_9
    invoke-virtual {v0}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_0

    .line 79
    :pswitch_a
    invoke-virtual {v0}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    goto :goto_0

    .line 84
    :pswitch_b
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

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
    iput-object v6, p4, Lׅ/q;->H:Lׅ/ff1;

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
    invoke-interface {v6}, Lׅ/ff1;->I0()Ljava/lang/String;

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
    invoke-interface {v6}, Lׅ/ff1;->K()Ljava/lang/String;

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
    check-cast v5, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 165
    .line 166
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-interface {v6, v5, v0, v4, p1}, Lׅ/ff1;->e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;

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
    invoke-virtual/range {v3 .. v9}, Lׅ/s;->h(Lׅ/vg;Lׅ/q;Landroid/database/Cursor;IJ)I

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

.method public h(Lׅ/vg;Lׅ/q;Landroid/database/Cursor;IJ)I
    .locals 29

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
    invoke-static {v4}, Lׅ/fk1;->С(Ljava/lang/String;)Z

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
    invoke-static {v14}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {v14}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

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
    const-string v9, "com.maxmpz.audioplayer"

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
    invoke-static/range {v24 .. v24}, Lׅ/tt0;->С(Landroid/content/Context;)Ljava/io/File;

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
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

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
    check-cast v4, Lׅ/gk1;

    .line 238
    .line 239
    iget-object v3, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 240
    .line 241
    move-object v5, v3

    .line 242
    check-cast v5, Lׅ/d12;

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
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/vg;Lׅ/gk1;Lׅ/d12;Ljava/lang/StringBuilder;Lׅ/n;)I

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
    goto/16 :goto_1d

    .line 261
    .line 262
    :goto_3
    iput-object v5, v4, Lׅ/q;->K:Ljava/lang/String;

    .line 263
    .line 264
    invoke-static {v15}, Lׅ/ww0;->k(I)Z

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
    sget-object v8, Lׅ/a20;->g:Lׅ/mt1;

    .line 272
    .line 273
    iget-boolean v8, v8, Lׅ/hh;->А:Z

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
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    iget-object v1, v4, Lׅ/q;->H:Lׅ/ff1;

    .line 313
    .line 314
    instance-of v1, v1, Lׅ/ie1;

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
    check-cast v1, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 342
    .line 343
    const/16 v6, 0x107

    .line 344
    .line 345
    invoke-virtual {v1, v5, v15, v6}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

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
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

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
    check-cast v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 368
    .line 369
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 370
    .line 371
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-eqz v1, :cond_f

    .line 376
    .line 377
    invoke-static {v5}, Lׅ/vp0;->m(Ljava/lang/String;)Ljava/lang/String;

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
    check-cast v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 387
    .line 388
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 389
    .line 390
    iput-object v1, v4, Lׅ/q;->р:Ljava/lang/String;

    .line 391
    .line 392
    :goto_9
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 395
    .line 396
    iget-object v8, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 397
    .line 398
    iput-object v8, v4, Lׅ/q;->Р:Ljava/lang/String;

    .line 399
    .line 400
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 401
    .line 402
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    check-cast v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 411
    .line 412
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 413
    .line 414
    goto :goto_a

    .line 415
    :cond_10
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 418
    .line 419
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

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
    iget-object v1, v4, Lׅ/q;->H:Lׅ/ff1;

    .line 453
    .line 454
    instance-of v3, v1, Lׅ/ie1;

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
    instance-of v7, v1, Lׅ/eg1;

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
    move-object/from16 v8, v23

    .line 485
    .line 486
    move-object/from16 v14, v24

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
    invoke-interface {v1}, Lׅ/ff1;->n0()Ljava/lang/String;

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
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    check-cast v5, Lׅ/eg1;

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
    move-object/from16 v14, v23

    .line 532
    .line 533
    move-object/from16 v23, v3

    .line 534
    .line 535
    move-object v3, v14

    .line 536
    move/from16 v27, v15

    .line 537
    .line 538
    move-object/from16 v14, v24

    .line 539
    .line 540
    const/4 v15, 0x1

    .line 541
    const/16 v24, 0x2

    .line 542
    .line 543
    const/16 v26, 0x0

    .line 544
    .line 545
    invoke-interface/range {v5 .. v11}, Lׅ/eg1;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    move-result-object v7

    .line 549
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 550
    .line 551
    .line 552
    move-result v6

    .line 553
    if-eqz v6, :cond_17

    .line 554
    .line 555
    :goto_11
    move-object v8, v3

    .line 556
    const/4 v7, 0x3

    .line 557
    :goto_12
    move-object v3, v2

    .line 558
    move-object v2, v4

    .line 559
    goto/16 :goto_16

    .line 560
    .line 561
    :cond_17
    invoke-interface {v5}, Lׅ/eg1;->r0()Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v5

    .line 565
    invoke-static {v14, v5, v7, v13}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 566
    .line 567
    .line 568
    move-result-object v5

    .line 569
    if-nez v5, :cond_18

    .line 570
    .line 571
    goto :goto_11

    .line 572
    :cond_18
    invoke-static {v5}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->В(Landroid/database/CharArrayBuffer;)J

    .line 573
    .line 574
    .line 575
    move-result-wide v8

    .line 576
    cmp-long v6, v8, v20

    .line 577
    .line 578
    if-gez v6, :cond_19

    .line 579
    .line 580
    const/4 v6, 0x4

    .line 581
    goto :goto_13

    .line 582
    :cond_19
    if-nez v6, :cond_1a

    .line 583
    .line 584
    sget-object v1, Lׅ/wg;->B:Landroid/graphics/Bitmap;

    .line 585
    .line 586
    iput-object v1, v4, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 587
    .line 588
    invoke-static {v5}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v1

    .line 592
    iput-object v1, v4, Lׅ/q;->о:Ljava/lang/String;

    .line 593
    .line 594
    move-object v8, v3

    .line 595
    const/4 v7, 0x2

    .line 596
    goto :goto_12

    .line 597
    :cond_1a
    invoke-static {v4, v5, v2, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/n;)I

    .line 598
    .line 599
    .line 600
    move-result v5

    .line 601
    if-eq v5, v15, :cond_1b

    .line 602
    .line 603
    const/4 v6, 0x4

    .line 604
    if-ne v5, v6, :cond_1c

    .line 605
    .line 606
    const/16 v18, 0x4

    .line 607
    .line 608
    :cond_1b
    move-object v8, v3

    .line 609
    move-object v3, v2

    .line 610
    move-object v2, v4

    .line 611
    goto :goto_15

    .line 612
    :cond_1c
    :goto_13
    instance-of v5, v1, Lׅ/tf1;

    .line 613
    .line 614
    if-eqz v5, :cond_1e

    .line 615
    .line 616
    iget-object v5, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 617
    .line 618
    check-cast v5, Landroid/content/Context;

    .line 619
    .line 620
    check-cast v1, Lׅ/tf1;

    .line 621
    .line 622
    iget-object v8, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 623
    .line 624
    check-cast v8, Landroid/database/CharArrayBuffer;

    .line 625
    .line 626
    iget-object v9, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 627
    .line 628
    check-cast v9, Lׅ/n;

    .line 629
    .line 630
    move-object v6, v2

    .line 631
    move-object v2, v1

    .line 632
    move-object v1, v5

    .line 633
    move-object v5, v6

    .line 634
    move-object v6, v8

    .line 635
    move-object v8, v3

    .line 636
    move-object v3, v6

    .line 637
    move-object v6, v9

    .line 638
    const/16 v18, 0x4

    .line 639
    .line 640
    invoke-static/range {v1 .. v7}, Lׅ/s;->q(Landroid/content/Context;Lׅ/tf1;Landroid/database/CharArrayBuffer;Lׅ/q;Lׅ/vg;Lׅ/n;Ljava/lang/CharSequence;)I

    .line 641
    .line 642
    .line 643
    move-result v1

    .line 644
    move-object v2, v4

    .line 645
    move-object v3, v5

    .line 646
    if-eqz v1, :cond_1d

    .line 647
    .line 648
    move v7, v1

    .line 649
    goto :goto_16

    .line 650
    :cond_1d
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v1

    .line 654
    iput-object v1, v2, Lׅ/q;->p:Ljava/lang/String;

    .line 655
    .line 656
    goto :goto_14

    .line 657
    :cond_1e
    move-object v8, v3

    .line 658
    const/16 v18, 0x4

    .line 659
    .line 660
    move-object v3, v2

    .line 661
    move-object v2, v4

    .line 662
    :goto_14
    const/4 v7, 0x0

    .line 663
    goto :goto_16

    .line 664
    :goto_15
    move v7, v5

    .line 665
    :goto_16
    const/4 v1, 0x3

    .line 666
    if-eqz v7, :cond_1f

    .line 667
    .line 668
    if-eq v7, v1, :cond_1f

    .line 669
    .line 670
    return v7

    .line 671
    :cond_1f
    iget-object v4, v2, Lׅ/q;->H:Lׅ/ff1;

    .line 672
    .line 673
    instance-of v5, v4, Lׅ/mf1;

    .line 674
    .line 675
    if-eqz v5, :cond_20

    .line 676
    .line 677
    if-eq v7, v1, :cond_20

    .line 678
    .line 679
    if-nez v25, :cond_20

    .line 680
    .line 681
    check-cast v4, Lׅ/mf1;

    .line 682
    .line 683
    invoke-interface {v4}, Lׅ/mf1;->t0()Z

    .line 684
    .line 685
    .line 686
    move-result v1

    .line 687
    if-eqz v1, :cond_20

    .line 688
    .line 689
    return v26

    .line 690
    :cond_20
    iget-object v1, v0, Lׅ/s;->А:Ljava/lang/Object;

    .line 691
    .line 692
    check-cast v1, Lׅ/bf1;

    .line 693
    .line 694
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 695
    .line 696
    .line 697
    move-result-object v1

    .line 698
    iput-object v1, v2, Lׅ/q;->H:Lׅ/ff1;

    .line 699
    .line 700
    iput-object v8, v2, Lׅ/q;->P:Ljava/lang/String;

    .line 701
    .line 702
    goto :goto_17

    .line 703
    :cond_21
    move-object v3, v2

    .line 704
    move-object v2, v4

    .line 705
    move-object/from16 v23, v5

    .line 706
    .line 707
    move-object v11, v10

    .line 708
    move/from16 v27, v15

    .line 709
    .line 710
    move-object/from16 v14, v24

    .line 711
    .line 712
    const/4 v15, 0x1

    .line 713
    const/16 v24, 0x2

    .line 714
    .line 715
    const/16 v26, 0x0

    .line 716
    .line 717
    const/4 v7, 0x0

    .line 718
    :goto_17
    if-eqz v23, :cond_32

    .line 719
    .line 720
    and-int/lit8 v1, v16, 0x2

    .line 721
    .line 722
    if-eqz v1, :cond_22

    .line 723
    .line 724
    const/16 v16, 0x1

    .line 725
    .line 726
    goto :goto_18

    .line 727
    :cond_22
    const/16 v16, 0x0

    .line 728
    .line 729
    :goto_18
    iget-object v1, v2, Lׅ/q;->H:Lׅ/ff1;

    .line 730
    .line 731
    check-cast v1, Lׅ/ie1;

    .line 732
    .line 733
    iget-object v5, v2, Lׅ/q;->р:Ljava/lang/String;

    .line 734
    .line 735
    iget-object v6, v2, Lׅ/q;->Р:Ljava/lang/String;

    .line 736
    .line 737
    iget-object v7, v2, Lׅ/q;->P:Ljava/lang/String;

    .line 738
    .line 739
    move-object v10, v11

    .line 740
    move-object/from16 v8, v23

    .line 741
    .line 742
    move/from16 v9, v27

    .line 743
    .line 744
    const/4 v1, 0x0

    .line 745
    const/4 v11, 0x4

    .line 746
    invoke-static/range {v5 .. v10}, Lׅ/th;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 747
    .line 748
    .line 749
    move-result-object v10

    .line 750
    invoke-static {v10}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 751
    .line 752
    .line 753
    move-result v4

    .line 754
    if-eqz v4, :cond_23

    .line 755
    .line 756
    :goto_19
    const/4 v4, 0x3

    .line 757
    goto/16 :goto_1c

    .line 758
    .line 759
    :cond_23
    const-string v4, "selected_aa"

    .line 760
    .line 761
    invoke-static {v14, v4, v10, v13}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 762
    .line 763
    .line 764
    move-result-object v4

    .line 765
    if-nez v4, :cond_24

    .line 766
    .line 767
    goto :goto_19

    .line 768
    :cond_24
    invoke-static {v4}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->В(Landroid/database/CharArrayBuffer;)J

    .line 769
    .line 770
    .line 771
    move-result-wide v5

    .line 772
    cmp-long v7, v5, v20

    .line 773
    .line 774
    if-gez v7, :cond_25

    .line 775
    .line 776
    goto :goto_1a

    .line 777
    :cond_25
    if-nez v7, :cond_26

    .line 778
    .line 779
    sget-object v1, Lׅ/wg;->B:Landroid/graphics/Bitmap;

    .line 780
    .line 781
    iput-object v1, v2, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 782
    .line 783
    invoke-static {v4}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v1

    .line 787
    iput-object v1, v2, Lׅ/q;->о:Ljava/lang/String;

    .line 788
    .line 789
    const/4 v4, 0x2

    .line 790
    goto/16 :goto_1c

    .line 791
    .line 792
    :cond_26
    invoke-static {v2, v4, v3, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/n;)I

    .line 793
    .line 794
    .line 795
    move-result v4

    .line 796
    if-eq v4, v15, :cond_30

    .line 797
    .line 798
    if-ne v4, v11, :cond_27

    .line 799
    .line 800
    goto/16 :goto_1c

    .line 801
    .line 802
    :cond_27
    :goto_1a
    if-eqz v19, :cond_29

    .line 803
    .line 804
    invoke-interface {v12, v2, v8}, Lׅ/n;->В(Lׅ/q;Ljava/lang/String;)Z

    .line 805
    .line 806
    .line 807
    move-result v4

    .line 808
    if-eqz v4, :cond_28

    .line 809
    .line 810
    iput-object v8, v2, Lׅ/q;->о:Ljava/lang/String;

    .line 811
    .line 812
    const/4 v4, 0x4

    .line 813
    goto/16 :goto_1c

    .line 814
    .line 815
    :cond_28
    invoke-virtual {v0, v8, v9, v3}, Lׅ/s;->о(Ljava/lang/String;ILׅ/vg;)Landroid/graphics/Bitmap;

    .line 816
    .line 817
    .line 818
    move-result-object v4

    .line 819
    if-eqz v4, :cond_29

    .line 820
    .line 821
    invoke-virtual {v4, v1}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 822
    .line 823
    .line 824
    iput-object v4, v2, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 825
    .line 826
    iput-object v8, v2, Lׅ/q;->о:Ljava/lang/String;

    .line 827
    .line 828
    const/4 v4, 0x1

    .line 829
    goto/16 :goto_1c

    .line 830
    .line 831
    :cond_29
    const-string v4, "album_art"

    .line 832
    .line 833
    invoke-static {v14, v4, v10, v13}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 834
    .line 835
    .line 836
    move-result-object v8

    .line 837
    if-eqz v8, :cond_2e

    .line 838
    .line 839
    sget-object v4, Lׅ/p20;->D:Lׅ/mt1;

    .line 840
    .line 841
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 842
    .line 843
    if-eqz v4, :cond_2c

    .line 844
    .line 845
    invoke-static {v2, v8, v3, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/n;)I

    .line 846
    .line 847
    .line 848
    move-result v4

    .line 849
    if-eq v4, v15, :cond_30

    .line 850
    .line 851
    if-ne v4, v11, :cond_2a

    .line 852
    .line 853
    goto/16 :goto_1c

    .line 854
    .line 855
    :cond_2a
    iget-object v4, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 856
    .line 857
    check-cast v4, Landroid/content/Context;

    .line 858
    .line 859
    iget-object v5, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 860
    .line 861
    check-cast v5, Lׅ/gk1;

    .line 862
    .line 863
    iget-object v6, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 864
    .line 865
    check-cast v6, Lׅ/d12;

    .line 866
    .line 867
    iget-object v7, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 868
    .line 869
    check-cast v7, Lׅ/n;

    .line 870
    .line 871
    move-object v1, v4

    .line 872
    move-object v4, v5

    .line 873
    move-object v5, v6

    .line 874
    move-object/from16 v6, v22

    .line 875
    .line 876
    const/16 v26, 0x0

    .line 877
    .line 878
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/vg;Lׅ/gk1;Lׅ/d12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 879
    .line 880
    .line 881
    move-result v4

    .line 882
    if-eq v4, v15, :cond_30

    .line 883
    .line 884
    if-ne v4, v11, :cond_2b

    .line 885
    .line 886
    goto :goto_1c

    .line 887
    :cond_2b
    move-object/from16 v2, p2

    .line 888
    .line 889
    goto :goto_1b

    .line 890
    :cond_2c
    move-object/from16 v6, v22

    .line 891
    .line 892
    const/16 v26, 0x0

    .line 893
    .line 894
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 895
    .line 896
    check-cast v1, Landroid/content/Context;

    .line 897
    .line 898
    iget-object v2, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 899
    .line 900
    move-object v4, v2

    .line 901
    check-cast v4, Lׅ/gk1;

    .line 902
    .line 903
    iget-object v2, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 904
    .line 905
    move-object v5, v2

    .line 906
    check-cast v5, Lׅ/d12;

    .line 907
    .line 908
    iget-object v2, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 909
    .line 910
    move-object v7, v2

    .line 911
    check-cast v7, Lׅ/n;

    .line 912
    .line 913
    move-object/from16 v3, p1

    .line 914
    .line 915
    move-object/from16 v2, p2

    .line 916
    .line 917
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/vg;Lׅ/gk1;Lׅ/d12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 918
    .line 919
    .line 920
    move-result v4

    .line 921
    if-eq v4, v15, :cond_30

    .line 922
    .line 923
    if-ne v4, v11, :cond_2d

    .line 924
    .line 925
    goto :goto_1c

    .line 926
    :cond_2d
    invoke-static {v2, v8, v3, v12}, Lׅ/s;->К(Lׅ/q;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/n;)I

    .line 927
    .line 928
    .line 929
    move-result v4

    .line 930
    if-eq v4, v15, :cond_30

    .line 931
    .line 932
    if-ne v4, v11, :cond_2f

    .line 933
    .line 934
    goto :goto_1c

    .line 935
    :cond_2e
    move-object/from16 v6, v22

    .line 936
    .line 937
    const/16 v26, 0x0

    .line 938
    .line 939
    iget-object v1, v0, Lׅ/s;->B:Ljava/lang/Object;

    .line 940
    .line 941
    check-cast v1, Landroid/content/Context;

    .line 942
    .line 943
    iget-object v4, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 944
    .line 945
    check-cast v4, Lׅ/gk1;

    .line 946
    .line 947
    iget-object v5, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 948
    .line 949
    check-cast v5, Lׅ/d12;

    .line 950
    .line 951
    iget-object v7, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 952
    .line 953
    check-cast v7, Lׅ/n;

    .line 954
    .line 955
    invoke-static/range {v1 .. v7}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/vg;Lׅ/gk1;Lׅ/d12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 956
    .line 957
    .line 958
    move-result v4

    .line 959
    if-eq v4, v15, :cond_30

    .line 960
    .line 961
    if-ne v4, v11, :cond_2f

    .line 962
    .line 963
    goto :goto_1c

    .line 964
    :cond_2f
    :goto_1b
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v1

    .line 968
    iput-object v1, v2, Lׅ/q;->p:Ljava/lang/String;

    .line 969
    .line 970
    const/4 v4, 0x0

    .line 971
    :cond_30
    :goto_1c
    if-nez v4, :cond_31

    .line 972
    .line 973
    if-eqz v16, :cond_31

    .line 974
    .line 975
    goto/16 :goto_2

    .line 976
    .line 977
    :goto_1d
    return v17

    .line 978
    :cond_31
    return v4

    .line 979
    :cond_32
    return v7
.end method

.method public i(JZ)J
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
    check-cast p1, Lׅ/oq;

    .line 16
    .line 17
    iget-object p2, p1, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;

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
    invoke-static {p2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p1, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;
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
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 72
    .line 73
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    move-object v1, p2

    .line 77
    check-cast v1, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 78
    .line 79
    iget-object p2, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p2, Lׅ/bf1;

    .line 82
    .line 83
    invoke-virtual {p2}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2}, Lׅ/ge;->z0()Landroid/net/Uri;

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
    sget-object v3, Lׅ/zz;->y:[Ljava/lang/String;

    .line 111
    .line 112
    const-string v4, "eq_preset_songs.file_id=?"

    .line 113
    .line 114
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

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
    iget-object v1, p1, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 132
    .line 133
    if-eq v1, p2, :cond_2

    .line 134
    .line 135
    iget-boolean v2, p1, Lׅ/oq;->B:Z

    .line 136
    .line 137
    if-nez v2, :cond_2

    .line 138
    .line 139
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 140
    .line 141
    .line 142
    iput-object v0, p1, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 143
    .line 144
    :cond_2
    if-eqz p2, :cond_3

    .line 145
    .line 146
    invoke-static {p2, p3}, Lׅ/mr;->с(Landroid/database/Cursor;Z)J

    .line 147
    .line 148
    .line 149
    move-result-wide v0

    .line 150
    goto :goto_3

    .line 151
    :cond_3
    const-wide/16 v0, 0x0

    .line 152
    .line 153
    :goto_3
    iget-object p1, p1, Lׅ/oq;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 154
    .line 155
    if-eqz p2, :cond_4

    .line 156
    .line 157
    if-ne p2, p1, :cond_4

    .line 158
    .line 159
    invoke-interface {p2}, Landroid/database/Cursor;->deactivate()V

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_4
    invoke-static {p2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 164
    .line 165
    .line 166
    :goto_4
    return-wide v0
.end method

.method public j()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/mq;

    .line 4
    .line 5
    iget v2, v0, Lׅ/mq;->А:I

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
    iget-wide v2, v0, Lׅ/mq;->В:J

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
    invoke-static {v2}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v10, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v7, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 38
    .line 39
    iget-object v2, p0, Lׅ/s;->А:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lׅ/bf1;

    .line 42
    .line 43
    invoke-virtual {v2}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    iget-wide v2, v0, Lׅ/mq;->В:J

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
    invoke-direct/range {v7 .. v12}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lׅ/s71;

    .line 66
    .line 67
    new-instance v2, Lׅ/yz;

    .line 68
    .line 69
    const/4 v3, 0x7

    .line 70
    invoke-direct {v2, v3, v4, v5}, Lׅ/yz;-><init>(IJ)V

    .line 71
    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    const v4, 0x7f0d00ff

    .line 75
    .line 76
    .line 77
    invoke-direct {v0, v4, v2, v3}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, v7, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 81
    .line 82
    iget-object v0, p0, Lׅ/s;->Н:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method

.method public k()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/lq;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/oq;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/s;->y:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lׅ/mq;

    .line 12
    .line 13
    iget-wide v3, v2, Lׅ/mq;->В:J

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
    check-cast v3, Lׅ/v8;

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 28
    .line 29
    .line 30
    iget-wide v3, v2, Lׅ/mq;->В:J

    .line 31
    .line 32
    iget-wide v5, v1, Lׅ/oq;->X:J

    .line 33
    .line 34
    cmp-long v7, v3, v5

    .line 35
    .line 36
    if-nez v7, :cond_1

    .line 37
    .line 38
    iget v5, v0, Lׅ/lq;->B:I

    .line 39
    .line 40
    iget v6, v1, Lׅ/oq;->x:I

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
    check-cast v5, Lׅ/jq;

    .line 48
    .line 49
    iget-object v6, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v6, Lׅ/t11;

    .line 52
    .line 53
    iget-object v6, v6, Lׅ/t11;->P:Lׅ/hq;

    .line 54
    .line 55
    invoke-virtual {v5, v6}, Lׅ/jq;->Х(Lׅ/iq;)Lׅ/r71;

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
    check-cast v3, Lcom/maxmpz/widget/MsgBus;

    .line 68
    .line 69
    const v6, 0x7f0d0468

    .line 70
    .line 71
    .line 72
    invoke-interface {v3, v6, v7, v4, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget v0, v0, Lׅ/lq;->B:I

    .line 76
    .line 77
    iput v0, v1, Lׅ/oq;->x:I

    .line 78
    .line 79
    iget-wide v2, v2, Lׅ/mq;->В:J

    .line 80
    .line 81
    iput-wide v2, v1, Lׅ/oq;->X:J

    .line 82
    .line 83
    iput-object v5, v1, Lׅ/oq;->Х:Ljava/lang/Object;

    .line 84
    .line 85
    return-void
.end method

.method public l()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/t11;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->у:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/lq;

    .line 8
    .line 9
    iget v2, v1, Lׅ/lq;->В:I

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lׅ/oq;

    .line 14
    .line 15
    iget v4, v3, Lׅ/oq;->y:I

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
    iget-boolean v2, v0, Lׅ/t11;->р:Z

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-boolean v2, v0, Lׅ/t11;->О:Z

    .line 29
    .line 30
    sget-object v4, Lׅ/kq;->H:Lׅ/zh0;

    .line 31
    .line 32
    invoke-virtual {v4, v2}, Lׅ/hh;->у(Z)V

    .line 33
    .line 34
    .line 35
    iget-boolean v2, v0, Lׅ/t11;->p:Z

    .line 36
    .line 37
    sget-object v4, Lׅ/kq;->Р:Lׅ/zh0;

    .line 38
    .line 39
    invoke-virtual {v4, v2}, Lׅ/hh;->у(Z)V

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-virtual {v0}, Lׅ/t11;->g()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    sget-object v4, Lׅ/kq;->p:Lׅ/zh0;

    .line 47
    .line 48
    invoke-virtual {v4, v2}, Lׅ/hh;->у(Z)V

    .line 49
    .line 50
    .line 51
    iget-wide v4, v3, Lׅ/oq;->у:J

    .line 52
    .line 53
    sget-object v2, Lׅ/kq;->р:Lׅ/di0;

    .line 54
    .line 55
    invoke-virtual {v2, v4, v5}, Lׅ/gn0;->у(J)V

    .line 56
    .line 57
    .line 58
    iget-boolean v2, v1, Lׅ/lq;->А:Z

    .line 59
    .line 60
    sget-object v4, Lׅ/kq;->o:Lׅ/zh0;

    .line 61
    .line 62
    invoke-virtual {v4, v2}, Lׅ/hh;->у(Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/t11;->H()F

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    sget-object v4, Lׅ/kq;->О:Lׅ/ai0;

    .line 70
    .line 71
    invoke-virtual {v4, v2}, Lׅ/i40;->у(F)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lׅ/t11;->h()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    sget-object v4, Lׅ/kq;->о:Lׅ/zh0;

    .line 79
    .line 80
    invoke-virtual {v4, v2}, Lׅ/hh;->у(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/t11;->A()F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    sget-object v2, Lׅ/kq;->O:Lׅ/ai0;

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Lׅ/i40;->у(F)V

    .line 90
    .line 91
    .line 92
    sget-object v0, Lׅ/kq;->Н:Lׅ/kq;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    invoke-virtual {v0, v2}, Lׅ/m30;->c(Z)V

    .line 96
    .line 97
    .line 98
    iget v0, v1, Lׅ/lq;->В:I

    .line 99
    .line 100
    iput v0, v3, Lׅ/oq;->y:I

    .line 101
    .line 102
    return-void
.end method

.method public n(Z)V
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
    check-cast v3, Lׅ/k10;

    .line 19
    .line 20
    iput-boolean p1, v3, Lׅ/k10;->A:Z

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public o(ZZJILjava/lang/String;JZZ)V
    .locals 19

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
    check-cast v2, Lׅ/t11;

    .line 12
    .line 13
    invoke-virtual {v2}, Lׅ/t11;->c()V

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
    check-cast v2, Lׅ/oq;

    .line 26
    .line 27
    iget-wide v3, v2, Lׅ/oq;->х:J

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
    iput-wide v8, v2, Lׅ/oq;->х:J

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
    invoke-static {v0}, Lׅ/cz0;->у(I)Z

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
    check-cast v3, Lׅ/oq;

    .line 55
    .line 56
    iget v4, v3, Lׅ/oq;->К:I

    .line 57
    .line 58
    if-ne v0, v4, :cond_2

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/oq;->K:Ljava/lang/String;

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
    check-cast v3, Lׅ/oq;

    .line 71
    .line 72
    iput v0, v3, Lׅ/oq;->К:I

    .line 73
    .line 74
    iput-object v7, v3, Lׅ/oq;->K:Ljava/lang/String;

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
    if-nez p1, :cond_5

    .line 80
    .line 81
    if-eqz v15, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    const/16 v16, 0x0

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    :goto_2
    const/16 v16, 0x1

    .line 88
    .line 89
    :goto_3
    iget-object v3, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 90
    .line 91
    monitor-enter v3

    .line 92
    :try_start_0
    iget-object v4, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v4, Lׅ/t11;

    .line 95
    .line 96
    iget-object v4, v4, Lׅ/t11;->P:Lׅ/hq;

    .line 97
    .line 98
    invoke-virtual {v4}, Lׅ/iq;->К()Z

    .line 99
    .line 100
    .line 101
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_c

    .line 102
    monitor-exit v3

    .line 103
    if-eqz p9, :cond_8

    .line 104
    .line 105
    iget-object v3, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v3, Lׅ/oq;

    .line 108
    .line 109
    cmp-long v5, p3, v12

    .line 110
    .line 111
    if-nez v5, :cond_7

    .line 112
    .line 113
    if-eqz v4, :cond_6

    .line 114
    .line 115
    iget-wide v5, v3, Lׅ/oq;->А:J

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_6
    iget-wide v5, v3, Lׅ/oq;->A:J

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_7
    move-wide/from16 v5, p3

    .line 122
    .line 123
    :goto_4
    iput-wide v5, v3, Lׅ/oq;->у:J

    .line 124
    .line 125
    :cond_8
    cmp-long v3, p3, v12

    .line 126
    .line 127
    if-eqz v3, :cond_c

    .line 128
    .line 129
    if-nez v16, :cond_a

    .line 130
    .line 131
    if-eqz v2, :cond_9

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_9
    const/4 v2, 0x0

    .line 135
    :goto_5
    move/from16 v3, p2

    .line 136
    .line 137
    move/from16 v6, p10

    .line 138
    .line 139
    move v10, v4

    .line 140
    move-wide/from16 v4, p3

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_a
    :goto_6
    const/4 v2, 0x1

    .line 144
    goto :goto_5

    .line 145
    :goto_7
    :try_start_1
    invoke-virtual/range {v1 .. v6}, Lׅ/s;->С(ZZJZ)Z

    .line 146
    .line 147
    .line 148
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 149
    if-eqz v2, :cond_b

    .line 150
    .line 151
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v0, Lׅ/t11;

    .line 154
    .line 155
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 156
    .line 157
    .line 158
    if-eqz v15, :cond_1f

    .line 159
    .line 160
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 161
    .line 162
    monitor-enter v2

    .line 163
    :try_start_2
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Lׅ/mq;

    .line 166
    .line 167
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 168
    .line 169
    monitor-exit v2

    .line 170
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 171
    .line 172
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v3, Landroid/content/Context;

    .line 175
    .line 176
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v4, Lׅ/oq;

    .line 179
    .line 180
    iget v5, v4, Lׅ/oq;->К:I

    .line 181
    .line 182
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :catchall_0
    move-exception v0

    .line 189
    monitor-exit v2

    .line 190
    throw v0

    .line 191
    :cond_b
    if-nez p1, :cond_d

    .line 192
    .line 193
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v0, Lׅ/t11;

    .line 196
    .line 197
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 198
    .line 199
    .line 200
    if-eqz v15, :cond_1f

    .line 201
    .line 202
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 203
    .line 204
    monitor-enter v2

    .line 205
    :try_start_3
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lׅ/mq;

    .line 208
    .line 209
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 210
    .line 211
    monitor-exit v2

    .line 212
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 213
    .line 214
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v3, Landroid/content/Context;

    .line 217
    .line 218
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v4, Lׅ/oq;

    .line 221
    .line 222
    iget v5, v4, Lׅ/oq;->К:I

    .line 223
    .line 224
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :catchall_1
    move-exception v0

    .line 231
    monitor-exit v2

    .line 232
    throw v0

    .line 233
    :catchall_2
    move-exception v0

    .line 234
    goto/16 :goto_e

    .line 235
    .line 236
    :cond_c
    move v10, v4

    .line 237
    :cond_d
    :try_start_4
    iget-object v2, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v2, Lׅ/oq;

    .line 240
    .line 241
    iget-wide v2, v2, Lׅ/oq;->у:J

    .line 242
    .line 243
    cmp-long v4, v2, v12

    .line 244
    .line 245
    if-eqz v4, :cond_e

    .line 246
    .line 247
    const/16 v17, 0x1

    .line 248
    .line 249
    goto :goto_8

    .line 250
    :cond_e
    const/16 v17, 0x0

    .line 251
    .line 252
    :goto_8
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v2, Lׅ/mq;

    .line 255
    .line 256
    iget-wide v2, v2, Lׅ/mq;->В:J

    .line 257
    .line 258
    cmp-long v4, v2, v12

    .line 259
    .line 260
    if-eqz v4, :cond_f

    .line 261
    .line 262
    const/16 v18, 0x1

    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_f
    const/16 v18, 0x0

    .line 266
    .line 267
    :goto_9
    if-eqz v14, :cond_11

    .line 268
    .line 269
    const-wide/16 v2, -0x3

    .line 270
    .line 271
    cmp-long v4, v8, v2

    .line 272
    .line 273
    if-eqz v4, :cond_11

    .line 274
    .line 275
    if-eqz v18, :cond_10

    .line 276
    .line 277
    if-eqz p1, :cond_11

    .line 278
    .line 279
    if-nez v17, :cond_11

    .line 280
    .line 281
    :cond_10
    invoke-virtual {v1, v8, v9, v10}, Lׅ/s;->i(JZ)J

    .line 282
    .line 283
    .line 284
    move-result-wide v4

    .line 285
    cmp-long v2, v4, v12

    .line 286
    .line 287
    if-eqz v2, :cond_11

    .line 288
    .line 289
    const/4 v2, 0x1

    .line 290
    move/from16 v3, p2

    .line 291
    .line 292
    move/from16 v6, p10

    .line 293
    .line 294
    invoke-virtual/range {v1 .. v6}, Lׅ/s;->С(ZZJZ)Z

    .line 295
    .line 296
    .line 297
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 298
    if-eqz v2, :cond_11

    .line 299
    .line 300
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 301
    .line 302
    check-cast v0, Lׅ/t11;

    .line 303
    .line 304
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 305
    .line 306
    .line 307
    if-eqz v15, :cond_1f

    .line 308
    .line 309
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 310
    .line 311
    monitor-enter v2

    .line 312
    :try_start_5
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast v0, Lׅ/mq;

    .line 315
    .line 316
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 317
    .line 318
    monitor-exit v2

    .line 319
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 320
    .line 321
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v3, Landroid/content/Context;

    .line 324
    .line 325
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v4, Lׅ/oq;

    .line 328
    .line 329
    iget v5, v4, Lׅ/oq;->К:I

    .line 330
    .line 331
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 332
    .line 333
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :catchall_3
    move-exception v0

    .line 338
    monitor-exit v2

    .line 339
    throw v0

    .line 340
    :cond_11
    if-nez v15, :cond_14

    .line 341
    .line 342
    if-eqz v18, :cond_14

    .line 343
    .line 344
    if-eqz p1, :cond_12

    .line 345
    .line 346
    if-eqz v17, :cond_14

    .line 347
    .line 348
    :cond_12
    :try_start_6
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v2, Lׅ/mq;

    .line 351
    .line 352
    iget-object v2, v2, Lׅ/mq;->Х:Lׅ/nq;

    .line 353
    .line 354
    sget-object v3, Lׅ/nq;->A:Lׅ/nq;

    .line 355
    .line 356
    if-eq v2, v3, :cond_13

    .line 357
    .line 358
    goto :goto_a

    .line 359
    :cond_13
    move/from16 v2, v16

    .line 360
    .line 361
    goto :goto_b

    .line 362
    :cond_14
    :goto_a
    iget-object v2, v1, Lׅ/s;->H:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v2, Lׅ/zz;

    .line 365
    .line 366
    invoke-virtual {v2, v7, v0, v10}, Lׅ/zz;->B(Ljava/lang/String;IZ)J

    .line 367
    .line 368
    .line 369
    move-result-wide v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 370
    cmp-long v0, v2, v12

    .line 371
    .line 372
    if-eqz v0, :cond_13

    .line 373
    .line 374
    move/from16 p5, p2

    .line 375
    .line 376
    move/from16 p8, p10

    .line 377
    .line 378
    move-object/from16 p3, v1

    .line 379
    .line 380
    move-wide/from16 p6, v2

    .line 381
    .line 382
    move/from16 p4, v16

    .line 383
    .line 384
    :try_start_7
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 385
    .line 386
    .line 387
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 388
    move/from16 v2, p4

    .line 389
    .line 390
    if-eqz v0, :cond_15

    .line 391
    .line 392
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast v0, Lׅ/t11;

    .line 395
    .line 396
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 397
    .line 398
    .line 399
    if-eqz v15, :cond_1f

    .line 400
    .line 401
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 402
    .line 403
    monitor-enter v2

    .line 404
    :try_start_8
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast v0, Lׅ/mq;

    .line 407
    .line 408
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 409
    .line 410
    monitor-exit v2

    .line 411
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 412
    .line 413
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 414
    .line 415
    check-cast v3, Landroid/content/Context;

    .line 416
    .line 417
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 418
    .line 419
    check-cast v4, Lׅ/oq;

    .line 420
    .line 421
    iget v5, v4, Lׅ/oq;->К:I

    .line 422
    .line 423
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 424
    .line 425
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    return-void

    .line 429
    :catchall_4
    move-exception v0

    .line 430
    monitor-exit v2

    .line 431
    throw v0

    .line 432
    :catchall_5
    move-exception v0

    .line 433
    move-object/from16 v1, p3

    .line 434
    .line 435
    goto/16 :goto_e

    .line 436
    .line 437
    :cond_15
    :goto_b
    if-eqz v18, :cond_18

    .line 438
    .line 439
    :try_start_9
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 440
    .line 441
    check-cast v0, Lׅ/mq;

    .line 442
    .line 443
    iget-object v3, v0, Lׅ/mq;->Х:Lׅ/nq;

    .line 444
    .line 445
    sget-object v4, Lׅ/nq;->X:Lׅ/nq;

    .line 446
    .line 447
    if-eq v3, v4, :cond_18

    .line 448
    .line 449
    if-nez v2, :cond_16

    .line 450
    .line 451
    if-eqz p2, :cond_17

    .line 452
    .line 453
    :cond_16
    iget-wide v3, v0, Lׅ/mq;->В:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 454
    .line 455
    move/from16 p5, p2

    .line 456
    .line 457
    move/from16 p8, p10

    .line 458
    .line 459
    move-object/from16 p3, v1

    .line 460
    .line 461
    move/from16 p4, v2

    .line 462
    .line 463
    move-wide/from16 p6, v3

    .line 464
    .line 465
    :try_start_a
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 466
    .line 467
    .line 468
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 469
    move-object/from16 v1, p3

    .line 470
    .line 471
    if-eqz v0, :cond_17

    .line 472
    .line 473
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 474
    .line 475
    check-cast v0, Lׅ/t11;

    .line 476
    .line 477
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 478
    .line 479
    .line 480
    if-eqz v15, :cond_1f

    .line 481
    .line 482
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 483
    .line 484
    monitor-enter v2

    .line 485
    :try_start_b
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 486
    .line 487
    check-cast v0, Lׅ/mq;

    .line 488
    .line 489
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 490
    .line 491
    monitor-exit v2

    .line 492
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 493
    .line 494
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 495
    .line 496
    check-cast v3, Landroid/content/Context;

    .line 497
    .line 498
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 499
    .line 500
    check-cast v4, Lׅ/oq;

    .line 501
    .line 502
    iget v5, v4, Lׅ/oq;->К:I

    .line 503
    .line 504
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 505
    .line 506
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    return-void

    .line 510
    :catchall_6
    move-exception v0

    .line 511
    monitor-exit v2

    .line 512
    throw v0

    .line 513
    :cond_17
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 514
    .line 515
    check-cast v0, Lׅ/t11;

    .line 516
    .line 517
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 518
    .line 519
    .line 520
    if-eqz v15, :cond_1f

    .line 521
    .line 522
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 523
    .line 524
    monitor-enter v2

    .line 525
    :try_start_c
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 526
    .line 527
    check-cast v0, Lׅ/mq;

    .line 528
    .line 529
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 530
    .line 531
    monitor-exit v2

    .line 532
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 533
    .line 534
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 535
    .line 536
    check-cast v3, Landroid/content/Context;

    .line 537
    .line 538
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 539
    .line 540
    check-cast v4, Lׅ/oq;

    .line 541
    .line 542
    iget v5, v4, Lׅ/oq;->К:I

    .line 543
    .line 544
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 545
    .line 546
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    return-void

    .line 550
    :catchall_7
    move-exception v0

    .line 551
    monitor-exit v2

    .line 552
    throw v0

    .line 553
    :cond_18
    :try_start_d
    iget-object v3, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 554
    .line 555
    monitor-enter v3
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 556
    :try_start_e
    invoke-virtual {v1}, Lׅ/s;->р()J

    .line 557
    .line 558
    .line 559
    move-result-wide v4

    .line 560
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 561
    .line 562
    check-cast v0, Lׅ/oq;

    .line 563
    .line 564
    iget-wide v6, v0, Lׅ/oq;->у:J
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 565
    .line 566
    cmp-long v0, v6, v12

    .line 567
    .line 568
    if-eqz v0, :cond_19

    .line 569
    .line 570
    move-wide v4, v6

    .line 571
    :cond_19
    cmp-long v0, v4, v12

    .line 572
    .line 573
    if-eqz v0, :cond_1a

    .line 574
    .line 575
    move/from16 p5, p2

    .line 576
    .line 577
    move/from16 p8, p10

    .line 578
    .line 579
    move-object/from16 p3, v1

    .line 580
    .line 581
    move/from16 p4, v2

    .line 582
    .line 583
    move-wide/from16 p6, v4

    .line 584
    .line 585
    :try_start_f
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 586
    .line 587
    .line 588
    move-result v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 589
    move-wide/from16 v6, p6

    .line 590
    .line 591
    if-eqz v0, :cond_1b

    .line 592
    .line 593
    :try_start_10
    monitor-exit v3
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 594
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 595
    .line 596
    check-cast v0, Lׅ/t11;

    .line 597
    .line 598
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 599
    .line 600
    .line 601
    if-eqz v15, :cond_1f

    .line 602
    .line 603
    iget-object v0, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 604
    .line 605
    monitor-enter v0

    .line 606
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 607
    .line 608
    check-cast v2, Lׅ/mq;

    .line 609
    .line 610
    iget-object v2, v2, Lׅ/mq;->B:Ljava/lang/String;

    .line 611
    .line 612
    monitor-exit v0

    .line 613
    sget-object v0, Lׅ/tn;->В:Lׅ/tn;

    .line 614
    .line 615
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 616
    .line 617
    check-cast v3, Landroid/content/Context;

    .line 618
    .line 619
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 620
    .line 621
    check-cast v4, Lׅ/oq;

    .line 622
    .line 623
    iget v5, v4, Lׅ/oq;->К:I

    .line 624
    .line 625
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 626
    .line 627
    invoke-virtual {v0, v3, v5, v4, v2}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    return-void

    .line 631
    :catchall_8
    move-exception v0

    .line 632
    move-object/from16 v1, p3

    .line 633
    .line 634
    goto/16 :goto_d

    .line 635
    .line 636
    :cond_1a
    move-wide v6, v4

    .line 637
    :cond_1b
    :try_start_11
    invoke-virtual {v1}, Lׅ/s;->X()V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v1}, Lׅ/s;->р()J

    .line 641
    .line 642
    .line 643
    move-result-wide v4
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 644
    cmp-long v0, v6, v4

    .line 645
    .line 646
    if-eqz v0, :cond_1c

    .line 647
    .line 648
    cmp-long v0, v4, v12

    .line 649
    .line 650
    if-eqz v0, :cond_1c

    .line 651
    .line 652
    move/from16 p5, p2

    .line 653
    .line 654
    move/from16 p8, p10

    .line 655
    .line 656
    move-object/from16 p3, v1

    .line 657
    .line 658
    move/from16 p4, v2

    .line 659
    .line 660
    move-wide/from16 p6, v4

    .line 661
    .line 662
    :try_start_12
    invoke-virtual/range {p3 .. p8}, Lׅ/s;->С(ZZJZ)Z

    .line 663
    .line 664
    .line 665
    move-result v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .line 666
    if-eqz v0, :cond_1c

    .line 667
    .line 668
    :try_start_13
    monitor-exit v3
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    .line 669
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 670
    .line 671
    check-cast v0, Lׅ/t11;

    .line 672
    .line 673
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 674
    .line 675
    .line 676
    if-eqz v15, :cond_1f

    .line 677
    .line 678
    iget-object v0, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 679
    .line 680
    monitor-enter v0

    .line 681
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 682
    .line 683
    check-cast v2, Lׅ/mq;

    .line 684
    .line 685
    iget-object v2, v2, Lׅ/mq;->B:Ljava/lang/String;

    .line 686
    .line 687
    monitor-exit v0

    .line 688
    sget-object v0, Lׅ/tn;->В:Lׅ/tn;

    .line 689
    .line 690
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 691
    .line 692
    check-cast v3, Landroid/content/Context;

    .line 693
    .line 694
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 695
    .line 696
    check-cast v4, Lׅ/oq;

    .line 697
    .line 698
    iget v5, v4, Lׅ/oq;->К:I

    .line 699
    .line 700
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 701
    .line 702
    invoke-virtual {v0, v3, v5, v4, v2}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 703
    .line 704
    .line 705
    return-void

    .line 706
    :cond_1c
    :try_start_14
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 707
    .line 708
    check-cast v0, Lׅ/oq;

    .line 709
    .line 710
    const/4 v2, 0x0

    .line 711
    iput-object v2, v0, Lׅ/oq;->Х:Ljava/lang/Object;

    .line 712
    .line 713
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 714
    .line 715
    check-cast v0, Lׅ/mq;

    .line 716
    .line 717
    iput v11, v0, Lׅ/mq;->х:I

    .line 718
    .line 719
    iput-object v2, v0, Lׅ/mq;->B:Ljava/lang/String;

    .line 720
    .line 721
    const/4 v2, -0x1

    .line 722
    iput v2, v0, Lׅ/mq;->А:I

    .line 723
    .line 724
    iput-wide v12, v0, Lׅ/mq;->В:J

    .line 725
    .line 726
    iput v2, v0, Lׅ/mq;->A:I

    .line 727
    .line 728
    sget-object v2, Lׅ/nq;->B:Lׅ/nq;

    .line 729
    .line 730
    iput-object v2, v0, Lׅ/mq;->Х:Lׅ/nq;

    .line 731
    .line 732
    if-nez p10, :cond_1d

    .line 733
    .line 734
    if-nez v10, :cond_1d

    .line 735
    .line 736
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 737
    .line 738
    check-cast v0, Lׅ/t11;

    .line 739
    .line 740
    iget-object v0, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 741
    .line 742
    invoke-virtual {v0}, Lׅ/iq;->К()Z

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    if-eqz v0, :cond_1e

    .line 747
    .line 748
    goto :goto_c

    .line 749
    :catchall_9
    move-exception v0

    .line 750
    goto :goto_d

    .line 751
    :cond_1d
    :goto_c
    const/4 v11, 0x1

    .line 752
    :cond_1e
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 753
    .line 754
    check-cast v0, Lׅ/t11;

    .line 755
    .line 756
    const/4 v2, 0x1

    .line 757
    invoke-virtual {v0, v11, v2}, Lׅ/t11;->F(ZZ)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    .line 758
    .line 759
    .line 760
    :try_start_15
    monitor-exit v3
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    .line 761
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 762
    .line 763
    check-cast v0, Lׅ/t11;

    .line 764
    .line 765
    invoke-virtual {v0}, Lׅ/t11;->B()V

    .line 766
    .line 767
    .line 768
    if-eqz v15, :cond_1f

    .line 769
    .line 770
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 771
    .line 772
    monitor-enter v2

    .line 773
    :try_start_16
    iget-object v0, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 774
    .line 775
    check-cast v0, Lׅ/mq;

    .line 776
    .line 777
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_a

    .line 778
    .line 779
    monitor-exit v2

    .line 780
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 781
    .line 782
    iget-object v3, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 783
    .line 784
    check-cast v3, Landroid/content/Context;

    .line 785
    .line 786
    iget-object v4, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 787
    .line 788
    check-cast v4, Lׅ/oq;

    .line 789
    .line 790
    iget v5, v4, Lׅ/oq;->К:I

    .line 791
    .line 792
    iget-object v4, v4, Lׅ/oq;->K:Ljava/lang/String;

    .line 793
    .line 794
    invoke-virtual {v2, v3, v5, v4, v0}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 795
    .line 796
    .line 797
    return-void

    .line 798
    :catchall_a
    move-exception v0

    .line 799
    monitor-exit v2

    .line 800
    throw v0

    .line 801
    :cond_1f
    return-void

    .line 802
    :goto_d
    :try_start_17
    monitor-exit v3

    .line 803
    throw v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_2

    .line 804
    :goto_e
    iget-object v2, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 805
    .line 806
    check-cast v2, Lׅ/t11;

    .line 807
    .line 808
    invoke-virtual {v2}, Lׅ/t11;->B()V

    .line 809
    .line 810
    .line 811
    if-eqz v15, :cond_20

    .line 812
    .line 813
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 814
    .line 815
    monitor-enter v2

    .line 816
    :try_start_18
    iget-object v3, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 817
    .line 818
    check-cast v3, Lׅ/mq;

    .line 819
    .line 820
    iget-object v3, v3, Lׅ/mq;->B:Ljava/lang/String;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_b

    .line 821
    .line 822
    monitor-exit v2

    .line 823
    sget-object v2, Lׅ/tn;->В:Lׅ/tn;

    .line 824
    .line 825
    iget-object v4, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 826
    .line 827
    check-cast v4, Landroid/content/Context;

    .line 828
    .line 829
    iget-object v5, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 830
    .line 831
    check-cast v5, Lׅ/oq;

    .line 832
    .line 833
    iget v6, v5, Lׅ/oq;->К:I

    .line 834
    .line 835
    iget-object v5, v5, Lׅ/oq;->K:Ljava/lang/String;

    .line 836
    .line 837
    invoke-virtual {v2, v4, v6, v5, v3}, Lׅ/tn;->B(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V

    .line 838
    .line 839
    .line 840
    goto :goto_f

    .line 841
    :catchall_b
    move-exception v0

    .line 842
    monitor-exit v2

    .line 843
    throw v0

    .line 844
    :cond_20
    :goto_f
    throw v0

    .line 845
    :catchall_c
    move-exception v0

    .line 846
    monitor-exit v3

    .line 847
    throw v0
.end method

.method public p(Ljava/lang/String;[IZ)Landroid/os/ParcelFileDescriptor;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/gk1;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/fk1;->С(Ljava/lang/String;)Z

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
    invoke-virtual {v0, v1, p1}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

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
    invoke-static {v4, v2}, Lcom/maxmpz/audioplayer/scanner/TagReader;->B(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/os/ParcelFileDescriptor;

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
    check-cast v4, Lcom/maxmpz/audioplayer/rest/RestProvider;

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
    invoke-static {v4, p1}, Lׅ/ww0;->L(Landroid/content/Context;Ljava/lang/String;)I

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
    check-cast v0, Lcom/maxmpz/audioplayer/scanner/TagReader;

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
    invoke-virtual {v0, p1, v4, p3}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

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
    iget-object p1, v0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasAA()Z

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
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getAASize()I

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    aput p3, p2, p1

    .line 99
    .line 100
    :cond_5
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->detachAAFD()I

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
    iget-object p1, v3, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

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
    invoke-static {p1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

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
    invoke-virtual {v0, v1, p1, p2, v3}, Lׅ/gk1;->p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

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
    invoke-static {p1}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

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
    invoke-static {v1}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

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
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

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
    const v0, 0x7f0804e2

    .line 95
    .line 96
    .line 97
    const v5, 0x7f0804e2

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    const v0, 0x7f0802c6

    .line 102
    .line 103
    .line 104
    const v5, 0x7f0802c6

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
    invoke-static/range {v1 .. v10}, Lׅ/s21;->l(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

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
    check-cast v1, Lׅ/lq;

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/s;->К:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Lׅ/oq;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/t11;

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/s;->X()V

    .line 16
    .line 17
    .line 18
    :try_start_0
    iget-boolean v3, v0, Lׅ/t11;->р:Z

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v3, Lׅ/kq;->H:Lׅ/zh0;

    .line 24
    .line 25
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Lׅ/t11;->V(Z)V

    .line 28
    .line 29
    .line 30
    sget-object v3, Lׅ/kq;->Р:Lׅ/zh0;

    .line 31
    .line 32
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Lׅ/t11;->i0(Z)V

    .line 35
    .line 36
    .line 37
    :goto_0
    sget-object v3, Lׅ/kq;->p:Lׅ/zh0;

    .line 38
    .line 39
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lׅ/t11;->Y(Z)V

    .line 42
    .line 43
    .line 44
    sget-object v3, Lׅ/kq;->О:Lׅ/ai0;

    .line 45
    .line 46
    iget v3, v3, Lׅ/i40;->А:F

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Lׅ/t11;->f0(F)Z

    .line 49
    .line 50
    .line 51
    sget-object v3, Lׅ/kq;->O:Lׅ/ai0;

    .line 52
    .line 53
    iget v3, v3, Lׅ/i40;->А:F

    .line 54
    .line 55
    invoke-virtual {v0, v3}, Lׅ/t11;->I(F)Z

    .line 56
    .line 57
    .line 58
    sget-object v3, Lׅ/kq;->о:Lׅ/zh0;

    .line 59
    .line 60
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 61
    .line 62
    invoke-virtual {v0, v3}, Lׅ/t11;->a0(Z)V

    .line 63
    .line 64
    .line 65
    sget-object v3, Lׅ/kq;->o:Lׅ/zh0;

    .line 66
    .line 67
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 68
    .line 69
    invoke-virtual {v0, v3}, Lׅ/t11;->G(Z)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lׅ/kq;->р:Lׅ/di0;

    .line 73
    .line 74
    iget-wide v3, v0, Lׅ/gn0;->B:J

    .line 75
    .line 76
    iput-wide v3, v2, Lׅ/oq;->у:J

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
    sget-object v0, Lׅ/p20;->B1:Lׅ/pt1;

    .line 85
    .line 86
    iget v0, v0, Lׅ/zf0;->А:I

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    if-ne v0, v3, :cond_1

    .line 90
    .line 91
    iget-wide v3, v2, Lׅ/oq;->А:J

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
    iget-wide v3, v2, Lׅ/oq;->A:J

    .line 97
    .line 98
    :goto_1
    iput-wide v3, v2, Lׅ/oq;->у:J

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
    iget v0, v1, Lׅ/lq;->В:I

    .line 119
    .line 120
    iput v0, v2, Lׅ/oq;->y:I

    .line 121
    .line 122
    return-void

    .line 123
    :goto_2
    invoke-virtual {p0}, Lׅ/s;->Х()V

    .line 124
    .line 125
    .line 126
    iget v1, v1, Lׅ/lq;->В:I

    .line 127
    .line 128
    iput v1, v2, Lׅ/oq;->y:I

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
    check-cast v0, Lׅ/k10;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    check-cast v0, Lׅ/k10;

    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/k10;->В()Z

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
    invoke-virtual {p0}, Lׅ/s;->l()V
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
    check-cast v0, Lׅ/t11;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lׅ/s21;->N(Lׅ/iq;Z)Ljava/lang/String;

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
    iget-object v2, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 31
    .line 32
    iget-object v2, v2, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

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
    iget-boolean v6, v5, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 41
    .line 42
    if-eqz v6, :cond_2

    .line 43
    .line 44
    invoke-virtual {v5}, Lcom/maxmpz/dsp/data/Band;->B()I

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
    iget-object v6, v5, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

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
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->X:F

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
    iget-object v0, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 81
    .line 82
    iget v0, v0, Lׅ/iq;->A:F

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
    .locals 24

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
    check-cast v0, Lׅ/mq;

    .line 12
    .line 13
    iget-wide v3, v0, Lׅ/mq;->В:J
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
    check-cast v0, Lׅ/oq;

    .line 28
    .line 29
    iget v2, v0, Lׅ/oq;->К:I

    .line 30
    .line 31
    iget-wide v3, v0, Lׅ/oq;->х:J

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
    const-string v5, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 48
    .line 49
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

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
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Lׅ/oq;

    .line 76
    .line 77
    iget-object v0, v0, Lׅ/oq;->K:Ljava/lang/String;

    .line 78
    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    const-string v0, ""

    .line 82
    .line 83
    :cond_1
    aput-object v0, v6, v14

    .line 84
    .line 85
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/4 v3, 0x2

    .line 90
    aput-object v0, v6, v3

    .line 91
    .line 92
    invoke-static/range {p3 .. p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const/4 v4, 0x3

    .line 97
    aput-object v0, v6, v4

    .line 98
    .line 99
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Lׅ/oq;

    .line 102
    .line 103
    iget-object v0, v0, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 104
    .line 105
    const/4 v8, 0x0

    .line 106
    if-eqz v0, :cond_2

    .line 107
    .line 108
    invoke-virtual {v0, v6}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :try_start_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 112
    .line 113
    .line 114
    move-result v9

    .line 115
    if-eqz v9, :cond_2

    .line 116
    .line 117
    invoke-virtual {v0}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    if-nez v9, :cond_2

    .line 122
    .line 123
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->getCount()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :catchall_1
    move-exception v0

    .line 128
    const-string v9, "DSPIPresetState"

    .line 129
    .line 130
    const-string v10, ""

    .line 131
    .line 132
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 133
    .line 134
    .line 135
    :cond_2
    move-object v0, v8

    .line 136
    :goto_0
    const/16 v9, 0xe

    .line 137
    .line 138
    const/16 v10, 0xd

    .line 139
    .line 140
    const/16 v11, 0xc

    .line 141
    .line 142
    const/16 v12, 0xb

    .line 143
    .line 144
    const/4 v13, 0x4

    .line 145
    if-nez v0, :cond_3

    .line 146
    .line 147
    const/16 v0, 0x38

    .line 148
    .line 149
    new-array v0, v0, [Ljava/lang/CharSequence;

    .line 150
    .line 151
    const-string v15, "SELECT"

    .line 152
    .line 153
    aput-object v15, v0, v7

    .line 154
    .line 155
    const-string v15, "eq_presets.name"

    .line 156
    .line 157
    aput-object v15, v0, v14

    .line 158
    .line 159
    const-string v15, ","

    .line 160
    .line 161
    aput-object v15, v0, v3

    .line 162
    .line 163
    const-string v16, "eq_presets._data"

    .line 164
    .line 165
    aput-object v16, v0, v4

    .line 166
    .line 167
    aput-object v15, v0, v13

    .line 168
    .line 169
    const-string v16, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 170
    .line 171
    const/16 v17, 0x5

    .line 172
    .line 173
    aput-object v16, v0, v17

    .line 174
    .line 175
    const/16 v16, 0x6

    .line 176
    .line 177
    aput-object v15, v0, v16

    .line 178
    .line 179
    const-string v16, "device"

    .line 180
    .line 181
    const/16 v17, 0x7

    .line 182
    .line 183
    aput-object v16, v0, v17

    .line 184
    .line 185
    const/16 v17, 0x8

    .line 186
    .line 187
    aput-object v15, v0, v17

    .line 188
    .line 189
    const-string v17, "eq_preset_songs.file_id"

    .line 190
    .line 191
    const/16 v18, 0x9

    .line 192
    .line 193
    aput-object v17, v0, v18

    .line 194
    .line 195
    const/16 v18, 0xa

    .line 196
    .line 197
    aput-object v15, v0, v18

    .line 198
    .line 199
    const-string v18, "bind_to_wired"

    .line 200
    .line 201
    aput-object v18, v0, v12

    .line 202
    .line 203
    aput-object v15, v0, v11

    .line 204
    .line 205
    const-string v18, "bind_to_speaker"

    .line 206
    .line 207
    aput-object v18, v0, v10

    .line 208
    .line 209
    aput-object v15, v0, v9

    .line 210
    .line 211
    const-string v18, "bind_to_bt"

    .line 212
    .line 213
    const/16 v19, 0xf

    .line 214
    .line 215
    aput-object v18, v0, v19

    .line 216
    .line 217
    const/16 v18, 0x10

    .line 218
    .line 219
    aput-object v15, v0, v18

    .line 220
    .line 221
    const-string v18, "bind_to_usb"

    .line 222
    .line 223
    const/16 v19, 0x11

    .line 224
    .line 225
    aput-object v18, v0, v19

    .line 226
    .line 227
    const/16 v18, 0x12

    .line 228
    .line 229
    aput-object v15, v0, v18

    .line 230
    .line 231
    const-string v18, "bind_to_other"

    .line 232
    .line 233
    const/16 v19, 0x13

    .line 234
    .line 235
    aput-object v18, v0, v19

    .line 236
    .line 237
    const/16 v18, 0x14

    .line 238
    .line 239
    aput-object v15, v0, v18

    .line 240
    .line 241
    const-string v18, "bind_to_cc"

    .line 242
    .line 243
    const/16 v19, 0x15

    .line 244
    .line 245
    aput-object v18, v0, v19

    .line 246
    .line 247
    const/16 v18, 0x16

    .line 248
    .line 249
    aput-object v15, v0, v18

    .line 250
    .line 251
    const-string v18, "device_address"

    .line 252
    .line 253
    const/16 v19, 0x17

    .line 254
    .line 255
    aput-object v18, v0, v19

    .line 256
    .line 257
    const/16 v19, 0x18

    .line 258
    .line 259
    aput-object v15, v0, v19

    .line 260
    .line 261
    const-string v19, "parametric"

    .line 262
    .line 263
    const/16 v20, 0x19

    .line 264
    .line 265
    aput-object v19, v0, v20

    .line 266
    .line 267
    const/16 v19, 0x1a

    .line 268
    .line 269
    aput-object v15, v0, v19

    .line 270
    .line 271
    const-string v19, "eq_presets.type"

    .line 272
    .line 273
    const/16 v20, 0x1b

    .line 274
    .line 275
    aput-object v19, v0, v20

    .line 276
    .line 277
    const/16 v19, 0x1c

    .line 278
    .line 279
    aput-object v15, v0, v19

    .line 280
    .line 281
    const-string v15, "preset"

    .line 282
    .line 283
    const/16 v19, 0x1d

    .line 284
    .line 285
    aput-object v15, v0, v19

    .line 286
    .line 287
    const-string v15, "FROM"

    .line 288
    .line 289
    const/16 v19, 0x1e

    .line 290
    .line 291
    aput-object v15, v0, v19

    .line 292
    .line 293
    const-string v15, "eq_presets"

    .line 294
    .line 295
    const/16 v19, 0x1f

    .line 296
    .line 297
    aput-object v15, v0, v19

    .line 298
    .line 299
    const-string v15, "LEFT JOIN"

    .line 300
    .line 301
    const/16 v19, 0x20

    .line 302
    .line 303
    aput-object v15, v0, v19

    .line 304
    .line 305
    const-string v19, "eq_preset_devices"

    .line 306
    .line 307
    const/16 v20, 0x21

    .line 308
    .line 309
    aput-object v19, v0, v20

    .line 310
    .line 311
    const-string v19, "ON"

    .line 312
    .line 313
    const/16 v20, 0x22

    .line 314
    .line 315
    aput-object v19, v0, v20

    .line 316
    .line 317
    const-string v20, "eq_preset_devices.preset_id"

    .line 318
    .line 319
    const/16 v21, 0x23

    .line 320
    .line 321
    aput-object v20, v0, v21

    .line 322
    .line 323
    const-string v20, "="

    .line 324
    .line 325
    const/16 v21, 0x24

    .line 326
    .line 327
    aput-object v20, v0, v21

    .line 328
    .line 329
    const-string v21, "eq_presets._id"

    .line 330
    .line 331
    const/16 v22, 0x25

    .line 332
    .line 333
    aput-object v21, v0, v22

    .line 334
    .line 335
    const-string v22, "AND"

    .line 336
    .line 337
    const/16 v23, 0x26

    .line 338
    .line 339
    aput-object v22, v0, v23

    .line 340
    .line 341
    const/16 v23, 0x27

    .line 342
    .line 343
    aput-object v16, v0, v23

    .line 344
    .line 345
    const-string v16, "=?"

    .line 346
    .line 347
    const/16 v23, 0x28

    .line 348
    .line 349
    aput-object v16, v0, v23

    .line 350
    .line 351
    const/16 v23, 0x29

    .line 352
    .line 353
    aput-object v22, v0, v23

    .line 354
    .line 355
    const/16 v23, 0x2a

    .line 356
    .line 357
    aput-object v18, v0, v23

    .line 358
    .line 359
    const/16 v18, 0x2b

    .line 360
    .line 361
    aput-object v16, v0, v18

    .line 362
    .line 363
    const/16 v18, 0x2c

    .line 364
    .line 365
    aput-object v15, v0, v18

    .line 366
    .line 367
    const-string v15, "eq_preset_songs"

    .line 368
    .line 369
    const/16 v18, 0x2d

    .line 370
    .line 371
    aput-object v15, v0, v18

    .line 372
    .line 373
    const/16 v15, 0x2e

    .line 374
    .line 375
    aput-object v19, v0, v15

    .line 376
    .line 377
    const-string v15, "eq_preset_songs.preset_id"

    .line 378
    .line 379
    const/16 v18, 0x2f

    .line 380
    .line 381
    aput-object v15, v0, v18

    .line 382
    .line 383
    const/16 v15, 0x30

    .line 384
    .line 385
    aput-object v20, v0, v15

    .line 386
    .line 387
    const/16 v15, 0x31

    .line 388
    .line 389
    aput-object v21, v0, v15

    .line 390
    .line 391
    const/16 v15, 0x32

    .line 392
    .line 393
    aput-object v22, v0, v15

    .line 394
    .line 395
    const/16 v15, 0x33

    .line 396
    .line 397
    aput-object v17, v0, v15

    .line 398
    .line 399
    const/16 v15, 0x34

    .line 400
    .line 401
    aput-object v16, v0, v15

    .line 402
    .line 403
    const-string v15, "WHERE"

    .line 404
    .line 405
    const/16 v17, 0x35

    .line 406
    .line 407
    aput-object v15, v0, v17

    .line 408
    .line 409
    const/16 v15, 0x36

    .line 410
    .line 411
    aput-object v21, v0, v15

    .line 412
    .line 413
    const/16 v15, 0x37

    .line 414
    .line 415
    aput-object v16, v0, v15

    .line 416
    .line 417
    invoke-static {v0}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-virtual {v5, v0, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    instance-of v5, v0, Landroid/database/sqlite/SQLiteCursor;

    .line 426
    .line 427
    if-eqz v5, :cond_3

    .line 428
    .line 429
    move-object v5, v0

    .line 430
    check-cast v5, Landroid/database/sqlite/SQLiteCursor;

    .line 431
    .line 432
    invoke-virtual {v5}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 433
    .line 434
    .line 435
    move-result v6

    .line 436
    if-nez v6, :cond_3

    .line 437
    .line 438
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 439
    .line 440
    check-cast v6, Lׅ/oq;

    .line 441
    .line 442
    iget-object v6, v6, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 443
    .line 444
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result v6

    .line 448
    if-nez v6, :cond_3

    .line 449
    .line 450
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 451
    .line 452
    check-cast v6, Lׅ/oq;

    .line 453
    .line 454
    iget-boolean v15, v6, Lׅ/oq;->B:Z

    .line 455
    .line 456
    if-nez v15, :cond_3

    .line 457
    .line 458
    iget-object v6, v6, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 459
    .line 460
    invoke-static {v6}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 461
    .line 462
    .line 463
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v6, Lׅ/oq;

    .line 466
    .line 467
    iput-object v5, v6, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 468
    .line 469
    :cond_3
    move-object v15, v0

    .line 470
    if-eqz v15, :cond_12

    .line 471
    .line 472
    invoke-interface {v15}, Landroid/database/Cursor;->moveToFirst()Z

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-eqz v0, :cond_12

    .line 477
    .line 478
    invoke-interface {v15, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    invoke-interface {v15, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 483
    .line 484
    .line 485
    move-result v0

    .line 486
    if-nez v0, :cond_4

    .line 487
    .line 488
    invoke-interface {v15, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    if-eqz v0, :cond_6

    .line 493
    .line 494
    new-instance v3, Lׅ/r71;

    .line 495
    .line 496
    invoke-direct {v3, v0}, Lׅ/r71;-><init>([B)V

    .line 497
    .line 498
    .line 499
    move-object v0, v3

    .line 500
    goto :goto_1

    .line 501
    :cond_4
    invoke-interface {v15, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    if-eqz v0, :cond_5

    .line 506
    .line 507
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 508
    .line 509
    .line 510
    move-result v3

    .line 511
    if-nez v3, :cond_6

    .line 512
    .line 513
    :cond_5
    move-object v0, v8

    .line 514
    :cond_6
    :goto_1
    if-nez v0, :cond_7

    .line 515
    .line 516
    new-instance v0, Lׅ/r71;

    .line 517
    .line 518
    new-array v3, v7, [B

    .line 519
    .line 520
    invoke-direct {v0, v3}, Lׅ/r71;-><init>([B)V

    .line 521
    .line 522
    .line 523
    :cond_7
    move-object v3, v0

    .line 524
    sget-object v6, Lׅ/nq;->B:Lׅ/nq;

    .line 525
    .line 526
    invoke-interface {v15, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    const-wide/16 v16, 0x0

    .line 531
    .line 532
    if-eqz v0, :cond_8

    .line 533
    .line 534
    move-wide/from16 v18, v16

    .line 535
    .line 536
    goto :goto_2

    .line 537
    :cond_8
    invoke-interface {v15, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 538
    .line 539
    .line 540
    move-result-wide v18

    .line 541
    :goto_2
    const/16 v13, 0xff

    .line 542
    .line 543
    cmp-long v0, v18, v16

    .line 544
    .line 545
    if-eqz v0, :cond_9

    .line 546
    .line 547
    iget-object v0, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 548
    .line 549
    check-cast v0, Landroid/content/Context;

    .line 550
    .line 551
    const v2, 0x7f01012a

    .line 552
    .line 553
    .line 554
    invoke-static {v0, v2}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 555
    .line 556
    .line 557
    move-result v0

    .line 558
    sget-object v6, Lׅ/nq;->X:Lׅ/nq;

    .line 559
    .line 560
    move v4, v0

    .line 561
    :goto_3
    const/16 v2, 0xff

    .line 562
    .line 563
    goto :goto_7

    .line 564
    :cond_9
    invoke-interface {v15, v4}, Landroid/database/Cursor;->isNull(I)Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    if-eqz v0, :cond_a

    .line 569
    .line 570
    const/16 v0, 0xff

    .line 571
    .line 572
    goto :goto_4

    .line 573
    :cond_a
    invoke-interface {v15, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 574
    .line 575
    .line 576
    move-result v0

    .line 577
    :goto_4
    if-eq v0, v13, :cond_c

    .line 578
    .line 579
    iget-object v4, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 580
    .line 581
    check-cast v4, Landroid/content/Context;

    .line 582
    .line 583
    invoke-static {v4, v2}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 584
    .line 585
    .line 586
    move-result v2

    .line 587
    sget-object v6, Lׅ/nq;->A:Lׅ/nq;

    .line 588
    .line 589
    invoke-interface {v15, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 590
    .line 591
    .line 592
    move-result v4

    .line 593
    if-eqz v4, :cond_b

    .line 594
    .line 595
    goto :goto_5

    .line 596
    :cond_b
    invoke-interface {v15, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v8

    .line 600
    :goto_5
    move v4, v2

    .line 601
    move v2, v0

    .line 602
    goto :goto_7

    .line 603
    :cond_c
    if-eq v2, v13, :cond_d

    .line 604
    .line 605
    add-int/lit8 v0, v2, 0x5

    .line 606
    .line 607
    :try_start_2
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    if-eqz v0, :cond_d

    .line 612
    .line 613
    iget-object v0, v1, Lׅ/s;->B:Ljava/lang/Object;

    .line 614
    .line 615
    check-cast v0, Landroid/content/Context;

    .line 616
    .line 617
    invoke-static {v0, v2}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 618
    .line 619
    .line 620
    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 621
    :try_start_3
    sget-object v6, Lׅ/nq;->A:Lׅ/nq;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 622
    .line 623
    goto :goto_7

    .line 624
    :catchall_2
    move-exception v0

    .line 625
    goto :goto_6

    .line 626
    :catchall_3
    move-exception v0

    .line 627
    const/4 v4, 0x0

    .line 628
    :goto_6
    const-string v2, "DSPIPresetState"

    .line 629
    .line 630
    const-string v12, ""

    .line 631
    .line 632
    invoke-static {v2, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 633
    .line 634
    .line 635
    goto :goto_3

    .line 636
    :cond_d
    const/16 v2, 0xff

    .line 637
    .line 638
    const/4 v4, 0x0

    .line 639
    :goto_7
    invoke-interface {v15, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    if-eqz v0, :cond_e

    .line 644
    .line 645
    const/4 v7, 0x1

    .line 646
    :cond_e
    invoke-interface {v15, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 647
    .line 648
    .line 649
    move-result v12

    .line 650
    invoke-interface {v15, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 651
    .line 652
    .line 653
    move-result v0

    .line 654
    const/4 v10, -0x1

    .line 655
    if-eqz v0, :cond_f

    .line 656
    .line 657
    goto :goto_8

    .line 658
    :cond_f
    :try_start_4
    invoke-interface {v15, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 659
    .line 660
    .line 661
    move-result v10
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_0

    .line 662
    goto :goto_8

    .line 663
    :catch_0
    move-exception v0

    .line 664
    const-string v9, "DataUtilsKt"

    .line 665
    .line 666
    const-string v11, "index=14"

    .line 667
    .line 668
    invoke-static {v9, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 669
    .line 670
    .line 671
    :goto_8
    if-eqz v7, :cond_11

    .line 672
    .line 673
    iget-object v0, v1, Lׅ/s;->x:Ljava/lang/Object;

    .line 674
    .line 675
    check-cast v0, Lׅ/О;

    .line 676
    .line 677
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v0

    .line 681
    check-cast v0, Ljava/lang/Boolean;

    .line 682
    .line 683
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 684
    .line 685
    .line 686
    move-result v0

    .line 687
    if-nez v0, :cond_11

    .line 688
    .line 689
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 690
    .line 691
    check-cast v0, Lׅ/oq;

    .line 692
    .line 693
    iget-object v0, v0, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 694
    .line 695
    if-ne v15, v0, :cond_10

    .line 696
    .line 697
    invoke-interface {v15}, Landroid/database/Cursor;->deactivate()V

    .line 698
    .line 699
    .line 700
    goto :goto_9

    .line 701
    :cond_10
    invoke-static {v15}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 702
    .line 703
    .line 704
    :goto_9
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 705
    .line 706
    check-cast v0, Lׅ/oq;

    .line 707
    .line 708
    iget-wide v3, v0, Lׅ/oq;->A:J

    .line 709
    .line 710
    const-wide/16 v7, 0x0

    .line 711
    .line 712
    const/4 v9, 0x0

    .line 713
    const/4 v2, 0x0

    .line 714
    const/16 v5, 0xff

    .line 715
    .line 716
    const/4 v6, 0x0

    .line 717
    invoke-static/range {v1 .. v9}, Lׅ/s;->C(Lׅ/s;ZJILjava/lang/String;JZ)V

    .line 718
    .line 719
    .line 720
    return v14

    .line 721
    :cond_11
    move-object/from16 v1, p0

    .line 722
    .line 723
    move/from16 v13, p5

    .line 724
    .line 725
    move-object v9, v3

    .line 726
    move-object v11, v6

    .line 727
    move-object v14, v8

    .line 728
    move v6, v10

    .line 729
    move-object/from16 v17, v15

    .line 730
    .line 731
    move/from16 v3, p2

    .line 732
    .line 733
    move v15, v2

    .line 734
    move v10, v4

    .line 735
    move v8, v7

    .line 736
    move/from16 v2, p1

    .line 737
    .line 738
    move-object v7, v5

    .line 739
    move-wide/from16 v4, p3

    .line 740
    .line 741
    invoke-virtual/range {v1 .. v13}, Lׅ/s;->х(ZZJILjava/lang/String;ZLjava/lang/Object;ILׅ/nq;IZ)V

    .line 742
    .line 743
    .line 744
    iget-object v2, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 745
    .line 746
    monitor-enter v2

    .line 747
    :try_start_5
    iget-object v0, v1, Lׅ/s;->у:Ljava/lang/Object;

    .line 748
    .line 749
    check-cast v0, Lׅ/lq;

    .line 750
    .line 751
    iput-object v14, v0, Lׅ/lq;->A:Ljava/lang/String;

    .line 752
    .line 753
    iput v15, v0, Lׅ/lq;->х:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 754
    .line 755
    monitor-exit v2

    .line 756
    const/4 v14, 0x1

    .line 757
    goto :goto_a

    .line 758
    :catchall_4
    move-exception v0

    .line 759
    monitor-exit v2

    .line 760
    throw v0

    .line 761
    :cond_12
    move-object/from16 v17, v15

    .line 762
    .line 763
    const/4 v14, 0x0

    .line 764
    :goto_a
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 765
    .line 766
    check-cast v0, Lׅ/oq;

    .line 767
    .line 768
    iget-object v0, v0, Lׅ/oq;->H:Landroid/database/sqlite/SQLiteCursor;

    .line 769
    .line 770
    move-object/from16 v2, v17

    .line 771
    .line 772
    if-eqz v17, :cond_13

    .line 773
    .line 774
    if-ne v2, v0, :cond_13

    .line 775
    .line 776
    invoke-interface {v2}, Landroid/database/Cursor;->deactivate()V

    .line 777
    .line 778
    .line 779
    goto :goto_b

    .line 780
    :cond_13
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 781
    .line 782
    .line 783
    :goto_b
    return v14
.end method

.method public Х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/v8;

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

.method public о(Ljava/lang/String;ILׅ/vg;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 4
    .line 5
    const/16 v1, 0x300

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, v1}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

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
    iget-object p2, v0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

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
    check-cast p1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 30
    .line 31
    invoke-virtual {p1, p3}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getAABitmapAndClean(Lׅ/vg;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    sget-object p2, Lׅ/wg;->В:Landroid/graphics/Bitmap;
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
    check-cast v0, Lׅ/oq;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/t11;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/t11;->P:Lׅ/hq;

    .line 10
    .line 11
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-wide v0, v0, Lׅ/oq;->А:J

    .line 18
    .line 19
    return-wide v0

    .line 20
    :cond_0
    iget-wide v0, v0, Lׅ/oq;->A:J

    .line 21
    .line 22
    return-wide v0
.end method

.method public с(ZZLjava/lang/Object;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/t11;

    .line 4
    .line 5
    :try_start_0
    instance-of v1, p3, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object p1, p3

    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    .line 12
    iget-object p2, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 13
    .line 14
    iget-boolean v0, v0, Lׅ/t11;->О:Z

    .line 15
    .line 16
    invoke-static {p1, p2, v0}, Lׅ/yn1;->f(Ljava/lang/String;Lׅ/iq;Z)Z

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
    instance-of v1, p3, Lׅ/r71;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    move-object v5, p3

    .line 29
    check-cast v5, Lׅ/r71;

    .line 30
    .line 31
    iget-object v1, p0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v6, v1

    .line 34
    check-cast v6, Lׅ/jq;

    .line 35
    .line 36
    iget-object v7, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 37
    .line 38
    iget-boolean v8, v0, Lׅ/t11;->О:Z

    .line 39
    .line 40
    move-object v2, p0

    .line 41
    move v3, p1

    .line 42
    move v4, p2

    .line 43
    invoke-virtual/range {v2 .. v8}, Lׅ/s;->a(ZZLׅ/r71;Lׅ/jq;Lׅ/hq;Z)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0}, Lׅ/t11;->k0()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v0, "data="

    .line 57
    .line 58
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const-string p3, "DSPIPresetState"

    .line 69
    .line 70
    invoke-static {p3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 71
    .line 72
    .line 73
    :cond_1
    const/4 p1, 0x0

    .line 74
    return p1
.end method

.method public х(ZZJILjava/lang/String;ZLjava/lang/Object;ILׅ/nq;IZ)V
    .locals 16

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
    const-wide/16 v6, 0x0

    .line 12
    .line 13
    cmp-long v8, v2, v6

    .line 14
    .line 15
    if-nez v8, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v6, v1, Lׅ/s;->x:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v6, Lׅ/О;

    .line 21
    .line 22
    invoke-virtual {v6}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    iget-object v7, v1, Lׅ/s;->X:Ljava/lang/Object;

    .line 33
    .line 34
    monitor-enter v7

    .line 35
    :try_start_0
    iget-object v8, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v8, Lׅ/t11;

    .line 38
    .line 39
    iget-object v8, v8, Lׅ/t11;->P:Lׅ/hq;

    .line 40
    .line 41
    invoke-virtual {v8}, Lׅ/iq;->К()Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v10, 0x1

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    if-nez p2, :cond_1

    .line 50
    .line 51
    iget-object v11, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v11, Lׅ/oq;

    .line 54
    .line 55
    iget-object v11, v11, Lׅ/oq;->Х:Ljava/lang/Object;

    .line 56
    .line 57
    if-eqz v11, :cond_1

    .line 58
    .line 59
    invoke-virtual {v11, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    if-eqz v11, :cond_1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_1
    iget-object v11, v1, Lׅ/s;->K:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v11, Lׅ/v8;

    .line 72
    .line 73
    const/4 v12, 0x2

    .line 74
    invoke-virtual {v11, v12}, Landroid/os/Handler;->hasMessages(I)Z

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    if-eqz v11, :cond_2

    .line 79
    .line 80
    invoke-virtual {v1}, Lׅ/s;->k()V

    .line 81
    .line 82
    .line 83
    :cond_2
    move/from16 v11, p7

    .line 84
    .line 85
    invoke-virtual {v1, v11, v6, v0}, Lׅ/s;->с(ZZLjava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_3

    .line 90
    .line 91
    iget-object v6, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v6, Lׅ/oq;

    .line 94
    .line 95
    iput-object v0, v6, Lׅ/oq;->Х:Ljava/lang/Object;

    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    :goto_0
    const/4 v6, 0x1

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    const/4 v0, 0x0

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    iget-object v0, v1, Lׅ/s;->К:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lׅ/oq;

    .line 105
    .line 106
    const/4 v6, 0x0

    .line 107
    iput-object v6, v0, Lׅ/oq;->Х:Ljava/lang/Object;

    .line 108
    .line 109
    :goto_1
    const/4 v0, 0x0

    .line 110
    const/4 v6, 0x0

    .line 111
    :goto_2
    iget-object v11, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v11, Lׅ/t11;

    .line 114
    .line 115
    iget-object v11, v11, Lׅ/t11;->P:Lׅ/hq;

    .line 116
    .line 117
    invoke-virtual {v11}, Lׅ/iq;->К()Z

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    if-eqz v0, :cond_5

    .line 122
    .line 123
    iget-object v12, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v12, Lׅ/t11;

    .line 126
    .line 127
    iget-object v12, v12, Lׅ/t11;->P:Lׅ/hq;

    .line 128
    .line 129
    iput-boolean v10, v12, Lׅ/hq;->Р:Z

    .line 130
    .line 131
    :cond_5
    if-nez p6, :cond_6

    .line 132
    .line 133
    const-string v12, ""

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_6
    move-object/from16 v12, p6

    .line 137
    .line 138
    :goto_3
    if-nez p1, :cond_7

    .line 139
    .line 140
    iget-object v13, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v13, Lׅ/mq;

    .line 143
    .line 144
    iget-object v13, v13, Lׅ/mq;->B:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    if-nez v13, :cond_9

    .line 151
    .line 152
    :cond_7
    iget-object v6, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v6, Lׅ/mq;

    .line 155
    .line 156
    invoke-virtual {v1}, Lׅ/s;->р()J

    .line 157
    .line 158
    .line 159
    move-result-wide v13

    .line 160
    cmp-long v15, v2, v13

    .line 161
    .line 162
    if-nez v15, :cond_8

    .line 163
    .line 164
    const-string v12, ""

    .line 165
    .line 166
    :cond_8
    iput-object v12, v6, Lׅ/mq;->B:Ljava/lang/String;

    .line 167
    .line 168
    const/4 v6, 0x1

    .line 169
    :cond_9
    if-nez p1, :cond_a

    .line 170
    .line 171
    iget-object v12, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v12, Lׅ/mq;

    .line 174
    .line 175
    iget v12, v12, Lׅ/mq;->х:I

    .line 176
    .line 177
    if-eq v4, v12, :cond_b

    .line 178
    .line 179
    :cond_a
    iget-object v6, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v6, Lׅ/mq;

    .line 182
    .line 183
    iput v4, v6, Lׅ/mq;->х:I

    .line 184
    .line 185
    const/4 v6, 0x1

    .line 186
    :cond_b
    if-nez p1, :cond_c

    .line 187
    .line 188
    iget-object v4, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v4, Lׅ/mq;

    .line 191
    .line 192
    iget-wide v12, v4, Lׅ/mq;->В:J

    .line 193
    .line 194
    cmp-long v4, v2, v12

    .line 195
    .line 196
    if-eqz v4, :cond_d

    .line 197
    .line 198
    :cond_c
    iget-object v4, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v4, Lׅ/mq;

    .line 201
    .line 202
    iput-wide v2, v4, Lׅ/mq;->В:J

    .line 203
    .line 204
    move/from16 v2, p11

    .line 205
    .line 206
    iput v2, v4, Lׅ/mq;->А:I

    .line 207
    .line 208
    move/from16 v2, p5

    .line 209
    .line 210
    iput v2, v4, Lׅ/mq;->A:I

    .line 211
    .line 212
    const/4 v6, 0x1

    .line 213
    :cond_d
    if-nez p1, :cond_e

    .line 214
    .line 215
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v2, Lׅ/mq;

    .line 218
    .line 219
    iget-object v2, v2, Lׅ/mq;->Х:Lׅ/nq;

    .line 220
    .line 221
    if-eq v5, v2, :cond_f

    .line 222
    .line 223
    :cond_e
    iget-object v2, v1, Lׅ/s;->y:Ljava/lang/Object;

    .line 224
    .line 225
    check-cast v2, Lׅ/mq;

    .line 226
    .line 227
    iput-object v5, v2, Lׅ/mq;->Х:Lׅ/nq;

    .line 228
    .line 229
    const/4 v6, 0x1

    .line 230
    :cond_f
    if-eqz v6, :cond_15

    .line 231
    .line 232
    invoke-virtual {v1}, Lׅ/s;->f()V

    .line 233
    .line 234
    .line 235
    if-nez p12, :cond_10

    .line 236
    .line 237
    if-eqz v0, :cond_11

    .line 238
    .line 239
    if-nez v11, :cond_10

    .line 240
    .line 241
    if-eqz v8, :cond_11

    .line 242
    .line 243
    :cond_10
    const/4 v9, 0x1

    .line 244
    :cond_11
    if-nez v0, :cond_12

    .line 245
    .line 246
    if-eqz v9, :cond_14

    .line 247
    .line 248
    :cond_12
    if-eqz v9, :cond_13

    .line 249
    .line 250
    const/high16 v0, 0x10100000

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_13
    const/high16 v0, 0x10000000

    .line 254
    .line 255
    :goto_4
    iget-object v2, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v2, Lׅ/t11;

    .line 258
    .line 259
    const/high16 v3, 0x200000

    .line 260
    .line 261
    or-int/2addr v0, v3

    .line 262
    invoke-virtual {v2, v0}, Lׅ/t11;->s(I)V

    .line 263
    .line 264
    .line 265
    :cond_14
    iget-object v0, v1, Lׅ/s;->Х:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast v0, Lׅ/t11;

    .line 268
    .line 269
    invoke-virtual {v0, v9, v10}, Lׅ/t11;->F(ZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 270
    .line 271
    .line 272
    :cond_15
    monitor-exit v7

    .line 273
    return-void

    .line 274
    :goto_5
    monitor-exit v7

    .line 275
    throw v0
.end method
