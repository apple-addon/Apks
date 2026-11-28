.class public final Luc/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luc/y$a;
    }
.end annotation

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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Luc/H;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Luc/H;Ljava/util/ArrayList;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/y;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Luc/y;->b:Luc/H;

    .line 7
    .line 8
    iput-object p3, p0, Luc/y;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, Luc/y;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    iget-object p2, p0, Luc/y;->a:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz p2, :cond_2

    .line 28
    .line 29
    iget-object v1, p0, Luc/y;->d:Lz0/t0;

    .line 30
    .line 31
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_6

    .line 42
    .line 43
    :cond_2
    const/4 v1, 0x0

    .line 44
    const/4 v2, 0x1

    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    move p2, v2

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    move p2, v1

    .line 50
    :goto_1
    sget-object v3, Luc/y$a;->a:[I

    .line 51
    .line 52
    iget-object v4, p0, Luc/y;->b:Luc/H;

    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    aget v3, v3, v4

    .line 59
    .line 60
    iget-object p0, p0, Luc/y;->c:Ljava/util/ArrayList;

    .line 61
    .line 62
    if-eq v3, v2, :cond_5

    .line 63
    .line 64
    if-ne v3, v0, :cond_4

    .line 65
    .line 66
    const v0, 0x339e522a

    .line 67
    .line 68
    .line 69
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 70
    .line 71
    .line 72
    invoke-static {p0, p2, v2, p1, v1}, Luc/G;->h(Ljava/util/ArrayList;ZZLz0/n;I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1}, Lz0/n;->J()V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    const p0, 0x339e3263

    .line 80
    .line 81
    .line 82
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1}, Lz0/n;->J()V

    .line 86
    .line 87
    .line 88
    new-instance p0, Lai/n;

    .line 89
    .line 90
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 91
    .line 92
    .line 93
    throw p0

    .line 94
    :cond_5
    const v0, 0x339e3bec

    .line 95
    .line 96
    .line 97
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 98
    .line 99
    .line 100
    invoke-static {p0, p2, v2, p1, v1}, Luc/G;->c(Ljava/util/ArrayList;ZZLz0/n;I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {p1}, Lz0/n;->J()V

    .line 104
    .line 105
    .line 106
    :cond_6
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
