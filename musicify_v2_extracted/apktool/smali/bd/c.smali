.class public abstract Lbd/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbd/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lbd/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public c:Lad/d;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x80000000

    .line 5
    .line 6
    invoke-static {v0, v0}, Led/l;->i(II)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput v0, p0, Lbd/c;->a:I

    .line 13
    .line 14
    iput v0, p0, Lbd/c;->b:I

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648"

    .line 20
    .line 21
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Lad/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lbd/c;->c:Lad/d;

    .line 2
    .line 3
    return-void
.end method

.method public final e(Lad/i;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final getRequest()Lad/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lbd/c;->c:Lad/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lad/i;)V
    .locals 1

    .line 1
    iget v0, p0, Lbd/c;->a:I

    .line 2
    .line 3
    iget p0, p0, Lbd/c;->b:I

    .line 4
    .line 5
    invoke-virtual {p1, v0, p0}, Lad/i;->c(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final i(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final k()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDestroy()V
    .locals 0

    .line 1
    return-void
.end method
