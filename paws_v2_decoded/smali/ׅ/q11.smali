.class public final Lׅ/q11;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:Landroid/os/ParcelFileDescriptor;

.field public X:Landroid/os/CancellationSignal;

.field public А:I

.field public В:Lׅ/m22;

.field public Х:I

.field public х:I


# virtual methods
.method public final B(Landroid/os/ParcelFileDescriptor;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/q11;->B:Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lׅ/q11;->B:Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/q11;->В:Lׅ/m22;

    .line 11
    .line 12
    iput p2, p1, Lׅ/m22;->M:I

    .line 13
    .line 14
    return-void
.end method

.method public final finalize()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/q11;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget v1, Lkotlin/text/HexFormat;->В:I

    .line 6
    .line 7
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v1, p0, Lׅ/q11;->A:I

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/q11;->В:Lׅ/m22;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v2, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lׅ/q11;->В:Lׅ/m22;

    .line 32
    .line 33
    iget-object v3, v3, Lׅ/m22;->у:Ljava/lang/String;

    .line 34
    .line 35
    new-instance v4, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v5, "PSTrack@"

    .line 38
    .line 39
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, " state="

    .line 46
    .line 47
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v0, " track=Track@"

    .line 54
    .line 55
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, " path="

    .line 59
    .line 60
    invoke-static {v4, v2, v0, v3}, Lׅ/hw1;->О(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/q11;->X:Landroid/os/CancellationSignal;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/q11;->X:Landroid/os/CancellationSignal;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/q11;->B:Landroid/os/ParcelFileDescriptor;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v0, v1}, Lׅ/q11;->B(Landroid/os/ParcelFileDescriptor;I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method
