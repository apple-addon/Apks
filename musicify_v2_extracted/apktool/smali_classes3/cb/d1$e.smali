.class public final Lcb/d1$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/d1;->c(Ljava/util/List;Ljava/util/Set;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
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

.field public final synthetic b:Ljava/util/Set;

.field public final synthetic c:Loi/l;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/Set;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/d1$e;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/d1$e;->b:Ljava/util/Set;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/d1$e;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LU/d;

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
    check-cast p3, Lz0/n;

    .line 10
    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    and-int/lit8 v0, p4, 0x6

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x2

    .line 30
    :goto_0
    or-int/2addr p1, p4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move p1, p4

    .line 33
    :goto_1
    and-int/lit8 p4, p4, 0x30

    .line 34
    .line 35
    if-nez p4, :cond_3

    .line 36
    .line 37
    invoke-interface {p3, p2}, Lz0/n;->e(I)Z

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    if-eqz p4, :cond_2

    .line 42
    .line 43
    const/16 p4, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 p4, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr p1, p4

    .line 49
    :cond_3
    and-int/lit16 p4, p1, 0x93

    .line 50
    .line 51
    const/16 v0, 0x92

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    const/4 v2, 0x1

    .line 55
    if-eq p4, v0, :cond_4

    .line 56
    .line 57
    move p4, v2

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    move p4, v1

    .line 60
    :goto_3
    and-int/2addr p1, v2

    .line 61
    invoke-interface {p3, p1, p4}, Lz0/n;->s(IZ)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_7

    .line 66
    .line 67
    iget-object p1, p0, Lcb/d1$e;->a:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lab/b;

    .line 74
    .line 75
    const p2, 0x1b1df68b

    .line 76
    .line 77
    .line 78
    invoke-interface {p3, p2}, Lz0/n;->P(I)V

    .line 79
    .line 80
    .line 81
    iget-object p2, p1, Lab/b;->a:Ljava/lang/String;

    .line 82
    .line 83
    iget-object p4, p0, Lcb/d1$e;->b:Ljava/util/Set;

    .line 84
    .line 85
    invoke-interface {p4, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    const p4, -0x6a7ad233

    .line 90
    .line 91
    .line 92
    invoke-interface {p3, p4}, Lz0/n;->P(I)V

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, Lcb/d1$e;->c:Loi/l;

    .line 96
    .line 97
    invoke-interface {p3, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p4

    .line 101
    invoke-interface {p3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    or-int/2addr p4, v0

    .line 106
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-nez p4, :cond_5

    .line 111
    .line 112
    sget-object p4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 113
    .line 114
    if-ne v0, p4, :cond_6

    .line 115
    .line 116
    :cond_5
    new-instance v0, Lcb/d1$b;

    .line 117
    .line 118
    invoke-direct {v0, p0, p1}, Lcb/d1$b;-><init>(Loi/l;Lab/b;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_6
    check-cast v0, Loi/a;

    .line 125
    .line 126
    invoke-interface {p3}, Lz0/n;->J()V

    .line 127
    .line 128
    .line 129
    invoke-static {p1, p2, v0, p3, v1}, Lcb/d1;->a(Lab/b;ZLoi/a;Lz0/n;I)V

    .line 130
    .line 131
    .line 132
    invoke-interface {p3}, Lz0/n;->J()V

    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_7
    invoke-interface {p3}, Lz0/n;->I()V

    .line 137
    .line 138
    .line 139
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0
.end method
