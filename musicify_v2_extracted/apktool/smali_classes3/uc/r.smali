.class public final Luc/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lm3/a;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lm3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Luc/r;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Luc/r;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Luc/r;->c:Lm3/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 27
    .line 28
    invoke-static {p1}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance p1, Luc/q;

    .line 33
    .line 34
    iget-object p2, p0, Luc/r;->c:Lm3/a;

    .line 35
    .line 36
    iget-object v1, p0, Luc/r;->b:Ljava/lang/String;

    .line 37
    .line 38
    iget p0, p0, Luc/r;->a:I

    .line 39
    .line 40
    invoke-direct {p1, p0, v1, p2}, Luc/q;-><init>(ILjava/lang/String;Lm3/a;)V

    .line 41
    .line 42
    .line 43
    const p0, -0xdd8189b

    .line 44
    .line 45
    .line 46
    const/4 p2, 0x1

    .line 47
    invoke-static {p0, p2, p1, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const/16 v5, 0xc00

    .line 52
    .line 53
    const/4 v6, 0x2

    .line 54
    const/4 v1, 0x0

    .line 55
    const/4 v2, 0x1

    .line 56
    invoke-static/range {v0 .. v6}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 57
    .line 58
    .line 59
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method
