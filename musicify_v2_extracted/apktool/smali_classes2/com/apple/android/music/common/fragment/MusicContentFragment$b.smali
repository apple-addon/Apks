.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;->g1(Lcom/apple/android/music/common/y;JLoi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic b:Lcom/apple/android/music/common/y;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/y;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;->b:Lcom/apple/android/music/common/y;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/b1;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$FilledTonalToggleButton"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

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
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_5

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/common/MainActivityViewModel;->getLibraryTabName()Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v2}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v3, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;->b:Lcom/apple/android/music/common/y;

    .line 57
    .line 58
    iget-object v4, v3, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 59
    .line 60
    sget-object v5, Lcom/apple/android/music/common/z;->LIBRARY:Lcom/apple/android/music/common/z;

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    if-ne v4, v5, :cond_2

    .line 64
    .line 65
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    move-object v1, v6

    .line 73
    :goto_1
    if-nez v1, :cond_5

    .line 74
    .line 75
    iget-object v1, v3, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 76
    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    :cond_3
    if-nez v6, :cond_4

    .line 84
    .line 85
    const-string v1, "null"

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move-object v1, v6

    .line 89
    :cond_5
    :goto_2
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 90
    .line 91
    invoke-interface {v2, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    check-cast v3, Lbc/g;

    .line 96
    .line 97
    iget-object v3, v3, Lbc/g;->u:Lg8/a;

    .line 98
    .line 99
    invoke-virtual {v3, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 100
    .line 101
    .line 102
    move-result-object v22

    .line 103
    iget-boolean v0, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;->c:Z

    .line 104
    .line 105
    if-eqz v0, :cond_6

    .line 106
    .line 107
    const v0, 0x81ab642

    .line 108
    .line 109
    .line 110
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 111
    .line 112
    .line 113
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 114
    .line 115
    invoke-interface {v2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lbc/a;

    .line 120
    .line 121
    iget-wide v3, v0, Lbc/a;->J:J

    .line 122
    .line 123
    invoke-interface {v2}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    :goto_3
    move-wide v4, v3

    .line 127
    goto :goto_4

    .line 128
    :cond_6
    const v0, 0x81c12a5

    .line 129
    .line 130
    .line 131
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 132
    .line 133
    .line 134
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 135
    .line 136
    invoke-interface {v2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Lbc/a;

    .line 141
    .line 142
    iget-wide v3, v0, Lbc/a;->z:J

    .line 143
    .line 144
    invoke-interface {v2}, Lz0/n;->J()V

    .line 145
    .line 146
    .line 147
    goto :goto_3

    .line 148
    :goto_4
    const/16 v25, 0x0

    .line 149
    .line 150
    const v26, 0x1fffa

    .line 151
    .line 152
    .line 153
    const/4 v3, 0x0

    .line 154
    const-wide/16 v6, 0x0

    .line 155
    .line 156
    const/4 v8, 0x0

    .line 157
    const/4 v9, 0x0

    .line 158
    const/4 v10, 0x0

    .line 159
    const-wide/16 v11, 0x0

    .line 160
    .line 161
    const/4 v13, 0x0

    .line 162
    const/4 v14, 0x0

    .line 163
    const-wide/16 v15, 0x0

    .line 164
    .line 165
    const/16 v17, 0x0

    .line 166
    .line 167
    const/16 v18, 0x0

    .line 168
    .line 169
    const/16 v19, 0x0

    .line 170
    .line 171
    const/16 v20, 0x0

    .line 172
    .line 173
    const/16 v21, 0x0

    .line 174
    .line 175
    const/16 v24, 0x0

    .line 176
    .line 177
    move-object/from16 v23, v2

    .line 178
    .line 179
    move-object v2, v1

    .line 180
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 181
    .line 182
    .line 183
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 184
    .line 185
    return-object v0
.end method
