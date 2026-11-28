.class public Lcom/auraudio/music/Activity/UsbHidActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$e;->b:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$e;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    const-string v0, "Failed"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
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
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$e;->b:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$e;->a:I

    .line 18
    .line 19
    iput v1, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->d:I

    .line 20
    .line 21
    return-void
.end method
