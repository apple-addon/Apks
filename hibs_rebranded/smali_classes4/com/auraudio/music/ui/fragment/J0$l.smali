.class public Lcom/auraudio/music/ui/fragment/J0$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/MainMusicActivity$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0;->z2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    const-string v0, "#FFFFFF"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->w1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->x1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->y1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public b(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/tools/BitmapTool;->generateBitmapAverage(Landroid/graphics/Bitmap;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Lcom/auraudio/music/tools/BitmapTool;->isMainWhite(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    const-string p2, "#FFFFFF"

    .line 14
    .line 15
    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const-string p1, "#000000"

    .line 22
    .line 23
    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->w1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->x1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$l;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->y1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
