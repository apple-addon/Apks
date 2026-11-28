.class public LW7/d;
.super LW7/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW7/d$a;
    }
.end annotation


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LW7/c;-><init>(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 2

    .line 1
    instance-of p3, p2, LX7/b;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance p3, LW7/d$a;

    .line 6
    .line 7
    iget v0, p0, LW7/c;->a:I

    .line 8
    .line 9
    iget v1, p0, LW7/c;->b:I

    .line 10
    .line 11
    invoke-direct {p3, p1, v0, v1}, LW7/d$a;-><init>(Landroid/graphics/Bitmap;II)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, p3}, LX7/a;->b(Landroid/graphics/drawable/Drawable;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string p2, "ImageAware should wrap ImageView. ImageViewAware is expected."

    .line 21
    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method
