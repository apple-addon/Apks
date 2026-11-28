.class public LZ6/n$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->t0(ILZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/d;

.field public final synthetic b:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;LZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$e;->b:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$e;->a:LZ6/d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###\u8bfb\u53d6\u5931\u8d25:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LZ6/n$e;->a:LZ6/d;

    .line 22
    .line 23
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onSuccess([B)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###getFunctionFeatures bytes:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LZ6/n$e;->b:LZ6/n;

    .line 26
    .line 27
    invoke-virtual {v0}, LZ6/n;->P0()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    array-length v0, p1

    .line 34
    const/16 v1, 0xa

    .line 35
    .line 36
    if-lt v0, v1, :cond_0

    .line 37
    .line 38
    iget-object v0, p0, LZ6/n$e;->b:LZ6/n;

    .line 39
    .line 40
    const/4 v1, 0x6

    .line 41
    aget-byte v1, p1, v1

    .line 42
    .line 43
    int-to-long v1, v1

    .line 44
    const-wide/16 v3, 0xff

    .line 45
    .line 46
    and-long/2addr v1, v3

    .line 47
    const/16 v5, 0x18

    .line 48
    .line 49
    shl-long/2addr v1, v5

    .line 50
    const/4 v5, 0x7

    .line 51
    aget-byte v5, p1, v5

    .line 52
    .line 53
    int-to-long v5, v5

    .line 54
    and-long/2addr v5, v3

    .line 55
    const/16 v7, 0x10

    .line 56
    .line 57
    shl-long/2addr v5, v7

    .line 58
    or-long/2addr v1, v5

    .line 59
    const/16 v5, 0x8

    .line 60
    .line 61
    aget-byte v6, p1, v5

    .line 62
    .line 63
    int-to-long v6, v6

    .line 64
    and-long/2addr v6, v3

    .line 65
    shl-long v5, v6, v5

    .line 66
    .line 67
    or-long/2addr v1, v5

    .line 68
    const/16 v5, 0x9

    .line 69
    .line 70
    aget-byte v5, p1, v5

    .line 71
    .line 72
    int-to-long v5, v5

    .line 73
    and-long/2addr v3, v5

    .line 74
    or-long/2addr v1, v3

    .line 75
    invoke-static {v0, v1, v2}, LZ6/n;->t(LZ6/n;J)J

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    array-length v0, p1

    .line 80
    const/4 v1, 0x5

    .line 81
    if-lt v0, v1, :cond_1

    .line 82
    .line 83
    iget-object v0, p0, LZ6/n$e;->b:LZ6/n;

    .line 84
    .line 85
    const/4 v1, 0x4

    .line 86
    aget-byte v1, p1, v1

    .line 87
    .line 88
    int-to-long v1, v1

    .line 89
    invoke-static {v0, v1, v2}, LZ6/n;->t(LZ6/n;J)J

    .line 90
    .line 91
    .line 92
    :cond_1
    :goto_0
    iget-object v0, p0, LZ6/n$e;->a:LZ6/d;

    .line 93
    .line 94
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 95
    .line 96
    .line 97
    return-void
.end method
