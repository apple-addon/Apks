.class public final Lׅ/jy1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/p90;

.field public B:Lׅ/ly1;

.field public K:F

.field public X:Lcom/auris/widget/player/LoadableDraggableButtonsBehavior;

.field public x:Lׅ/ky1;

.field public y:F

.field public final А:Landroid/graphics/PointF;

.field public В:Lׅ/ac;

.field public К:F

.field public Н:F

.field public Х:Lcom/auris/widget/MsgBus;

.field public у:F

.field public х:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/PointF;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/jy1;->А:Landroid/graphics/PointF;

    .line 10
    .line 11
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 12
    .line 13
    iput-object v0, p0, Lׅ/jy1;->Х:Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    return-void
.end method
