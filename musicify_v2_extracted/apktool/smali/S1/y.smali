.class public final LS1/y;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS1/L;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(LS1/L;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/y;->a:LS1/L;

    .line 2
    .line 3
    iput-object p2, p0, LS1/y;->b:Lz0/t0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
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
    sget-object p2, LS1/k;->b:Lz0/T;

    .line 26
    .line 27
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    new-instance v0, LS1/x;

    .line 34
    .line 35
    iget-object v1, p0, LS1/y;->a:LS1/L;

    .line 36
    .line 37
    iget-object p0, p0, LS1/y;->b:Lz0/t0;

    .line 38
    .line 39
    invoke-direct {v0, v1, p0}, LS1/x;-><init>(LS1/L;Lz0/t0;)V

    .line 40
    .line 41
    .line 42
    const p0, 0x3ceea85c

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/16 v0, 0x38

    .line 50
    .line 51
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 56
    .line 57
    .line 58
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method
