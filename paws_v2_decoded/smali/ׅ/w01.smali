.class public final Lׅ/w01;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Ljava/lang/Object;

.field public final X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public y:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public final В:Lׅ/bf1;

.field public Х:Ljava/lang/Object;

.field public у:Ljava/lang/Object;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;Landroid/os/Looper;Lcom/maxmpz/widget/MsgBus;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lׅ/w01;->B:Ljava/lang/Object;

    .line 10
    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p3

    const-string v0, "null cannot be cast to non-null type android.os.HandlerThread"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Landroid/os/HandlerThread;

    iput-object p3, p0, Lׅ/w01;->А:Ljava/lang/Object;

    .line 11
    new-instance p3, Lׅ/v8;

    const/16 v0, 0xf

    invoke-direct {p3, p0, p2, v0}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    iput-object p3, p0, Lׅ/w01;->A:Ljava/lang/Object;

    .line 12
    new-instance p2, Lcom/maxmpz/audioplayer/decoder/ScanDecode;

    invoke-direct {p2}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;-><init>()V

    iput-object p2, p0, Lׅ/w01;->х:Ljava/lang/Object;

    .line 13
    const-string p2, ""

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lׅ/w01;->x:Ljava/lang/Object;

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 15
    const-string p2, "__RestProvider"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    const-string p3, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Lcom/maxmpz/audioplayer/rest/RestProvider;

    iput-object p2, p0, Lׅ/w01;->X:Ljava/lang/Object;

    .line 16
    const-string p2, "RestLibrary"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibrary"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lׅ/bf1;

    iput-object p1, p0, Lׅ/w01;->В:Lׅ/bf1;

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;Lׅ/bf1;Lcom/maxmpz/audioplayer/rest/RestProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/w01;->B:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/w01;->В:Lׅ/bf1;

    .line 2
    new-instance p1, Lׅ/ul0;

    const/16 p2, 0x15

    invoke-direct {p1, p2}, Lׅ/ul0;-><init>(I)V

    iput-object p1, p0, Lׅ/w01;->A:Ljava/lang/Object;

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iput-object p1, p0, Lׅ/w01;->х:Ljava/lang/Object;

    .line 4
    invoke-virtual {p3}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 5
    iput-object p1, p0, Lׅ/w01;->А:Ljava/lang/Object;

    .line 6
    const-string p2, "UPDATE folder_files SET played_at=? WHERE _id=?"

    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object p2

    iput-object p2, p0, Lׅ/w01;->Х:Ljava/lang/Object;

    .line 7
    const-string p2, "UPDATE folder_files SET played_times=played_times+1, total_played_times=total_played_times+1, last_pos=?, played_fully_at=played_at WHERE _id=?"

    .line 8
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object p1

    iput-object p1, p0, Lׅ/w01;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B(Lׅ/m22;[F)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/w01;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/w01;->Х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/ContentValues;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Landroid/content/ContentValues;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lׅ/w01;->Х:Ljava/lang/Object;

    .line 17
    .line 18
    :cond_0
    array-length v2, p2

    .line 19
    const/16 v3, 0x64

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    if-ne v2, v3, :cond_3

    .line 23
    .line 24
    iget-object v2, p0, Lׅ/w01;->у:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    iget-object v3, p0, Lׅ/w01;->y:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Ljava/nio/FloatBuffer;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    :cond_1
    const/16 v2, 0x190

    .line 37
    .line 38
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iput-object v2, p0, Lׅ/w01;->у:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iput-object v3, p0, Lׅ/w01;->y:Ljava/lang/Object;

    .line 49
    .line 50
    :cond_2
    invoke-virtual {v3, v4}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    array-length v2, p2

    .line 58
    mul-int/lit8 v2, v2, 0x4

    .line 59
    .line 60
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :goto_0
    invoke-virtual {v3, p2}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 69
    .line 70
    .line 71
    const-string p2, "wave"

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v1, p2, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 78
    .line 79
    .line 80
    iget-wide p1, p1, Lׅ/m22;->В:J

    .line 81
    .line 82
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    aput-object p1, v0, v4

    .line 87
    .line 88
    :try_start_0
    iget-object p1, p0, Lׅ/w01;->X:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 91
    .line 92
    iget-object p2, p0, Lׅ/w01;->В:Lׅ/bf1;

    .line 93
    .line 94
    invoke-virtual {p2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    const-string v2, "folder_files._id=?"

    .line 103
    .line 104
    invoke-virtual {p1, p2, v1, v2, v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    .line 107
    :catchall_0
    return-void
.end method

.method public В(Lׅ/m22;Landroid/os/ParcelFileDescriptor;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w01;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/v8;

    .line 4
    .line 5
    iget v1, p1, Lׅ/m22;->e:I

    .line 6
    .line 7
    invoke-static {v1}, Lׅ/ww0;->k(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p1, Lׅ/m22;->s:[F

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lׅ/g11;

    .line 18
    .line 19
    invoke-direct {v1, p1, p2}, Lׅ/g11;-><init>(Lׅ/m22;Landroid/os/ParcelFileDescriptor;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-virtual {v0, p1, p2, p2, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    if-eqz p2, :cond_1

    .line 33
    .line 34
    invoke-static {p2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method
