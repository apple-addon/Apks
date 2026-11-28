.class public final synthetic LBa/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LBa/l0;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LBa/l0;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/h0;->a:LBa/l0;

    .line 5
    .line 6
    iput-wide p2, p0, LBa/h0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    const-string p1, "$this$drawBehind"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LBa/h0;->a:LBa/l0;

    .line 10
    .line 11
    iget-object v1, p1, LBa/l0;->b:Loi/a;

    .line 12
    .line 13
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-static {v1}, LF3/m;->c(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    iget-boolean p1, p1, LBa/l0;->a:Z

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    sget p1, LBa/j0;->c:F

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget p1, LBa/j0;->b:F

    .line 35
    .line 36
    :goto_0
    invoke-static {v1, v2, p1}, LV0/y;->b(JF)J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    invoke-static {}, LV0/A;->a()[F

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const v3, 0x400ccccd    # 2.2f

    .line 45
    .line 46
    .line 47
    invoke-static {v3, p1}, LV0/A;->b(F[F)V

    .line 48
    .line 49
    .line 50
    new-instance v10, LV0/B;

    .line 51
    .line 52
    invoke-direct {v10, p1}, LV0/B;-><init>([F)V

    .line 53
    .line 54
    .line 55
    iget-wide v7, p0, LBa/h0;->b:J

    .line 56
    .line 57
    const/4 v9, 0x0

    .line 58
    const-wide/16 v3, 0x0

    .line 59
    .line 60
    const-wide/16 v5, 0x0

    .line 61
    .line 62
    const/16 v11, 0xb6

    .line 63
    .line 64
    invoke-static/range {v0 .. v11}, LX0/e;->f0(LX0/e;JJJJLX0/f;LV0/B;I)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
