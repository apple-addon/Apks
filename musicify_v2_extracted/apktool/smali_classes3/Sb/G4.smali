.class public final LSb/G4;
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

.field public final synthetic b:LX/d;

.field public final synthetic c:LSb/H4;

.field public final synthetic d:F

.field public final synthetic e:LO/v1;

.field public final synthetic f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Loi/p;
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

.field public final synthetic l:Z

.field public final synthetic x:F


# direct methods
.method public constructor <init>(FLX/d;LSb/H4;FLO/v1;Ljava/util/List;ILjava/lang/String;Loi/q;Loi/p;ZF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/G4;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LSb/G4;->b:LX/d;

    .line 7
    .line 8
    iput-object p3, p0, LSb/G4;->c:LSb/H4;

    .line 9
    .line 10
    iput p4, p0, LSb/G4;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LSb/G4;->e:LO/v1;

    .line 13
    .line 14
    iput-object p6, p0, LSb/G4;->f:Ljava/util/List;

    .line 15
    .line 16
    iput p7, p0, LSb/G4;->g:I

    .line 17
    .line 18
    iput-object p8, p0, LSb/G4;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p9, p0, LSb/G4;->j:Loi/q;

    .line 21
    .line 22
    iput-object p10, p0, LSb/G4;->k:Loi/p;

    .line 23
    .line 24
    iput-boolean p11, p0, LSb/G4;->l:Z

    .line 25
    .line 26
    iput p12, p0, LSb/G4;->x:F

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v14, p1

    .line 4
    .line 5
    check-cast v14, Lz0/n;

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
    invoke-interface {v14}, Lz0/n;->j()Z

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
    invoke-interface {v14}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    .line 33
    .line 34
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 35
    .line 36
    invoke-interface {v14, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lbc/l;

    .line 41
    .line 42
    iget v1, v1, Lbc/l;->b:F

    .line 43
    .line 44
    iget v2, v0, LSb/G4;->a:F

    .line 45
    .line 46
    const/16 v3, 0xa

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-static {v2, v4, v1, v4, v3}, LS/O0;->b(FFFFI)LS/T0;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const v1, -0x6431c231

    .line 54
    .line 55
    .line 56
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    iget-object v1, v0, LSb/G4;->f:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-nez v3, :cond_2

    .line 70
    .line 71
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 72
    .line 73
    if-ne v4, v3, :cond_3

    .line 74
    .line 75
    :cond_2
    new-instance v4, LCk/H;

    .line 76
    .line 77
    const/4 v3, 0x1

    .line 78
    invoke-direct {v4, v1, v3}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v14, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    move-object v9, v4

    .line 85
    check-cast v9, Loi/l;

    .line 86
    .line 87
    invoke-interface {v14}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    new-instance v15, LSb/F4;

    .line 91
    .line 92
    iget-boolean v1, v0, LSb/G4;->l:Z

    .line 93
    .line 94
    iget v3, v0, LSb/G4;->x:F

    .line 95
    .line 96
    iget v4, v0, LSb/G4;->g:I

    .line 97
    .line 98
    iget-object v5, v0, LSb/G4;->f:Ljava/util/List;

    .line 99
    .line 100
    iget-object v7, v0, LSb/G4;->h:Ljava/lang/String;

    .line 101
    .line 102
    iget-object v8, v0, LSb/G4;->j:Loi/q;

    .line 103
    .line 104
    iget-object v10, v0, LSb/G4;->k:Loi/p;

    .line 105
    .line 106
    move/from16 v21, v1

    .line 107
    .line 108
    move/from16 v22, v3

    .line 109
    .line 110
    move/from16 v16, v4

    .line 111
    .line 112
    move-object/from16 v17, v5

    .line 113
    .line 114
    move-object/from16 v18, v7

    .line 115
    .line 116
    move-object/from16 v19, v8

    .line 117
    .line 118
    move-object/from16 v20, v10

    .line 119
    .line 120
    invoke-direct/range {v15 .. v22}, LSb/F4;-><init>(ILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;ZF)V

    .line 121
    .line 122
    .line 123
    const v1, -0x385e8713

    .line 124
    .line 125
    .line 126
    const/4 v3, 0x1

    .line 127
    invoke-static {v1, v3, v15, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    iget-object v3, v0, LSb/G4;->c:LSb/H4;

    .line 132
    .line 133
    const/4 v11, 0x0

    .line 134
    const/16 v16, 0x3b12

    .line 135
    .line 136
    iget-object v1, v0, LSb/G4;->b:LX/d;

    .line 137
    .line 138
    move-object v4, v1

    .line 139
    const/4 v1, 0x0

    .line 140
    move-object v5, v4

    .line 141
    const/4 v4, 0x0

    .line 142
    move-object v7, v5

    .line 143
    iget v5, v0, LSb/G4;->d:F

    .line 144
    .line 145
    iget-object v0, v0, LSb/G4;->e:LO/v1;

    .line 146
    .line 147
    const/4 v8, 0x0

    .line 148
    const/4 v10, 0x0

    .line 149
    const/4 v12, 0x0

    .line 150
    const/high16 v15, 0x180000

    .line 151
    .line 152
    move-object/from16 v23, v7

    .line 153
    .line 154
    move-object v7, v0

    .line 155
    move-object/from16 v0, v23

    .line 156
    .line 157
    invoke-static/range {v0 .. v16}, LX/A;->a(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;Lz0/n;II)V

    .line 158
    .line 159
    .line 160
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object v0
.end method
