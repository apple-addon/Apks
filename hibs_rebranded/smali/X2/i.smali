.class public LX2/i;
.super LX2/e;
.source "SourceFile"


# direct methods
.method public constructor <init>(LP2/c;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LX2/e;-><init>(LP2/c;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LX2/e;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "FitCenter.com.bumptech.glide.load.resource.bitmap"

    .line 2
    .line 3
    return-object v0
.end method

.method public transform(LP2/c;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p2, p1, p3, p4}, LX2/q;->b(Landroid/graphics/Bitmap;LP2/c;II)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
