.class public final synthetic Lcom/auraudio/music/Activity/a4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

.field public final synthetic b:LZ6/n;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;LZ6/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Activity/a4;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/a4;->b:LZ6/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/a4;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/a4;->b:LZ6/n;

    invoke-static {v0, v1, p1, p2}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->v3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;LZ6/n;Landroid/widget/CompoundButton;Z)V

    return-void
.end method
