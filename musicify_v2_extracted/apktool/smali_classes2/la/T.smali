.class public final Lla/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LN8/d;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic e:LRb/A;

.field public final synthetic f:Lmh/w;

.field public final synthetic g:Lla/d;


# direct methods
.method public constructor <init>(LN8/d;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Lmh/w;Lla/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/T;->a:LN8/d;

    .line 5
    .line 6
    iput p2, p0, Lla/T;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lla/T;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lla/T;->d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 11
    .line 12
    iput-object p5, p0, Lla/T;->e:LRb/A;

    .line 13
    .line 14
    iput-object p6, p0, Lla/T;->f:Lmh/w;

    .line 15
    .line 16
    iput-object p7, p0, Lla/T;->g:Lla/d;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v2, "featured/FEATURED_CONTENT#"

    .line 44
    .line 45
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget v8, v0, Lla/T;->b:I

    .line 49
    .line 50
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    iget-object v2, v0, Lla/T;->a:LN8/d;

    .line 58
    .line 59
    iget v4, v0, Lla/T;->b:I

    .line 60
    .line 61
    iget-object v5, v0, Lla/T;->c:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    invoke-static/range {v2 .. v7}, Lla/I;->f(LN8/d;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 65
    .line 66
    .line 67
    const v1, -0x280e37dd

    .line 68
    .line 69
    .line 70
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, Lla/T;->d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 74
    .line 75
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-interface {v6, v8}, Lz0/n;->e(I)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    or-int/2addr v1, v2

    .line 84
    iget-object v2, v0, Lla/T;->c:Ljava/lang/String;

    .line 85
    .line 86
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    or-int/2addr v1, v2

    .line 91
    iget-object v12, v0, Lla/T;->e:LRb/A;

    .line 92
    .line 93
    invoke-interface {v6, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    or-int/2addr v1, v2

    .line 98
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-nez v1, :cond_2

    .line 103
    .line 104
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 105
    .line 106
    if-ne v2, v1, :cond_3

    .line 107
    .line 108
    :cond_2
    new-instance v9, Lla/M1;

    .line 109
    .line 110
    new-instance v13, Lla/S;

    .line 111
    .line 112
    iget-object v1, v0, Lla/T;->g:Lla/d;

    .line 113
    .line 114
    iget-object v11, v0, Lla/T;->c:Ljava/lang/String;

    .line 115
    .line 116
    invoke-direct {v13, v1, v11, v8}, Lla/S;-><init>(Lla/d;Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    new-instance v14, LTa/V;

    .line 120
    .line 121
    iget-object v10, v0, Lla/T;->d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 122
    .line 123
    invoke-direct {v14, v1, v8, v10}, LTa/V;-><init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 124
    .line 125
    .line 126
    new-instance v15, LR4/i;

    .line 127
    .line 128
    const/16 v2, 0xb

    .line 129
    .line 130
    invoke-direct {v15, v1, v2}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 131
    .line 132
    .line 133
    new-instance v2, LG5/f;

    .line 134
    .line 135
    const/16 v3, 0x9

    .line 136
    .line 137
    invoke-direct {v2, v1, v3}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    move-object/from16 v16, v2

    .line 141
    .line 142
    invoke-direct/range {v9 .. v16}, Lla/M1;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;LRb/A;Lla/S;LTa/V;LR4/i;LG5/f;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v6, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    move-object v2, v9

    .line 149
    :cond_3
    check-cast v2, Lla/M1;

    .line 150
    .line 151
    invoke-interface {v6}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    iget-object v0, v0, Lla/T;->f:Lmh/w;

    .line 155
    .line 156
    const/4 v1, 0x0

    .line 157
    invoke-static {v2, v0, v6, v1}, Lla/B1;->a(Lla/M1;Lmh/w;Lz0/n;I)V

    .line 158
    .line 159
    .line 160
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object v0
.end method
