.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e$a;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/view/View;

.field public final synthetic e:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;Landroid/view/View;)V
    .locals 0
    .param p1    # Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e$a;->e:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e$a;->d:Landroid/view/View;

    .line 7
    .line 8
    const p1, 0x7f0a0697

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/widget/ImageView;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e$a;->c:Landroid/widget/ImageView;

    .line 18
    .line 19
    const p1, 0x7f0a0696

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/widget/TextView;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e$a;->b:Landroid/widget/TextView;

    .line 29
    .line 30
    const p1, 0x7f0a0698

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e$a;->a:Landroid/widget/TextView;

    .line 40
    .line 41
    return-void
.end method
