.class public final synthetic LX2/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LX2/A;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LX2/A;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, LK1/f;

    .line 9
    .line 10
    iget p0, p2, LK1/f;->a:F

    .line 11
    .line 12
    new-instance v0, LK1/f$a;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LK1/f$a;-><init>(F)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lz1/H;->D:Lz1/I;

    .line 18
    .line 19
    invoke-static {v0, p0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance v0, LK1/f$c;

    .line 24
    .line 25
    iget v1, p2, LK1/f;->b:I

    .line 26
    .line 27
    invoke-direct {v0, v1}, LK1/f$c;-><init>(I)V

    .line 28
    .line 29
    .line 30
    sget-object v1, Lz1/H;->E:Lz1/I;

    .line 31
    .line 32
    invoke-static {v0, v1, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, LK1/f$b;

    .line 37
    .line 38
    iget p2, p2, LK1/f;->c:I

    .line 39
    .line 40
    invoke-direct {v1, p2}, LK1/f$b;-><init>(I)V

    .line 41
    .line 42
    .line 43
    sget-object p2, Lz1/H;->F:Lz1/I;

    .line 44
    .line 45
    invoke-static {v1, p2, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    filled-new-array {p0, v0, p1}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_0
    check-cast p1, LX2/n;

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Float;

    .line 61
    .line 62
    iput-object p2, p1, LX2/n;->d:Ljava/lang/Float;

    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
