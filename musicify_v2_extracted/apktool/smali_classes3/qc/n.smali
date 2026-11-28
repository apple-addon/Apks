.class public final Lqc/n;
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

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:LX2/f;


# direct methods
.method public constructor <init>(ILandroid/content/Context;LX2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lqc/n;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lqc/n;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lqc/n;->c:LX2/f;

    .line 9
    .line 10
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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    new-instance v0, LX2/a;

    .line 27
    .line 28
    iget p1, p0, Lqc/n;->a:I

    .line 29
    .line 30
    invoke-direct {v0, p1}, LX2/a;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lqc/n;->b:Landroid/content/Context;

    .line 34
    .line 35
    const p2, 0x7f140ba2

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 43
    .line 44
    sget p2, Lqc/s;->h:F

    .line 45
    .line 46
    invoke-static {p1, p2}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object v4, p0, Lqc/n;->c:LX2/f;

    .line 51
    .line 52
    const v6, 0x8000

    .line 53
    .line 54
    .line 55
    const/16 v7, 0x8

    .line 56
    .line 57
    const/4 v3, 0x0

    .line 58
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
