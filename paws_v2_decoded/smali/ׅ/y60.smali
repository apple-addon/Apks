.class public final Lׅ/y60;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/y60;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/y60;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final B(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final В(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/y60;->B:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/y60;->A:Ljava/lang/Object;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lׅ/y82;

    .line 9
    .line 10
    iget-object p1, v0, Lׅ/y82;->X:Landroid/view/View;

    .line 11
    .line 12
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->G(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    check-cast v0, Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 25
    .line 26
    invoke-static {v0}, Lׅ/y62;->А(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/y60;->B:I

    .line 2
    .line 3
    return-void
.end method
