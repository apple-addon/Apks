.class public final Lׅ/ob2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final B:Lcom/maxmpz/audioplayer/jni/Zip;


# direct methods
.method public constructor <init>(Landroid/os/ParcelFileDescriptor;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/maxmpz/audioplayer/jni/Zip;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p1, v1}, Lcom/maxmpz/audioplayer/jni/Zip;-><init>(IZ)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/ob2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ob2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/jni/Zip;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final В(ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ob2;->B:Lcom/maxmpz/audioplayer/jni/Zip;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/maxmpz/audioplayer/jni/Zip;->B(ILjava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 11
    .line 12
    const-string v0, "zipPath="

    .line 13
    .line 14
    const-string v1, " filePath="

    .line 15
    .line 16
    invoke-static {v0, p2, v1, p3}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method
