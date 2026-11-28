.class public LZ6/n$A$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$A;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$A;


# direct methods
.method public constructor <init>(LZ6/n$A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$A$a;->a:LZ6/n$A;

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
    iget-object v0, p0, LZ6/n$A$a;->a:LZ6/n$A;

    .line 2
    .line 3
    iget-object v0, v0, LZ6/n$A;->a:LZ6/d;

    .line 4
    .line 5
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "###getDeviceInfo() \u83b7\u53d6\u8bbe\u5907\u4fe1\u606f "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LZ6/n$A$a;->a:LZ6/n$A;

    .line 19
    .line 20
    iget-byte v1, v1, LZ6/n$A;->b:B

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, " \u5931\u8d25:"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onSuccess([B)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n$A$a;->a:LZ6/n$A;

    .line 2
    .line 3
    iget-object v0, v0, LZ6/n$A;->a:LZ6/d;

    .line 4
    .line 5
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
