.class public final LXb/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LXb/e;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "it"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    const/4 p3, 0x3

    .line 38
    invoke-static {p1, p2, p3}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const p1, 0x7f080680

    .line 43
    .line 44
    .line 45
    const/16 p2, 0x36

    .line 46
    .line 47
    invoke-static {p1, v4, p2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v3, LV0/r;

    .line 52
    .line 53
    iget-wide p0, p0, LXb/e;->a:J

    .line 54
    .line 55
    const/4 p2, 0x5

    .line 56
    invoke-direct {v3, p0, p1, p2}, LV0/r;-><init>(JI)V

    .line 57
    .line 58
    .line 59
    const/16 v5, 0x6db0

    .line 60
    .line 61
    const/16 v6, 0x20

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-static/range {v0 .. v6}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 65
    .line 66
    .line 67
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
