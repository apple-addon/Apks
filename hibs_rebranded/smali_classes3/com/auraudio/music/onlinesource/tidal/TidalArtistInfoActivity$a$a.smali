.class public Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->onFocusChange(Landroid/view/View;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/16 v0, 0x16

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;

    .line 16
    .line 17
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/b;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;

    .line 24
    .line 25
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 26
    .line 27
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Ljava/util/HashMap;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/onlinesource/tidal/b;->n(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    const/16 p3, 0x15

    .line 40
    .line 41
    if-ne p2, p3, :cond_1

    .line 42
    .line 43
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;

    .line 44
    .line 45
    iget-object p2, p2, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 46
    .line 47
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/b;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;

    .line 52
    .line 53
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 54
    .line 55
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Ljava/util/HashMap;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/onlinesource/tidal/b;->m(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 63
    return p1
.end method
