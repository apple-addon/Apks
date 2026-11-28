.class public Lcom/auraudio/music/ui/lyric/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->V(Landroid/view/View;)Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$c;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$c;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextColor(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$c;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/lyric/b;->z(Lcom/auraudio/music/ui/lyric/b;I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$c;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/lyric/b;->q(Lcom/auraudio/music/ui/lyric/b;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public b(II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$c;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextColor(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public c(II)V
    .locals 0

    .line 1
    return-void
.end method
