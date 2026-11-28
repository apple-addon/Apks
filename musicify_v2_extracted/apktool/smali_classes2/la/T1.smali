.class public final synthetic Lla/T1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Loi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/T1;->a:Loi/l;

    .line 5
    .line 6
    iput p2, p0, Lla/T1;->b:I

    .line 7
    .line 8
    iput p3, p0, Lla/T1;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LO1/c;

    .line 2
    .line 3
    const-string v0, "$this$offset"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget p1, p0, Lla/T1;->b:I

    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lla/T1;->a:Loi/l;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 v0, 0x0

    .line 27
    cmpg-float v1, p1, v0

    .line 28
    .line 29
    if-gez v1, :cond_0

    .line 30
    .line 31
    move p1, v0

    .line 32
    :cond_0
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget p0, p0, Lla/T1;->c:I

    .line 37
    .line 38
    add-int/2addr p1, p0

    .line 39
    int-to-long p0, p1

    .line 40
    const/16 v0, 0x20

    .line 41
    .line 42
    shl-long/2addr p0, v0

    .line 43
    const/4 v0, 0x0

    .line 44
    int-to-long v0, v0

    .line 45
    const-wide v2, 0xffffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    and-long/2addr v0, v2

    .line 51
    or-long/2addr p0, v0

    .line 52
    new-instance v0, LO1/j;

    .line 53
    .line 54
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 55
    .line 56
    .line 57
    return-object v0
.end method
