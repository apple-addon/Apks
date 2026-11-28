.class public final synthetic Lcom/auraudio/music/Activity/d4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/d4;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    return-void
.end method


# virtual methods
.method public final onUsbPrepared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/d4;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->x3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    return-void
.end method
