.class public final synthetic LK/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lui/a;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(FLui/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LK/g1;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LK/g1;->b:Lui/a;

    .line 7
    .line 8
    iput p3, p0, LK/g1;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lw1/L;

    .line 2
    .line 3
    new-instance v0, Lw1/k;

    .line 4
    .line 5
    iget v1, p0, LK/g1;->a:F

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LK/g1;->b:Lui/a;

    .line 12
    .line 13
    invoke-static {v1, v2}, Lui/j;->k(Ljava/lang/Comparable;Lui/b;)Ljava/lang/Comparable;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget p0, p0, LK/g1;->c:I

    .line 24
    .line 25
    invoke-direct {v0, v1, v2, p0}, Lw1/k;-><init>(FLui/a;I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, v0}, Lw1/H;->m(Lw1/L;Lw1/k;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
