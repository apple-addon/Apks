.class public final Lqc/i;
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
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lqc/i;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lqc/i;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lqc/i;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    sget-object p2, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    invoke-interface {p1, p2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance p1, Lqc/h;

    .line 23
    .line 24
    iget-object p2, p0, Lqc/i;->b:Ljava/lang/String;

    .line 25
    .line 26
    iget-boolean p3, p0, Lqc/i;->a:Z

    .line 27
    .line 28
    iget-object p0, p0, Lqc/i;->c:Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {p1, p2, p0, p3}, Lqc/h;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const p0, -0x3c1f3652

    .line 34
    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    invoke-static {p0, p2, p1, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const/16 v5, 0xc00

    .line 42
    .line 43
    const/4 v6, 0x4

    .line 44
    const/4 v1, 0x1

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
