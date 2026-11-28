.class public final Luc/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/ArrayList;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/s;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Luc/s;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Luc/s;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Luc/s;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lg3/k;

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
    const-string p2, "$this$Column"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Luc/s;->a:Landroid/content/Context;

    .line 17
    .line 18
    const p2, 0x7f1401fb

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-static {p1, v4, p2}, Lpc/d0;->a(Ljava/lang/String;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Luc/s;->b:Ljava/util/ArrayList;

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p2, p0, Luc/s;->c:Lz0/t0;

    .line 35
    .line 36
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    iget-object p0, p0, Luc/s;->d:Lz0/t0;

    .line 47
    .line 48
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lmc/O$d;

    .line 53
    .line 54
    iget-object p0, p0, Lmc/O$d;->c:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {p1, p2, p0}, Luc/G;->j(Ljava/util/ArrayList;ZLjava/lang/String;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sget-object v3, Luc/a;->b:LH0/h;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    const/16 v5, 0x6000

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-static/range {v0 .. v5}, Lpc/c0;->a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V

    .line 67
    .line 68
    .line 69
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
