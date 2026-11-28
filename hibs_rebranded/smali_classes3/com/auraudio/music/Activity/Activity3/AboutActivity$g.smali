.class public Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;
.super Landroid/text/style/ClickableSpan;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/AboutActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/AboutActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;->b:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;->b:Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;->a:I

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->M3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
