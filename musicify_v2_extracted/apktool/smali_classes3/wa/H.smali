.class public final synthetic Lwa/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lwa/H;->a:I

    .line 5
    .line 6
    iput p2, p0, Lwa/H;->b:I

    .line 7
    .line 8
    iput p3, p0, Lwa/H;->c:I

    .line 9
    .line 10
    iput p4, p0, Lwa/H;->d:I

    .line 11
    .line 12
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
    iget p1, p0, Lwa/H;->a:I

    .line 9
    .line 10
    iget v0, p0, Lwa/H;->b:I

    .line 11
    .line 12
    add-int/2addr p1, v0

    .line 13
    iget v0, p0, Lwa/H;->c:I

    .line 14
    .line 15
    iget p0, p0, Lwa/H;->d:I

    .line 16
    .line 17
    add-int/2addr v0, p0

    .line 18
    int-to-long p0, p1

    .line 19
    const/16 v1, 0x20

    .line 20
    .line 21
    shl-long/2addr p0, v1

    .line 22
    int-to-long v0, v0

    .line 23
    const-wide v2, 0xffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    and-long/2addr v0, v2

    .line 29
    or-long/2addr p0, v0

    .line 30
    new-instance v0, LO1/j;

    .line 31
    .line 32
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method
