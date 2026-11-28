.class public final Luc/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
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
    iput p1, p0, Luc/q;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Luc/q;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Luc/q;->c:Lm3/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lg3/z;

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
    const-string p2, "$this$Row"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LX2/a;

    .line 17
    .line 18
    iget p1, p0, Luc/q;->a:I

    .line 19
    .line 20
    invoke-direct {v0, p1}, LX2/a;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 24
    .line 25
    invoke-static {p1}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    move-object v5, v4

    .line 30
    new-instance v4, LX2/f;

    .line 31
    .line 32
    new-instance p1, LX2/F;

    .line 33
    .line 34
    iget-object p2, p0, Luc/q;->c:Lm3/a;

    .line 35
    .line 36
    invoke-direct {p1, p2}, LX2/F;-><init>(Lm3/a;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v4, p1}, LX2/f;-><init>(LX2/F;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Luc/q;->b:Ljava/lang/String;

    .line 43
    .line 44
    const v6, 0x8000

    .line 45
    .line 46
    .line 47
    const/16 v7, 0x8

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 51
    .line 52
    .line 53
    move-object v0, v1

    .line 54
    sget-object p0, Loc/c;->e:Ll3/f;

    .line 55
    .line 56
    const/4 p1, 0x4

    .line 57
    invoke-static {p0, p2, v5, p1}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    move-object v4, v5

    .line 62
    const/16 v5, 0xc00

    .line 63
    .line 64
    const/4 v6, 0x2

    .line 65
    const/4 v1, 0x0

    .line 66
    const/4 v3, 0x1

    .line 67
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0
.end method
