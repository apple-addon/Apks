.class public final Lru/rustore/sdk/pay/internal/d8;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageUrl"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p2, :cond_2

    .line 2
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, p2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p2

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    .line 5
    new-instance v2, Lׅ/nj1;

    .line 6
    invoke-direct {v2, v1, p2}, Lׅ/oj1;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 7
    iget p2, v2, Lׅ/oj1;->X:F

    cmpl-float p2, p2, p3

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    const p2, 0x3d4ccccd    # 0.05f

    .line 8
    iget-object v1, v2, Lׅ/oj1;->A:Landroid/graphics/Paint;

    cmpl-float p2, p3, p2

    if-lez p2, :cond_1

    .line 9
    iget-object p2, v2, Lׅ/oj1;->х:Landroid/graphics/BitmapShader;

    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 11
    :goto_0
    iput p3, v2, Lׅ/oj1;->X:F

    .line 12
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :goto_1
    move-object v0, v2

    .line 13
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_3

    .line 14
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    .line 15
    :cond_3
    new-instance p2, Lru/rustore/sdk/pay/internal/d8$a;

    invoke-direct {p2, v0, p3}, Lru/rustore/sdk/pay/internal/d8$a;-><init>(Lׅ/oj1;F)V

    invoke-static {p0, p1, p2}, Lru/rustore/sdk/imaging/ImageLoaderExtensionsKt;->load(Landroid/widget/ImageView;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static synthetic a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const/4 p3, 0x0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    return-void
.end method
