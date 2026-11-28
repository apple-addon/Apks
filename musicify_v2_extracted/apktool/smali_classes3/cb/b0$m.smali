.class public final Lcb/b0$m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/b0;->b(Ldb/b;Landroid/net/Uri;Ljava/lang/String;Loi/a;Loi/a;Loi/l;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LSb/S0;

.field public final synthetic c:LM0/q;


# direct methods
.method public constructor <init>(Ljava/util/List;LSb/S0;LM0/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/b0$m;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/b0$m;->b:LSb/S0;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/b0$m;->c:LM0/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LU/d;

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
    move-object v5, p3

    .line 11
    check-cast v5, Lz0/n;

    .line 12
    .line 13
    check-cast p4, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    and-int/lit8 p3, p2, 0x6

    .line 20
    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    invoke-interface {v5, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_0

    .line 28
    .line 29
    const/4 p3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p3, 0x2

    .line 32
    :goto_0
    or-int/2addr p3, p2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move p3, p2

    .line 35
    :goto_1
    and-int/lit8 p2, p2, 0x30

    .line 36
    .line 37
    if-nez p2, :cond_3

    .line 38
    .line 39
    invoke-interface {v5, p1}, Lz0/n;->e(I)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    const/16 p2, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 p2, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr p3, p2

    .line 51
    :cond_3
    and-int/lit16 p2, p3, 0x93

    .line 52
    .line 53
    const/16 p4, 0x92

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    if-eq p2, p4, :cond_4

    .line 57
    .line 58
    move p2, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    const/4 p2, 0x0

    .line 61
    :goto_3
    and-int/lit8 p4, p3, 0x1

    .line 62
    .line 63
    invoke-interface {v5, p4, p2}, Lz0/n;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_5

    .line 68
    .line 69
    iget-object p2, p0, Lcb/b0$m;->a:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    check-cast p2, Ldb/a;

    .line 76
    .line 77
    const p4, 0x112b7a3d

    .line 78
    .line 79
    .line 80
    invoke-interface {v5, p4}, Lz0/n;->P(I)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v2, p1, 0x5

    .line 84
    .line 85
    new-instance p4, Lcb/b0$e;

    .line 86
    .line 87
    iget-object v3, p0, Lcb/b0$m;->c:LM0/q;

    .line 88
    .line 89
    iget-object p0, p0, Lcb/b0$m;->b:LSb/S0;

    .line 90
    .line 91
    invoke-direct {p4, p2, v3, p1, p0}, Lcb/b0$e;-><init>(Ldb/a;LM0/q;ILSb/S0;)V

    .line 92
    .line 93
    .line 94
    const p1, -0x54dc1c4b

    .line 95
    .line 96
    .line 97
    invoke-static {p1, v1, p4, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    and-int/lit8 p1, p3, 0xe

    .line 102
    .line 103
    or-int/lit16 v6, p1, 0x6000

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    move-object v1, p0

    .line 107
    invoke-static/range {v0 .. v6}, LSb/p0;->a(LU/d;LSb/S0;ILO0/i;LH0/h;Lz0/n;I)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v5}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_5
    invoke-interface {v5}, Lz0/n;->I()V

    .line 115
    .line 116
    .line 117
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method
