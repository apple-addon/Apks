.class public Lcom/auraudio/music/Activity/UsbHidActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->W3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/UsbHidActivity$h;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$h;->b(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final synthetic b(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    const v1, 0x7f0a0996

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->R3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->K3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onSuccess([B)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LZ6/n;->w0()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->R3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/Activity/v4;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/v4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$h;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$l;->a(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->T3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$h;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->J3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
