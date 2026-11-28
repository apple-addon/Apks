.class public Landroidx/transition/d$f;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/d;->createAnimator(Landroid/view/ViewGroup;Landroidx/transition/Y;Landroidx/transition/Y;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/transition/d$i;

.field public final synthetic b:Landroidx/transition/d;

.field private final mViewBounds:Landroidx/transition/d$i;


# direct methods
.method public constructor <init>(Landroidx/transition/d;Landroidx/transition/d$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/d$f;->b:Landroidx/transition/d;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/transition/d$f;->a:Landroidx/transition/d$i;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Landroidx/transition/d$f;->mViewBounds:Landroidx/transition/d$i;

    .line 9
    .line 10
    return-void
.end method
