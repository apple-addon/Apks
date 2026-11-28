.class public final Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomOutTransition;
.super Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/list/TransType$TransTypeZoomOut;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PowerListZoomOutTransition"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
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
