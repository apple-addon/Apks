.class public Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/RepeatingImageButton;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/RepeatingImageButton;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;->a:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;->a:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a(Lcom/auraudio/music/ui/widgets/RepeatingImageButton;Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;->a:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->isPressed()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;->a:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->b(Lcom/auraudio/music/ui/widgets/RepeatingImageButton;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {v0, p0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
