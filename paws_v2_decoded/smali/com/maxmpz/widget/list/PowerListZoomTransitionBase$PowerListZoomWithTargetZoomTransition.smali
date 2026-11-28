.class public final Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;
.super Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/list/TransType$TransTypeZoomWithTargetZoom;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PowerListZoomWithTargetZoomTransition"
.end annotation


# instance fields
.field public final X:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;->X:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 0

    .line 1
    move-object p4, p7

    .line 2
    move p7, p6

    .line 3
    move p6, p5

    .line 4
    const/4 p5, 0x0

    .line 5
    move-object p3, p2

    .line 6
    move-object p2, p1

    .line 7
    move-object p1, p0

    .line 8
    invoke-virtual/range {p1 .. p7}, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;->Х(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;Lׅ/f32;ZZZ)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    return p2
.end method

.method public final А()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;->X:I

    .line 2
    .line 3
    return v0
.end method
