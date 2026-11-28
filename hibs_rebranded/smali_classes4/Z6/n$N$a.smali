.class public LZ6/n$N$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$N;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$N;


# direct methods
.method public constructor <init>(LZ6/n$N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$N$a;->a:LZ6/n$N;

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
    .locals 7

    .line 1
    iget-object v0, p0, LZ6/n$N$a;->a:LZ6/n$N;

    .line 2
    .line 3
    iget-object v1, v0, LZ6/n$N;->e:LZ6/n;

    .line 4
    .line 5
    iget v2, v0, LZ6/n$N;->b:I

    .line 6
    .line 7
    iget v3, v0, LZ6/n$N;->c:I

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v4, "read failed: "

    .line 15
    .line 16
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iget-object p1, p0, LZ6/n$N$a;->a:LZ6/n$N;

    .line 27
    .line 28
    iget-object v5, p1, LZ6/n$N;->a:LZ6/q;

    .line 29
    .line 30
    iget v6, p1, LZ6/n$N;->d:I

    .line 31
    .line 32
    invoke-static/range {v1 .. v6}, LZ6/n;->P(LZ6/n;IILjava/lang/String;LZ6/q;I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onSuccess([B)V
    .locals 1

    .line 1
    const-string p1, "UsbHidDeviceManager"

    .line 2
    .line 3
    const-string v0, "endAlbumArtTransfer() onSuccess"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LZ6/n$N$a;->a:LZ6/n$N;

    .line 9
    .line 10
    iget-object p1, p1, LZ6/n$N;->a:LZ6/q;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, LZ6/q;->onSuccess()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
