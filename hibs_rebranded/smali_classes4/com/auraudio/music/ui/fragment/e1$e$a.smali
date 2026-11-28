.class public Lcom/auraudio/music/ui/fragment/e1$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/e1$e;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/e1$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1$e;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCheckHasScan(Z)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/e1;->x1(Lcom/auraudio/music/ui/fragment/e1;)Landroid/os/Handler;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Lcom/auraudio/music/ui/fragment/e1$e$a$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/e1$e$a$a;-><init>(Lcom/auraudio/music/ui/fragment/e1$e$a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 21
    .line 22
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->FILTER_NOSONG_FILE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 23
    .line 24
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->b:Z

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 27
    .line 28
    iget-object v2, v2, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/e1;->C1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/e1;->E1(Lcom/auraudio/music/ui/fragment/e1;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 50
    .line 51
    new-instance v0, Landroid/content/Intent;

    .line 52
    .line 53
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Scan_appoint:Ljava/lang/String;

    .line 54
    .line 55
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/e1;->F1(Lcom/auraudio/music/ui/fragment/e1;Landroid/content/Intent;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 64
    .line 65
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 70
    .line 71
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->E1(Lcom/auraudio/music/ui/fragment/e1;)Landroid/content/Intent;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method
