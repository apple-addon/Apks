.class public Lcom/auraudio/music/ui/widgets/BezierCurveChart$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;)I
    .locals 1

    .line 1
    iget p1, p1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 2
    .line 3
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 4
    .line 5
    mul-float p1, p1, v0

    .line 6
    .line 7
    iget p2, p2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;->a:F

    .line 8
    .line 9
    mul-float p2, p2, v0

    .line 10
    .line 11
    sub-float/2addr p1, p2

    .line 12
    float-to-int p1, p1

    .line 13
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a$a;->a(Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
