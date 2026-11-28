.class public LZ6/n$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->G0(ILZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/d;

.field public final synthetic b:I

.field public final synthetic c:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;LZ6/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$c;->c:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$c;->a:LZ6/d;

    .line 4
    .line 5
    iput p3, p0, LZ6/n$c;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "writeData onFailed: "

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
    const-string v1, "UsbHidDeviceManager"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget v0, p0, LZ6/n$c;->b:I

    .line 24
    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LZ6/n$c;->c:LZ6/n;

    .line 28
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    iget-object v1, p0, LZ6/n$c;->a:LZ6/d;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, LZ6/n;->G0(ILZ6/d;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, LZ6/n$c;->c:LZ6/n;

    .line 38
    .line 39
    const-string v1, ""

    .line 40
    .line 41
    invoke-static {v0, v1}, LZ6/n;->o(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, LZ6/n$c;->a:LZ6/d;

    .line 45
    .line 46
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n$c;->c:LZ6/n;

    .line 2
    .line 3
    new-instance v1, LZ6/n$c$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LZ6/n$c$a;-><init>(LZ6/n$c;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LZ6/n;->c1(LZ6/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
