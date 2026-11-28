.class public final Lw0/j;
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
.field public final synthetic a:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LH0/h;


# direct methods
.method public constructor <init>(Loi/p;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/j;->a:Loi/p;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/j;->b:LH0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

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
    sget p2, Lw0/l;->a:F

    .line 26
    .line 27
    new-instance p2, Lw0/i;

    .line 28
    .line 29
    iget-object v0, p0, Lw0/j;->b:LH0/h;

    .line 30
    .line 31
    iget-object p0, p0, Lw0/j;->a:Loi/p;

    .line 32
    .line 33
    invoke-direct {p2, p0, v0}, Lw0/i;-><init>(Loi/p;LH0/h;)V

    .line 34
    .line 35
    .line 36
    const p0, -0x1b6383e2

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v2, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/16 p2, 0x1b6

    .line 44
    .line 45
    invoke-static {p0, p1, p2}, Lw0/l;->b(LH0/h;Lz0/n;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 50
    .line 51
    .line 52
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0
.end method
