.class public final Lw7/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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


# static fields
.field public static final a:Lw7/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw7/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw7/d$a;->a:Lw7/d$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    and-int/lit8 p0, p0, 0x3

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    if-ne p0, p1, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p0, 0x7f08079a

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x6

    .line 30
    invoke-static {p0, v5, p1}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget-wide p1, LV0/y;->h:J

    .line 37
    .line 38
    sget-object v1, La0/h;->a:La0/g;

    .line 39
    .line 40
    invoke-static {p0, p1, p2, v1}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 45
    .line 46
    invoke-interface {v5, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lbc/a;

    .line 51
    .line 52
    iget-wide v3, p0, Lbc/a;->l:J

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    const/16 v6, 0x38

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static/range {v0 .. v7}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
