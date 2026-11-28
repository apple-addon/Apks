.class public final Lcom/apple/android/music/common/views/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/c0$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/c0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/d0;->a:Lcom/apple/android/music/common/views/c0$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/d0;->a:Lcom/apple/android/music/common/views/c0$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/views/H;->a:Landroid/view/View;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    invoke-interface {v0, p0}, Lcom/apple/android/music/common/views/f0$a;->d(Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
