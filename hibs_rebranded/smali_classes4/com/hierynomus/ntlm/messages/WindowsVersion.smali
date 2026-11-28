.class public Lcom/hierynomus/ntlm/messages/WindowsVersion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/ntlm/messages/WindowsVersion$NtlmRevisionCurrent;,
        Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMinorVersion;,
        Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMajorVersion;
    }
.end annotation


# instance fields
.field private majorVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMajorVersion;

.field private minorVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMinorVersion;

.field private ntlmRevision:Lcom/hierynomus/ntlm/messages/WindowsVersion$NtlmRevisionCurrent;

.field private productBuild:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public readFrom(Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;)Lcom/hierynomus/ntlm/messages/WindowsVersion;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readByte()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-class v2, Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMajorVersion;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->valueOf(JLjava/lang/Class;Lcom/hierynomus/protocol/commons/EnumWithValue;)Lcom/hierynomus/protocol/commons/EnumWithValue;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMajorVersion;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->majorVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMajorVersion;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readByte()B

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    int-to-long v0, v0

    .line 22
    const-class v2, Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMinorVersion;

    .line 23
    .line 24
    invoke-static {v0, v1, v2, v3}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->valueOf(JLjava/lang/Class;Lcom/hierynomus/protocol/commons/EnumWithValue;)Lcom/hierynomus/protocol/commons/EnumWithValue;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMinorVersion;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->minorVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMinorVersion;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->productBuild:I

    .line 37
    .line 38
    const/4 v0, 0x3

    .line 39
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readByte()B

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    int-to-long v0, p1

    .line 47
    const-class p1, Lcom/hierynomus/ntlm/messages/WindowsVersion$NtlmRevisionCurrent;

    .line 48
    .line 49
    invoke-static {v0, v1, p1, v3}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->valueOf(JLjava/lang/Class;Lcom/hierynomus/protocol/commons/EnumWithValue;)Lcom/hierynomus/protocol/commons/EnumWithValue;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Lcom/hierynomus/ntlm/messages/WindowsVersion$NtlmRevisionCurrent;

    .line 54
    .line 55
    iput-object p1, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->ntlmRevision:Lcom/hierynomus/ntlm/messages/WindowsVersion$NtlmRevisionCurrent;

    .line 56
    .line 57
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->majorVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMajorVersion;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->minorVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion$ProductMinorVersion;

    .line 4
    .line 5
    iget v2, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->productBuild:I

    .line 6
    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lcom/hierynomus/ntlm/messages/WindowsVersion;->ntlmRevision:Lcom/hierynomus/ntlm/messages/WindowsVersion$NtlmRevisionCurrent;

    .line 12
    .line 13
    const/4 v4, 0x4

    .line 14
    new-array v4, v4, [Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    aput-object v0, v4, v5

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    aput-object v1, v4, v0

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    aput-object v2, v4, v0

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    aput-object v3, v4, v0

    .line 27
    .line 28
    const-string v0, "WindowsVersion[%s, %s, %d, %s]"

    .line 29
    .line 30
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method
