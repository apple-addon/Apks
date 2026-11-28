.class public final synthetic LF7/u;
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
    iput p1, p0, LF7/u;->a:I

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
    .locals 8

    .line 1
    iget p0, p0, LF7/u;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, LK1/n;

    .line 9
    .line 10
    iget p0, p2, LK1/n;->a:I

    .line 11
    .line 12
    new-instance v0, LK1/n$a;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LK1/n$a;-><init>(I)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lz1/K;->e:LL0/u;

    .line 18
    .line 19
    invoke-static {v0, p0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-boolean p1, p2, LK1/n;->b:Z

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 39
    .line 40
    move-object v0, p2

    .line 41
    check-cast v0, LD7/u$a;

    .line 42
    .line 43
    const-string p0, "<unused var>"

    .line 44
    .line 45
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string p0, "s"

    .line 49
    .line 50
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v1, 0x0

    .line 56
    const/4 v2, 0x0

    .line 57
    const/4 v3, 0x0

    .line 58
    const/4 v4, 0x0

    .line 59
    const/16 v7, 0x3d

    .line 60
    .line 61
    invoke-static/range {v0 .. v7}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
