.class public Ld3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld3/f<",
        "Lc3/a;",
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ld3/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld3/f<",
            "Landroid/graphics/Bitmap;",
            "LX2/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld3/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld3/f<",
            "Landroid/graphics/Bitmap;",
            "LX2/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld3/c;->a:Ld3/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LO2/l;)LO2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "Lc3/a;",
            ">;)",
            "LO2/l<",
            "LZ2/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LO2/l;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lc3/a;

    .line 6
    .line 7
    invoke-virtual {p1}, Lc3/a;->a()LO2/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Ld3/c;->a:Ld3/f;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Ld3/f;->a(LO2/l;)LO2/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Lc3/a;->b()LO2/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "GifBitmapWrapperDrawableTranscoder.com.bumptech.glide.load.resource.transcode"

    .line 2
    .line 3
    return-object v0
.end method
