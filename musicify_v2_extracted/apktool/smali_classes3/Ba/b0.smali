.class public final synthetic LBa/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LBa/j0;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, LBa/b0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/b0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LO0/c$b;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LBa/b0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/b0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LBa/b0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LO1/l;

    .line 7
    .line 8
    check-cast p2, LO1/n;

    .line 9
    .line 10
    iget-wide v0, p1, LO1/l;->a:J

    .line 11
    .line 12
    const/16 p1, 0x20

    .line 13
    .line 14
    shr-long/2addr v0, p1

    .line 15
    long-to-int v0, v0

    .line 16
    iget-object p0, p0, LBa/b0;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LO0/c$b;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-interface {p0, v1, v0, p2}, LO0/c$b;->a(IILO1/n;)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    int-to-long v2, p0

    .line 26
    shl-long p0, v2, p1

    .line 27
    .line 28
    int-to-long v0, v1

    .line 29
    const-wide v2, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr v0, v2

    .line 35
    or-long/2addr p0, v0

    .line 36
    new-instance p2, LO1/j;

    .line 37
    .line 38
    invoke-direct {p2, p0, p1}, LO1/j;-><init>(J)V

    .line 39
    .line 40
    .line 41
    return-object p2

    .line 42
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    const/4 p2, 0x7

    .line 50
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    iget-object p0, p0, LBa/b0;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p0, LBa/j0;

    .line 57
    .line 58
    invoke-virtual {p0, p1, p2}, LBa/j0;->a(Lz0/n;I)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
