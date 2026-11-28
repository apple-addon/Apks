.class public final Lk8/D0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/D0;->a(Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/A;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LN8/q;


# direct methods
.method public constructor <init>(LN8/q;Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lk8/D0$a;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/D0$a;->b:Ljava/util/Set;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/D0$a;->c:Loi/l;

    .line 9
    .line 10
    iput-object p1, p0, Lk8/D0$a;->d:LN8/q;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Lk8/D0$a;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_2
    array-length p2, p1

    .line 34
    const/4 v0, 0x0

    .line 35
    move v7, v0

    .line 36
    :goto_1
    if-ge v7, p2, :cond_7

    .line 37
    .line 38
    aget-object v0, p1, v7

    .line 39
    .line 40
    move-object v1, v0

    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const v2, 0x6dd85d7a

    .line 46
    .line 47
    .line 48
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const v2, -0x200ab53d

    .line 59
    .line 60
    .line 61
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 62
    .line 63
    .line 64
    if-nez v1, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    new-instance v2, Lj8/A;

    .line 68
    .line 69
    invoke-direct {v2, v1, v0}, Lj8/A;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v3, p0, Lk8/D0$a;->b:Ljava/util/Set;

    .line 73
    .line 74
    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    const v5, 0x50d1aff0

    .line 79
    .line 80
    .line 81
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    iget-object v5, p0, Lk8/D0$a;->c:Loi/l;

    .line 85
    .line 86
    invoke-interface {v4, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    invoke-interface {v4, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    or-int/2addr v6, v8

    .line 95
    iget-object v8, p0, Lk8/D0$a;->d:LN8/q;

    .line 96
    .line 97
    invoke-interface {v4, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    or-int/2addr v6, v9

    .line 102
    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v9

    .line 106
    or-int/2addr v6, v9

    .line 107
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    if-nez v6, :cond_5

    .line 112
    .line 113
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 114
    .line 115
    if-ne v9, v6, :cond_6

    .line 116
    .line 117
    :cond_5
    new-instance v9, Lk8/C0;

    .line 118
    .line 119
    invoke-direct {v9, v5, v2, v8, v1}, Lk8/C0;-><init>(Loi/l;Lj8/A;LN8/q;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v4, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_6
    move-object v2, v9

    .line 126
    check-cast v2, Loi/a;

    .line 127
    .line 128
    invoke-interface {v4}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    move v1, v3

    .line 132
    const/4 v3, 0x0

    .line 133
    const/4 v5, 0x0

    .line 134
    const/16 v6, 0x8

    .line 135
    .line 136
    invoke-static/range {v0 .. v6}, Lk8/u0;->a(Ljava/lang/String;ZLoi/a;LO0/i;Lz0/n;II)V

    .line 137
    .line 138
    .line 139
    :goto_2
    invoke-interface {v4}, Lz0/n;->J()V

    .line 140
    .line 141
    .line 142
    :goto_3
    invoke-interface {v4}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    add-int/lit8 v7, v7, 0x1

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    .line 150
    return-object p0
.end method
