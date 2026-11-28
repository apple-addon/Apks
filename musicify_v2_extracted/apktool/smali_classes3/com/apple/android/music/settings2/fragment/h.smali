.class public final Lcom/apple/android/music/settings2/fragment/h;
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
.field public final synthetic a:LSa/d0;

.field public final synthetic b:LF7/g;


# direct methods
.method public constructor <init>(LSa/d0;LF7/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/h;->a:LSa/d0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/h;->b:LF7/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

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
    const-string v4, "$this$item"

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
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 42
    invoke-static {v2, v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->g(Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    iget-object v3, v0, Lcom/apple/android/music/settings2/fragment/h;->a:LSa/d0;

    .line 46
    .line 47
    iget-object v4, v3, LSa/d0;->h:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    const v4, 0xfb0cc77

    .line 52
    .line 53
    .line 54
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v0, Lcom/apple/android/music/settings2/fragment/h;->b:LF7/g;

    .line 58
    .line 59
    iget-object v3, v3, LSa/d0;->h:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v3, v0, v2, v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->a(Ljava/lang/String;LF7/g;Lz0/n;I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v2}, Lz0/n;->J()V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    iget-object v0, v3, LSa/d0;->i:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    const v3, 0xfb45a3e

    .line 73
    .line 74
    .line 75
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 76
    .line 77
    .line 78
    const v3, 0x667a65b1

    .line 79
    .line 80
    .line 81
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    sget v3, Lz1/c;->e:I

    .line 85
    .line 86
    new-instance v3, Lz1/S;

    .line 87
    .line 88
    new-instance v4, Lz1/L;

    .line 89
    .line 90
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 91
    .line 92
    invoke-interface {v2, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lbc/a;

    .line 97
    .line 98
    iget-wide v5, v5, Lbc/a;->J:J

    .line 99
    .line 100
    sget-object v21, LK1/i;->c:LK1/i;

    .line 101
    .line 102
    const/16 v22, 0x0

    .line 103
    .line 104
    const v23, 0xeffe

    .line 105
    .line 106
    .line 107
    const-wide/16 v7, 0x0

    .line 108
    .line 109
    const/4 v9, 0x0

    .line 110
    const/4 v10, 0x0

    .line 111
    const/4 v11, 0x0

    .line 112
    const/4 v12, 0x0

    .line 113
    const/4 v13, 0x0

    .line 114
    const-wide/16 v14, 0x0

    .line 115
    .line 116
    const/16 v16, 0x0

    .line 117
    .line 118
    const/16 v17, 0x0

    .line 119
    .line 120
    const/16 v18, 0x0

    .line 121
    .line 122
    const-wide/16 v19, 0x0

    .line 123
    .line 124
    invoke-direct/range {v4 .. v23}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 125
    .line 126
    .line 127
    const/16 v5, 0xe

    .line 128
    .line 129
    invoke-direct {v3, v4, v5}, Lz1/S;-><init>(Lz1/L;I)V

    .line 130
    .line 131
    .line 132
    const/4 v4, 0x4

    .line 133
    invoke-static {v0, v3, v4}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-interface {v2}, Lz0/n;->J()V

    .line 138
    .line 139
    .line 140
    invoke-static {v0, v2, v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->e(Lz1/c;Lz0/n;I)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v2}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_3
    const v0, 0xfb59d14

    .line 148
    .line 149
    .line 150
    invoke-interface {v2, v0}, Lz0/n;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v2}, Lz0/n;->J()V

    .line 154
    .line 155
    .line 156
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object v0
.end method
