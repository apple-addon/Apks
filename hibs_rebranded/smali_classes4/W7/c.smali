.class public LW7/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW7/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW7/c$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LW7/c;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, LW7/c;->a:I

    .line 5
    iput p2, p0, LW7/c;->b:I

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
    new-instance p3, LW7/c$a;

    .line 6
    .line 7
    iget v0, p0, LW7/c;->a:I

    .line 8
    .line 9
    iget v1, p0, LW7/c;->b:I

    .line 10
    .line 11
    invoke-direct {p3, p1, v0, v1}, LW7/c$a;-><init>(Landroid/graphics/Bitmap;II)V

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
