.class public Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->Q3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 2
    .param p1    # Ljava/lang/Boolean;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->L3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;Z)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->M3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->M3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f1303f9

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$d;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
