.class public final Lc6/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/b$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/graphics/Bitmap;

.field public final b:Li6/k;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;Li6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc6/b;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput-object p2, p0, Lc6/b;->b:Li6/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
    new-instance p1, Lc6/f;

    .line 2
    .line 3
    iget-object v0, p0, Lc6/b;->b:Li6/k;

    .line 4
    .line 5
    iget-object v0, v0, Li6/k;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 12
    .line 13
    iget-object p0, p0, Lc6/b;->a:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    invoke-direct {v1, v0, p0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    sget-object v0, LZ5/f;->MEMORY:LZ5/f;

    .line 20
    .line 21
    invoke-direct {p1, v1, p0, v0}, Lc6/f;-><init>(Landroid/graphics/drawable/Drawable;ZLZ5/f;)V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method
