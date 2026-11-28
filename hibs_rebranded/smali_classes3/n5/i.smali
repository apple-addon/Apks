.class public Ln5/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Landroid/hardware/usb/UsbDevice;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln5/i;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Ln5/i;->b:Landroid/hardware/usb/UsbDevice;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ln5/i;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Landroid/hardware/usb/UsbDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Ln5/i;->b:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object v0
.end method
