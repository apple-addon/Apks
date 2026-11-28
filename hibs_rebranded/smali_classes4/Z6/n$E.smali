.class public LZ6/n$E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->Y(Ljava/lang/String;LZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LZ6/d;

.field public final synthetic c:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;Ljava/lang/String;LZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$E;->c:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$E;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LZ6/n$E;->b:LZ6/d;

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
    iget-object v0, p0, LZ6/n$E;->c:LZ6/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, LZ6/n;->A(LZ6/n;Z)Z

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "###authorization() \u8bbe\u5907\u6388\u6743\u5931\u8d25:"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "UsbHidDeviceManager"

    .line 25
    .line 26
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LZ6/n$E;->b:LZ6/d;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public onSuccess()V
    .locals 5

    .line 1
    iget-object v0, p0, LZ6/n$E;->c:LZ6/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x4

    .line 5
    new-array v2, v2, [B

    .line 6
    .line 7
    fill-array-data v2, :array_0

    .line 8
    .line 9
    .line 10
    new-instance v3, LZ6/n$E$a;

    .line 11
    .line 12
    invoke-direct {v3, p0}, LZ6/n$E$a;-><init>(LZ6/n$E;)V

    .line 13
    .line 14
    .line 15
    const/16 v4, 0x64

    .line 16
    .line 17
    invoke-static {v0, v2, v4, v1, v3}, LZ6/n;->u(LZ6/n;[BIILZ6/d;)V

    .line 18
    .line 19
    .line 20
    return-void

    :array_0
    .array-data 1
        0x30t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method
