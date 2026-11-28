.class public final Lcb/n0$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/n0;->e(Lcom/apple/android/music/social/viewmodel/b;Loi/a;Loi/l;Loi/l;Loi/a;Lz0/n;I)V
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

.field public final synthetic b:Loi/l;

.field public final synthetic c:Loi/l;


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/l;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/n0$e;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/n0$e;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/n0$e;->c:Loi/l;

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
    if-eqz p1, :cond_9

    .line 66
    .line 67
    iget-object p1, p0, Lcb/n0$e;->a:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Ldb/d;

    .line 74
    .line 75
    const p2, 0x648a406a

    .line 76
    .line 77
    .line 78
    invoke-interface {p3, p2}, Lz0/n;->P(I)V

    .line 79
    .line 80
    .line 81
    const p2, 0x2c88a313

    .line 82
    .line 83
    .line 84
    invoke-interface {p3, p2}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    iget-object p2, p0, Lcb/n0$e;->b:Loi/l;

    .line 88
    .line 89
    invoke-interface {p3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p4

    .line 93
    invoke-interface {p3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    or-int/2addr p4, v0

    .line 98
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 103
    .line 104
    if-nez p4, :cond_5

    .line 105
    .line 106
    if-ne v0, v2, :cond_6

    .line 107
    .line 108
    :cond_5
    new-instance v0, Lcb/n0$a;

    .line 109
    .line 110
    invoke-direct {v0, p2, p1}, Lcb/n0$a;-><init>(Loi/l;Ldb/d;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    check-cast v0, Loi/a;

    .line 117
    .line 118
    invoke-interface {p3}, Lz0/n;->J()V

    .line 119
    .line 120
    .line 121
    const p2, 0x2c88ab73

    .line 122
    .line 123
    .line 124
    invoke-interface {p3, p2}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    iget-object p0, p0, Lcb/n0$e;->c:Loi/l;

    .line 128
    .line 129
    invoke-interface {p3, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    invoke-interface {p3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p4

    .line 137
    or-int/2addr p2, p4

    .line 138
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p4

    .line 142
    if-nez p2, :cond_7

    .line 143
    .line 144
    if-ne p4, v2, :cond_8

    .line 145
    .line 146
    :cond_7
    new-instance p4, Lcb/n0$b;

    .line 147
    .line 148
    invoke-direct {p4, p0, p1}, Lcb/n0$b;-><init>(Loi/l;Ldb/d;)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p3, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_8
    check-cast p4, Loi/a;

    .line 155
    .line 156
    invoke-interface {p3}, Lz0/n;->J()V

    .line 157
    .line 158
    .line 159
    invoke-static {p1, v0, p4, p3, v1}, Lcb/n0;->c(Ldb/d;Loi/a;Loi/a;Lz0/n;I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {p3}, Lz0/n;->J()V

    .line 163
    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_9
    invoke-interface {p3}, Lz0/n;->I()V

    .line 167
    .line 168
    .line 169
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    return-object p0
.end method
