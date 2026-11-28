.class public Lcom/auraudio/music/widget/m$g;
.super LY7/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/m;->S()LY7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$g;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {p0}, LY7/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadingFailed(Ljava/lang/String;Landroid/view/View;LT7/b;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$g;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->R()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p2, Landroid/widget/ImageView;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "audio-meta-file://[common]"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/widget/m$g;->a:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->R()Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    check-cast p2, Landroid/widget/ImageView;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
