.class public Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->D3(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;->b()V

    return-void
.end method

.method private synthetic b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->C3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f13035f

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f13028f

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;->b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 12
    .line 13
    iget v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;->a:I

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->z3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;I)I

    .line 16
    .line 17
    .line 18
    new-instance v0, LB4/e5;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LB4/e5;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
