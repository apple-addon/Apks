.class public final synthetic Lq0/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lz0/D1;

.field public final synthetic b:LS/R0;

.field public final synthetic c:LH0/h;


# direct methods
.method public synthetic constructor <init>(Lz0/D1;LS/R0;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/l;->a:Lz0/D1;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/l;->b:LS/R0;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/l;->c:LH0/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    and-int/2addr p2, v2

    .line 19
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    sget-object p2, Lq0/w;->a:Lz0/T;

    .line 26
    .line 27
    iget-object v0, p0, Lq0/l;->a:Lz0/D1;

    .line 28
    .line 29
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, LV0/y;

    .line 34
    .line 35
    iget-wide v0, v0, LV0/y;->a:J

    .line 36
    .line 37
    invoke-static {v0, v1}, LV0/y;->d(J)F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p2, v0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    new-instance v0, Lj8/j;

    .line 50
    .line 51
    iget-object v1, p0, Lq0/l;->c:LH0/h;

    .line 52
    .line 53
    iget-object p0, p0, Lq0/l;->b:LS/R0;

    .line 54
    .line 55
    invoke-direct {v0, p0, v1}, Lj8/j;-><init>(LS/R0;LH0/h;)V

    .line 56
    .line 57
    .line 58
    const p0, -0x33da2ede    # -4.346791E7f

    .line 59
    .line 60
    .line 61
    invoke-static {p0, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const/16 v0, 0x38

    .line 66
    .line 67
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 72
    .line 73
    .line 74
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
