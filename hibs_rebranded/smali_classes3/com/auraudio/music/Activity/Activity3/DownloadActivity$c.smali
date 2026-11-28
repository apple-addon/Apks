.class public Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->T3(Ljava/lang/String;)V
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->R3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f1303fa

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->S3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->R3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, Lh5/i;->j(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->K3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Z)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->J3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)LM6/w0;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, LM6/w0;->onResume()V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->I3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->R3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const v1, 0x7f1303f9

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->S3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
