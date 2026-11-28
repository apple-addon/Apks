.class public Lcom/auraudio/music/ui/adapters3/r$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters3/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:Lcom/auraudio/music/ui/adapters3/r$c;

.field public final synthetic c:Lcom/auraudio/music/ui/adapters3/r;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/r;ILcom/auraudio/music/ui/adapters3/r$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$b;->c:Lcom/auraudio/music/ui/adapters3/r;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/adapters3/r$b;->a:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters3/r$b;->b:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$b;->b:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/r$b;->c:Lcom/auraudio/music/ui/adapters3/r;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters3/r;->c(Lcom/auraudio/music/ui/adapters3/r;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setButtonDrawable(I)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r$b;->b:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 v0, 0x1

    .line 23
    xor-int/2addr p1, v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/r$b;->c:Lcom/auraudio/music/ui/adapters3/r;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters3/r;->d(Lcom/auraudio/music/ui/adapters3/r;)Lt5/S$b;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/r$b;->c:Lcom/auraudio/music/ui/adapters3/r;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters3/r;->d(Lcom/auraudio/music/ui/adapters3/r;)Lt5/S$b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v2, p0, Lcom/auraudio/music/ui/adapters3/r$b;->a:I

    .line 39
    .line 40
    invoke-interface {v1, v2, p1}, Lt5/S$b;->onChecked(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return v0
.end method
