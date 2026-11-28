.class public Lcom/auraudio/music/ui/fragment/J0$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0;->t2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$k;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$k;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->k2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const p2, 0x7f08048d

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$k;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 17
    .line 18
    monitor-enter p2

    .line 19
    :try_start_0
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/J0$k;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 20
    .line 21
    invoke-static {p3, p1}, Lcom/auraudio/music/ui/fragment/J0;->l2(Lcom/auraudio/music/ui/fragment/J0;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$k;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/J0;->k2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$k;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->u1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1
.end method
