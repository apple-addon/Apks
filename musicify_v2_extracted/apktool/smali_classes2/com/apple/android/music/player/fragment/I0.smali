.class public final Lcom/apple/android/music/player/fragment/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lad/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lad/g<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/B;

.field public final synthetic b:Lq8/Xf;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/B;Lq8/Xf;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/B;",
            "Lq8/Xf;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/I0;->a:Lkotlin/jvm/internal/B;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/I0;->b:Lq8/Xf;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/I0;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Ljava/lang/Object;LIc/a;Z)V
    .locals 2

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const-string v0, "model"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "dataSource"

    .line 9
    .line 10
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    if-eqz p4, :cond_3

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    iget-object p4, p0, Lcom/apple/android/music/player/fragment/I0;->b:Lq8/Xf;

    .line 28
    .line 29
    if-eqz p4, :cond_0

    .line 30
    .line 31
    iget-object v0, p4, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, p3

    .line 35
    :goto_0
    if-eqz p4, :cond_1

    .line 36
    .line 37
    iget-object v1, p4, Lq8/Xf;->X:Landroid/view/View;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v1, p3

    .line 41
    :goto_1
    if-eqz p4, :cond_2

    .line 42
    .line 43
    iget-object p3, p4, Lq8/Xf;->Y:Landroid/view/View;

    .line 44
    .line 45
    :cond_2
    invoke-static {v0, v1, p3, p1}, Lcom/apple/android/music/player/g1;->a(Landroid/view/TextureView;Landroid/view/View;Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/I0;->c:Loi/a;

    .line 49
    .line 50
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_3
    instance-of p1, p2, LV8/e;

    .line 54
    .line 55
    xor-int/lit8 p1, p1, 0x1

    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/I0;->a:Lkotlin/jvm/internal/B;

    .line 58
    .line 59
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 60
    .line 61
    return-void
.end method

.method public final j(LKc/q;Ljava/lang/Object;Lbd/i;)V
    .locals 0

    .line 1
    const-string p1, "target"

    .line 2
    .line 3
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/I0;->a:Lkotlin/jvm/internal/B;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 15
    .line 16
    return-void
.end method
