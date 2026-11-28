.class public Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFocusChange(Landroid/view/View;Z)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Ljava/util/HashMap;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1, p2}, Lcom/auraudio/music/onlinesource/tidal/b;->l(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const p2, 0x7f0600ca

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const p2, 0x7f0603dc

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 35
    .line 36
    .line 37
    :goto_0
    new-instance p2, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;

    .line 38
    .line 39
    invoke-direct {p2, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
