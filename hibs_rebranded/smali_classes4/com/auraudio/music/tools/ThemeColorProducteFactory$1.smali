.class Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO0/b$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$imageBitmap:Landroid/graphics/Bitmap;

.field final synthetic val$layout:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>(Landroid/widget/RelativeLayout;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;->val$layout:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;->val$imageBitmap:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onGenerated(LO0/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LO0/b;->o()LO0/b$e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LO0/b$e;->e()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;->val$layout:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->access$000(ILandroid/widget/RelativeLayout;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;->val$imageBitmap:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;->val$layout:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->access$100(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method
