.class public final Li1/o;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Li1/j;

.field public final c:I

.field public final d:I

.field public final e:I

.field public f:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/util/List;Li1/j;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Li1/x;",
            ">;",
            "Li1/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Li1/o;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Li1/o;->b:Li1/j;

    .line 4
    invoke-virtual {p0}, Li1/o;->a()Landroid/view/MotionEvent;

    move-result-object p2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getClassification()I

    move-result p2

    goto :goto_0

    :cond_0
    move p2, v0

    .line 5
    :goto_0
    iput p2, p0, Li1/o;->c:I

    .line 6
    invoke-virtual {p0}, Li1/o;->a()Landroid/view/MotionEvent;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getButtonState()I

    move-result p2

    goto :goto_1

    :cond_1
    move p2, v0

    :goto_1
    iput p2, p0, Li1/o;->d:I

    .line 7
    invoke-virtual {p0}, Li1/o;->a()Landroid/view/MotionEvent;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getMetaState()I

    move-result p2

    goto :goto_2

    :cond_2
    move p2, v0

    :goto_2
    iput p2, p0, Li1/o;->e:I

    .line 8
    invoke-virtual {p0}, Li1/o;->a()Landroid/view/MotionEvent;

    move-result-object p2

    const/4 v1, 0x1

    const/4 v2, 0x3

    const/4 v3, 0x2

    if-eqz p2, :cond_6

    .line 9
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    if-eqz p1, :cond_5

    if-eq p1, v1, :cond_4

    if-eq p1, v3, :cond_3

    packed-switch p1, :pswitch_data_0

    goto :goto_6

    :pswitch_0
    const/4 v0, 0x5

    goto :goto_6

    :pswitch_1
    const/4 v0, 0x4

    goto :goto_6

    :pswitch_2
    const/4 v0, 0x6

    goto :goto_6

    :cond_3
    :pswitch_3
    move v0, v2

    goto :goto_6

    :cond_4
    :goto_3
    :pswitch_4
    move v0, v3

    goto :goto_6

    :cond_5
    :goto_4
    :pswitch_5
    move v0, v1

    goto :goto_6

    .line 10
    :cond_6
    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    :goto_5
    if-ge v0, p2, :cond_3

    .line 11
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 12
    check-cast v4, Li1/x;

    .line 13
    invoke-static {v4}, LOc/c;->g(Li1/x;)Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_3

    .line 14
    :cond_7
    invoke-static {v4}, LOc/c;->e(Li1/x;)Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_4

    :cond_8
    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    .line 15
    :goto_6
    iput v0, p0, Li1/o;->f:I

    return-void

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()Landroid/view/MotionEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Li1/o;->b:Li1/j;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Li1/j;->b:Li1/z;

    .line 6
    .line 7
    iget-object p0, p0, Li1/z;->b:Landroid/view/MotionEvent;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method
