.class public final Lla/k1;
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
.field public final synthetic a:Lb1/d;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb1/d;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb1/d;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/k1;->a:Lb1/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/k1;->b:Loi/a;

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
    iget-object p1, p0, Lla/k1;->a:Lb1/d;

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    const p1, 0x1ad6a1cd

    .line 31
    .line 32
    .line 33
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    sget-object v0, LBa/C;->a:LBa/C;

    .line 37
    .line 38
    const/16 v6, 0x6000

    .line 39
    .line 40
    const/4 v7, 0x3

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    iget-object v3, p0, Lla/k1;->a:Lb1/d;

    .line 44
    .line 45
    iget-object v4, p0, Lla/k1;->b:Loi/a;

    .line 46
    .line 47
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v5}, Lz0/n;->J()V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const p1, 0x1ad93d45

    .line 55
    .line 56
    .line 57
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    sget-object v0, LBa/C;->a:LBa/C;

    .line 61
    .line 62
    const/16 v6, 0x6000

    .line 63
    .line 64
    const/4 v7, 0x7

    .line 65
    const/4 v1, 0x0

    .line 66
    const/4 v2, 0x0

    .line 67
    const/4 v3, 0x0

    .line 68
    iget-object v4, p0, Lla/k1;->b:Loi/a;

    .line 69
    .line 70
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v5}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
