.class public final Lׅ/ek;
.super Ljava/io/FileInputStream;
.source "_"


# instance fields
.field public final B:Landroid/os/ParcelFileDescriptor;


# direct methods
.method public constructor <init>(Ljava/io/FileDescriptor;Landroid/os/ParcelFileDescriptor;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/ek;->B:Landroid/os/ParcelFileDescriptor;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ek;->B:Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    :try_start_0
    invoke-super {p0}, Ljava/io/FileInputStream;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method
