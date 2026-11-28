.class public Lcom/auraudio/xqrcode/ui/CaptureActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/xqrcode/ui/a$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/xqrcode/ui/CaptureActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/xqrcode/ui/CaptureActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/xqrcode/ui/CaptureActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$a;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/xqrcode/ui/CaptureActivity$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/CaptureActivity$a;->c()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;)V
    .locals 1
    .param p1    # Ljava/lang/Exception;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$a;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 4
    .line 5
    new-instance v0, Lk7/b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lk7/b;-><init>(Lcom/auraudio/xqrcode/ui/CaptureActivity$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$a;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->L2()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$a;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->M2()V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public final synthetic c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/CaptureActivity$a;->a:Lcom/auraudio/xqrcode/ui/CaptureActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->N2(Landroid/app/Activity;)Landroid/app/AlertDialog;

    .line 4
    .line 5
    .line 6
    return-void
.end method
