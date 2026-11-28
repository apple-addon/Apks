.class public final synthetic Lwa/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lwa/A;->a:I

    .line 5
    .line 6
    iput p2, p0, Lwa/A;->b:I

    .line 7
    .line 8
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
    iget p1, p0, Lwa/A;->a:I

    .line 9
    .line 10
    int-to-long v0, p1

    .line 11
    const/16 p1, 0x20

    .line 12
    .line 13
    shl-long/2addr v0, p1

    .line 14
    iget p0, p0, Lwa/A;->b:I

    .line 15
    .line 16
    int-to-long p0, p0

    .line 17
    const-wide v2, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr p0, v2

    .line 23
    or-long/2addr p0, v0

    .line 24
    new-instance v0, LO1/j;

    .line 25
    .line 26
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
