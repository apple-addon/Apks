.class public final Lcb/G0;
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
.field public final synthetic a:Lab/f$e;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lab/f$e;Loi/l;Loi/l;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/G0;->a:Lab/f$e;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/G0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/G0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/G0;->d:Loi/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v1, v0, Lcb/G0;->a:Lab/f$e;

    .line 33
    .line 34
    iget-object v2, v1, Lab/f$e;->a:Ljava/lang/String;

    .line 35
    .line 36
    sget-object v4, LW8/c;->c:LW8/c;

    .line 37
    .line 38
    const v3, 0x73e276e3

    .line 39
    .line 40
    .line 41
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 42
    .line 43
    .line 44
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    iget-boolean v5, v1, Lab/f$e;->d:Z

    .line 47
    .line 48
    if-eqz v5, :cond_4

    .line 49
    .line 50
    const v5, 0x73e27f29

    .line 51
    .line 52
    .line 53
    invoke-interface {v15, v5}, Lz0/n;->P(I)V

    .line 54
    .line 55
    .line 56
    iget-object v5, v0, Lcb/G0;->b:Loi/l;

    .line 57
    .line 58
    invoke-interface {v15, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    or-int/2addr v6, v7

    .line 67
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    if-nez v6, :cond_2

    .line 72
    .line 73
    if-ne v7, v3, :cond_3

    .line 74
    .line 75
    :cond_2
    new-instance v7, Lcb/E0;

    .line 76
    .line 77
    invoke-direct {v7, v5, v1}, Lcb/E0;-><init>(Loi/l;Lab/f$e;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    check-cast v7, Loi/a;

    .line 84
    .line 85
    invoke-interface {v15}, Lz0/n;->J()V

    .line 86
    .line 87
    .line 88
    :goto_1
    move-object v11, v7

    .line 89
    goto :goto_2

    .line 90
    :cond_4
    const/4 v7, 0x0

    .line 91
    goto :goto_1

    .line 92
    :goto_2
    invoke-interface {v15}, Lz0/n;->J()V

    .line 93
    .line 94
    .line 95
    const v5, 0x73e2924a    # 3.5901678E31f

    .line 96
    .line 97
    .line 98
    invoke-interface {v15, v5}, Lz0/n;->P(I)V

    .line 99
    .line 100
    .line 101
    iget-object v5, v0, Lcb/G0;->c:Loi/l;

    .line 102
    .line 103
    invoke-interface {v15, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    if-nez v6, :cond_5

    .line 112
    .line 113
    if-ne v7, v3, :cond_6

    .line 114
    .line 115
    :cond_5
    new-instance v7, Lcb/F0;

    .line 116
    .line 117
    invoke-direct {v7, v5}, Lcb/F0;-><init>(Loi/l;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_6
    move-object v12, v7

    .line 124
    check-cast v12, Loi/q;

    .line 125
    .line 126
    invoke-interface {v15}, Lz0/n;->J()V

    .line 127
    .line 128
    .line 129
    const/16 v17, 0x0

    .line 130
    .line 131
    const v18, 0x8fcd

    .line 132
    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    move-object v5, v2

    .line 136
    const/4 v2, 0x0

    .line 137
    iget-object v1, v1, Lab/f$e;->b:Ljava/util/List;

    .line 138
    .line 139
    move-object v6, v3

    .line 140
    move-object v3, v1

    .line 141
    move-object v1, v5

    .line 142
    const/4 v5, 0x0

    .line 143
    move-object v7, v6

    .line 144
    const/4 v6, 0x0

    .line 145
    move-object v8, v7

    .line 146
    const/4 v7, 0x0

    .line 147
    move-object v9, v8

    .line 148
    const/4 v8, 0x0

    .line 149
    move-object v10, v9

    .line 150
    const/4 v9, 0x0

    .line 151
    move-object v13, v10

    .line 152
    const/4 v10, 0x0

    .line 153
    iget-object v0, v0, Lcb/G0;->d:Loi/p;

    .line 154
    .line 155
    const/4 v14, 0x0

    .line 156
    const/high16 v16, 0x30000

    .line 157
    .line 158
    move-object/from16 v19, v13

    .line 159
    .line 160
    move-object v13, v0

    .line 161
    move-object/from16 v0, v19

    .line 162
    .line 163
    invoke-static/range {v0 .. v18}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 164
    .line 165
    .line 166
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object v0
.end method
