.class public Lcom/auraudio/music/ui/view/MyViewGroup$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/MyViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/MyViewGroup;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/MyViewGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup$b;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    float-to-int p1, p1

    .line 12
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    float-to-int p2, p2

    .line 17
    const/16 v0, 0x12c

    .line 18
    .line 19
    if-ge p1, v0, :cond_0

    .line 20
    .line 21
    const/16 p1, 0x3c

    .line 22
    .line 23
    if-ge p2, p1, :cond_0

    .line 24
    .line 25
    new-instance p1, LP6/l0;

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/ui/view/MyViewGroup$b;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 28
    .line 29
    invoke-static {p2}, Lcom/auraudio/music/ui/view/MyViewGroup;->d(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, p2}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/ui/view/MyViewGroup$b;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 37
    .line 38
    invoke-static {p2}, Lcom/auraudio/music/ui/view/MyViewGroup;->e(Lcom/auraudio/music/ui/view/MyViewGroup;)[Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, LP6/l0;->A([Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, LP6/l0;->U()V

    .line 46
    .line 47
    .line 48
    :cond_0
    const/4 p1, 0x0

    .line 49
    return p1
.end method
