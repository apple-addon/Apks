.class public final LWc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWc/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LWc/c<",
        "Landroid/graphics/drawable/Drawable;",
        "[B>;"
    }
.end annotation


# instance fields
.field public final a:LLc/b;

.field public final b:LWc/a;

.field public final c:Lcom/apple/android/music/library3/librarypin/j;


# direct methods
.method public constructor <init>(LLc/b;LWc/a;Lcom/apple/android/music/library3/librarypin/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWc/b;->a:LLc/b;

    .line 5
    .line 6
    iput-object p2, p0, LWc/b;->b:LWc/a;

    .line 7
    .line 8
    iput-object p3, p0, LWc/b;->c:Lcom/apple/android/music/library3/librarypin/j;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(LKc/v;LIc/i;)LKc/v;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/v<",
            "Landroid/graphics/drawable/Drawable;",
            ">;",
            "LIc/i;",
            ")",
            "LKc/v<",
            "[B>;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LKc/v;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, LWc/b;->a:LLc/b;

    .line 18
    .line 19
    invoke-static {v0, p1}, LRc/e;->d(LLc/b;Landroid/graphics/Bitmap;)LRc/e;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p0, p0, LWc/b;->b:LWc/a;

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, LWc/a;->b(LKc/v;LIc/i;)LKc/v;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    instance-of v0, v0, LVc/c;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, LWc/b;->c:Lcom/apple/android/music/library3/librarypin/j;

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library3/librarypin/j;->b(LKc/v;LIc/i;)LKc/v;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return-object p0
.end method
