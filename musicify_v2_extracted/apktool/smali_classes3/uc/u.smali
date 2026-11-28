.class public final Luc/u;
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
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;IFLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/u;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput p2, p0, Luc/u;->b:I

    .line 7
    .line 8
    iput p3, p0, Luc/u;->c:F

    .line 9
    .line 10
    iput-object p4, p0, Luc/u;->d:Ljava/lang/String;

    .line 11
    .line 12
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
    goto :goto_3

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Luc/u;->a:Landroid/graphics/Bitmap;

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    new-instance p2, LX2/e;

    .line 31
    .line 32
    invoke-direct {p2, p1}, LX2/e;-><init>(Landroid/graphics/Bitmap;)V

    .line 33
    .line 34
    .line 35
    :goto_1
    move-object v0, p2

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    new-instance p2, LX2/a;

    .line 38
    .line 39
    iget p1, p0, Luc/u;->b:I

    .line 40
    .line 41
    invoke-direct {p2, p1}, LX2/a;-><init>(I)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :goto_2
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 46
    .line 47
    iget p2, p0, Luc/u;->c:F

    .line 48
    .line 49
    invoke-static {p1, p2}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iget-object v1, p0, Luc/u;->d:Ljava/lang/String;

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/16 v7, 0x10

    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 61
    .line 62
    .line 63
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0
.end method
