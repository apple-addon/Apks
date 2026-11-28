.class public final synthetic Lla/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/D1;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(JLz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lla/W0;->a:Lz0/D1;

    .line 5
    .line 6
    iput-wide p1, p0, Lla/W0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    iget-object p1, p0, Lla/W0;->a:Lz0/D1;

    .line 10
    .line 11
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    const/4 p1, 0x0

    .line 22
    cmpl-float p1, v7, p1

    .line 23
    .line 24
    if-lez p1, :cond_0

    .line 25
    .line 26
    const-wide/16 v5, 0x0

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    iget-wide v1, p0, Lla/W0;->b:J

    .line 30
    .line 31
    const-wide/16 v3, 0x0

    .line 32
    .line 33
    const/16 v9, 0x76

    .line 34
    .line 35
    invoke-static/range {v0 .. v9}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
