.class public final Lw0/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lw0/e6;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/W0;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lw0/e6;

    .line 3
    .line 4
    move-object v11, p2

    .line 5
    check-cast v11, Lz0/n;

    .line 6
    .line 7
    move-object/from16 p1, p3

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 p2, p1, 0x6

    .line 16
    .line 17
    if-nez p2, :cond_2

    .line 18
    .line 19
    and-int/lit8 p2, p1, 0x8

    .line 20
    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    invoke-interface {v11, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    :goto_0
    if-eqz p2, :cond_1

    .line 33
    .line 34
    const/4 p2, 0x4

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 p2, 0x2

    .line 37
    :goto_1
    or-int/2addr p1, p2

    .line 38
    :cond_2
    and-int/lit8 p2, p1, 0x13

    .line 39
    .line 40
    const/16 v1, 0x12

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    if-eq p2, v1, :cond_3

    .line 44
    .line 45
    move p2, v2

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    const/4 p2, 0x0

    .line 48
    :goto_2
    and-int/lit8 v1, p1, 0x1

    .line 49
    .line 50
    invoke-interface {v11, v1, p2}, Lz0/n;->s(IZ)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_4

    .line 55
    .line 56
    new-instance p2, Lw0/V0;

    .line 57
    .line 58
    iget-object p0, p0, Lw0/W0;->a:Ljava/lang/String;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-direct {p2, p0, v1}, Lw0/V0;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    const p0, 0x719a85bc

    .line 65
    .line 66
    .line 67
    invoke-static {p0, v2, p2, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    and-int/lit8 p0, p1, 0xe

    .line 72
    .line 73
    const/high16 p1, 0x30000000

    .line 74
    .line 75
    or-int v12, p0, p1

    .line 76
    .line 77
    const-wide/16 v4, 0x0

    .line 78
    .line 79
    const-wide/16 v6, 0x0

    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    const/4 v2, 0x0

    .line 83
    const/4 v3, 0x0

    .line 84
    const/4 v8, 0x0

    .line 85
    const/4 v9, 0x0

    .line 86
    invoke-static/range {v0 .. v12}, Lw0/c6;->a(Lw0/e6;LO0/i$a;FLV0/f0;JJFFLH0/h;Lz0/n;I)V

    .line 87
    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    invoke-interface {v11}, Lz0/n;->I()V

    .line 91
    .line 92
    .line 93
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
