.class public Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/VolumeDialog2;->m(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(ZI)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->d(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->e(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 35
    .line 36
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->f(Lcom/auraudio/music/ui/widgets/VolumeDialog2;I)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->setVolume(I)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method
