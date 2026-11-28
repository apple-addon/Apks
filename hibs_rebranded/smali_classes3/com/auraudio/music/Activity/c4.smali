.class public final synthetic Lcom/auraudio/music/Activity/c4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/c4;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/c4;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->x3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;Landroid/content/DialogInterface;)V

    return-void
.end method
