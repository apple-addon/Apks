.class public final Lc6/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/e$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/graphics/drawable/Drawable;

.field public final b:Li6/k;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Li6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc6/e;->a:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    iput-object p2, p0, Lc6/e;->b:Li6/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lc6/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lc6/e;->a:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    sget-object v0, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 4
    .line 5
    instance-of v0, p1, Landroid/graphics/drawable/VectorDrawable;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p1, Lw5/f;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    new-instance v1, Lc6/f;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object p0, p0, Lc6/e;->b:Li6/k;

    .line 22
    .line 23
    iget-object v2, p0, Li6/k;->b:Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    iget-object v3, p0, Li6/k;->d:Lj6/g;

    .line 26
    .line 27
    iget-object v4, p0, Li6/k;->e:Lj6/f;

    .line 28
    .line 29
    iget-boolean v5, p0, Li6/k;->f:Z

    .line 30
    .line 31
    invoke-static {p1, v2, v3, v4, v5}, Ln6/i;->a(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lj6/g;Lj6/f;Z)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object p0, p0, Li6/k;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 42
    .line 43
    invoke-direct {v2, p0, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 44
    .line 45
    .line 46
    move-object p1, v2

    .line 47
    :cond_2
    sget-object p0, LZ5/f;->MEMORY:LZ5/f;

    .line 48
    .line 49
    invoke-direct {v1, p1, v0, p0}, Lc6/f;-><init>(Landroid/graphics/drawable/Drawable;ZLZ5/f;)V

    .line 50
    .line 51
    .line 52
    return-object v1
.end method
