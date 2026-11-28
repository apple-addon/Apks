.class public Lcom/auraudio/music/Activity/EqActivity$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/EqActivity;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$n;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDecodeFailed(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$n;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 6
    .line 7
    const v0, 0x7f130561

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onDecoded(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$n;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->s4(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
