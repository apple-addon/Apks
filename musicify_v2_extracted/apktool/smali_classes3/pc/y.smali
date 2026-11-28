.class public final Lpc/y;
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
.field public final synthetic a:F

.field public final synthetic b:Lmc/a;

.field public final synthetic c:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(FLmc/a;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lpc/y;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lpc/y;->b:Lmc/a;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/y;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_0
    iget-object p2, p0, Lpc/y;->b:Lmc/a;

    .line 26
    .line 27
    iget v1, p0, Lpc/y;->a:F

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {v1, p2, p1, v2}, Lpc/I;->a(FLmc/a;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lpc/y;->c:Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz p0, :cond_5

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    const/4 v1, 0x1

    .line 42
    if-eq p2, v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-ne p2, v1, :cond_5

    .line 49
    .line 50
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-ne p2, v1, :cond_3

    .line 55
    .line 56
    const p0, 0x7f08067d

    .line 57
    .line 58
    .line 59
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-ne p0, v0, :cond_4

    .line 69
    .line 70
    const p0, 0x7f08067e

    .line 71
    .line 72
    .line 73
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    const/4 p0, 0x0

    .line 79
    :goto_1
    if-eqz p0, :cond_5

    .line 80
    .line 81
    new-instance p2, Landroid/widget/RemoteViews;

    .line 82
    .line 83
    sget-object v0, LX2/j;->b:Lz0/E1;

    .line 84
    .line 85
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Landroid/content/Context;

    .line 90
    .line 91
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const v1, 0x7f0d006f

    .line 96
    .line 97
    .line 98
    invoke-direct {p2, v0, v1}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    const v0, 0x7f0a00fe

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    invoke-virtual {p2, v0, p0}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 109
    .line 110
    .line 111
    sget-object p0, LX2/s$a;->a:LX2/s$a;

    .line 112
    .line 113
    invoke-static {p0}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    sget v6, Loc/b;->w:F

    .line 118
    .line 119
    const/4 v5, 0x0

    .line 120
    const/4 v8, 0x3

    .line 121
    const/4 v4, 0x0

    .line 122
    move v7, v6

    .line 123
    invoke-static/range {v3 .. v8}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p2, p0, p1, v2}, LZ2/f;->a(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V

    .line 128
    .line 129
    .line 130
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0
.end method
