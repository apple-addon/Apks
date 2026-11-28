.class public final Lׅ/ea0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:Z

.field public А:Landroid/view/View;

.field public final В:I

.field public final х:Landroid/graphics/PointF;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, -0x1

    const/4 v2, 0x0

    .line 1
    invoke-direct {p0, p1, v1, v2, v0}, Lׅ/ea0;-><init>(IILandroid/view/View;Z)V

    return-void
.end method

.method public constructor <init>(IILandroid/view/View;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lׅ/ea0;->В:I

    .line 4
    iput-boolean p4, p0, Lׅ/ea0;->B:Z

    .line 5
    iput-object p3, p0, Lׅ/ea0;->А:Landroid/view/View;

    .line 6
    iput p2, p0, Lׅ/ea0;->A:I

    .line 7
    new-instance p1, Landroid/graphics/PointF;

    invoke-direct {p1}, Landroid/graphics/PointF;-><init>()V

    iput-object p1, p0, Lׅ/ea0;->х:Landroid/graphics/PointF;

    return-void
.end method
