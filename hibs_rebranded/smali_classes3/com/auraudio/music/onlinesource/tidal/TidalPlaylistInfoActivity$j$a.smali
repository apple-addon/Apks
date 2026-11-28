.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 4
    .line 5
    const v0, 0x7f1306d2

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j$a;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
