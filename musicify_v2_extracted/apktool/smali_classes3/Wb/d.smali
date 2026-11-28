.class public final synthetic LWb/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:LWb/C;


# direct methods
.method public synthetic constructor <init>(Loi/l;LWb/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/d;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LWb/d;->b:LWb/C;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    const-string v0, "$this$layout"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "measurable"

    .line 13
    .line 14
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p3, LO1/a;->a:J

    .line 18
    .line 19
    invoke-static {v0, v1}, LO1/a;->d(J)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-wide v0, p3, LO1/a;->a:J

    .line 26
    .line 27
    invoke-static {v0, v1}, LO1/a;->h(J)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, LWb/d;->a:Loi/l;

    .line 38
    .line 39
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    iget-wide v2, p3, LO1/a;->a:J

    .line 52
    .line 53
    const/16 v8, 0xc

    .line 54
    .line 55
    move v5, v4

    .line 56
    invoke-static/range {v2 .. v8}, LO1/a;->a(JIIIII)J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    invoke-interface {p2, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iget p3, p2, Lm1/y0;->b:I

    .line 65
    .line 66
    new-instance v1, LWb/e;

    .line 67
    .line 68
    iget-object p0, p0, LWb/d;->b:LWb/C;

    .line 69
    .line 70
    invoke-direct {v1, p0, v0, v4, p2}, LWb/e;-><init>(LWb/C;IILm1/y0;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 74
    .line 75
    invoke-interface {p1, v0, p3, p0, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method
