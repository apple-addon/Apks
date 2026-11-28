.class public LZ6/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public c:Landroid/hardware/usb/UsbInterface;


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
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LZ6/p;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LZ6/p;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public c()Landroid/hardware/usb/UsbInterface;
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/p;->c:Landroid/hardware/usb/UsbInterface;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, LZ6/p;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public e(I)V
    .locals 0

    .line 1
    iput p1, p0, LZ6/p;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public f(Landroid/hardware/usb/UsbInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/p;->c:Landroid/hardware/usb/UsbInterface;

    .line 2
    .line 3
    return-void
.end method
