.class public Ld3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld3/f<",
        "Landroid/graphics/Bitmap;",
        "LX2/j;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/res/Resources;

.field public final b:LP2/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object p1

    invoke-virtual {p1}, LI2/l;->r()LP2/c;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Ld3/e;-><init>(Landroid/content/res/Resources;LP2/c;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;LP2/c;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ld3/e;->a:Landroid/content/res/Resources;

    .line 4
    iput-object p2, p0, Ld3/e;->b:LP2/c;

    return-void
.end method


# virtual methods
.method public a(LO2/l;)LO2/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LO2/l<",
            "LX2/j;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LX2/j;

    .line 2
    .line 3
    iget-object v1, p0, Ld3/e;->a:Landroid/content/res/Resources;

    .line 4
    .line 5
    invoke-interface {p1}, LO2/l;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/graphics/Bitmap;

    .line 10
    .line 11
    invoke-direct {v0, v1, p1}, LX2/j;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, LX2/k;

    .line 15
    .line 16
    iget-object v1, p0, Ld3/e;->b:LP2/c;

    .line 17
    .line 18
    invoke-direct {p1, v0, v1}, LX2/k;-><init>(LX2/j;LP2/c;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "GlideBitmapDrawableTranscoder.com.bumptech.glide.load.resource.transcode"

    .line 2
    .line 3
    return-object v0
.end method
