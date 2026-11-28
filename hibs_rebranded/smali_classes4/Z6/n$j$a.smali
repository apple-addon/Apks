.class public LZ6/n$j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$j;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$j;


# direct methods
.method public constructor <init>(LZ6/n$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$j$a;->a:LZ6/n$j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
    iget-object v0, p0, LZ6/n$j$a;->a:LZ6/n$j;

    .line 22
    .line 23
    iget-object v0, v0, LZ6/n$j;->a:LZ6/d;

    .line 24
    .line 25
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onSuccess([B)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###bytes:"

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
    iget-object v0, p0, LZ6/n$j$a;->a:LZ6/n$j;

    .line 26
    .line 27
    iget-object v0, v0, LZ6/n$j;->b:LZ6/n;

    .line 28
    .line 29
    invoke-virtual {v0}, LZ6/n;->P0()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object v0, p0, LZ6/n$j$a;->a:LZ6/n$j;

    .line 36
    .line 37
    iget-object v0, v0, LZ6/n$j;->a:LZ6/d;

    .line 38
    .line 39
    array-length v1, p1

    .line 40
    const/4 v2, 0x6

    .line 41
    invoke-static {p1, v2, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, LZ6/n$j$a;->a:LZ6/n$j;

    .line 50
    .line 51
    iget-object v0, v0, LZ6/n$j;->a:LZ6/d;

    .line 52
    .line 53
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method
