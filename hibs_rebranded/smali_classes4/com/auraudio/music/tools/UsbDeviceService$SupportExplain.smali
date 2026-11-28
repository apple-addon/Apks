.class public Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/UsbDeviceService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SupportExplain"
.end annotation


# instance fields
.field private explain:Ljava/lang/String;

.field private language:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->language:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->explain:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getExplain()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->explain:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLanguage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->language:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
