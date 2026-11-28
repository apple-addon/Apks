.class public Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->I3(Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;ILP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;->b:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;->a:I

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->z3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;I)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$b;->b:LP6/A;

    .line 9
    .line 10
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
