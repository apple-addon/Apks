.class public LZ6/n$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->f1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$n;->a:LZ6/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string p1, "UsbHidDeviceManager"

    .line 2
    .line 3
    const-string v0, "rebootUsbHid onFaild"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    const-string v0, "UsbHidDeviceManager"

    .line 2
    .line 3
    const-string v1, "rebootUsbHid onSuccess"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
