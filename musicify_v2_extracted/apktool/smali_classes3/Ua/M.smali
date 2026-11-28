.class public final LUa/M;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:LUa/L;


# direct methods
.method public constructor <init>(LUa/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUa/M;->a:LUa/L;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LUa/M;->a:LUa/L;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, LUa/L;->k:Landroid/graphics/BitmapShader;

    .line 10
    .line 11
    iget-object v0, p0, LUa/L;->l:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object p1, p0, LUa/L;->l:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    return-void
.end method
