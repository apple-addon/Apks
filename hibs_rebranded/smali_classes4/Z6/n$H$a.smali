.class public LZ6/n$H$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$H;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$H;


# direct methods
.method public constructor <init>(LZ6/n$H;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$H$a;->a:LZ6/n$H;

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
    const-string v1, "setSongInfo part "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LZ6/n$H$a;->a:LZ6/n$H;

    .line 12
    .line 13
    iget v1, v1, LZ6/n$H;->a:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " failed: "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "UsbHidDeviceManager"

    .line 31
    .line 32
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LZ6/n$H$a;->a:LZ6/n$H;

    .line 36
    .line 37
    iget-object v0, v0, LZ6/n$H;->c:LZ6/q;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-interface {v0, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 7

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "setSongInfo part "

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LZ6/n$H$a;->a:LZ6/n$H;

    .line 12
    .line 13
    iget v0, v0, LZ6/n$H;->a:I

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, "/"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LZ6/n$H$a;->a:LZ6/n$H;

    .line 24
    .line 25
    iget v0, v0, LZ6/n$H;->b:I

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, " success"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v0, "UsbHidDeviceManager"

    .line 40
    .line 41
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, LZ6/n$H$a;->a:LZ6/n$H;

    .line 45
    .line 46
    iget-object p1, p1, LZ6/n$H;->c:LZ6/q;

    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-interface {p1}, LZ6/q;->onSuccess()V

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object p1, p0, LZ6/n$H$a;->a:LZ6/n$H;

    .line 54
    .line 55
    iget-object v0, p1, LZ6/n$H;->g:LZ6/n;

    .line 56
    .line 57
    iget v1, p1, LZ6/n$H;->d:I

    .line 58
    .line 59
    iget-object v2, p1, LZ6/n$H;->e:[B

    .line 60
    .line 61
    iget v3, p1, LZ6/n$H;->f:I

    .line 62
    .line 63
    iget v4, p1, LZ6/n$H;->b:I

    .line 64
    .line 65
    iget v5, p1, LZ6/n$H;->a:I

    .line 66
    .line 67
    add-int/lit8 v5, v5, 0x1

    .line 68
    .line 69
    iget-object v6, p1, LZ6/n$H;->c:LZ6/q;

    .line 70
    .line 71
    invoke-static/range {v0 .. v6}, LZ6/n;->B(LZ6/n;I[BIIILZ6/q;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
