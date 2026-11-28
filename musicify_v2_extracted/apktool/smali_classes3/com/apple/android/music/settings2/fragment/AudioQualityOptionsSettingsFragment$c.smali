.class public final Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:F

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;->a:F

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;->b:Lz0/t0;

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
    sget v1, Lz1/c;->e:I

    .line 42
    .line 43
    sget v1, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->c:I

    .line 44
    .line 45
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;->b:Lz0/t0;

    .line 46
    .line 47
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 52
    .line 53
    iget v1, v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->c:I

    .line 54
    .line 55
    invoke-static {v2, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x6

    .line 61
    invoke-static {v1, v3, v4}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 66
    .line 67
    invoke-interface {v2, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Lbc/g;

    .line 72
    .line 73
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 74
    .line 75
    invoke-virtual {v3, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 76
    .line 77
    .line 78
    move-result-object v19

    .line 79
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 80
    .line 81
    invoke-interface {v2, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    check-cast v3, Lbc/a;

    .line 86
    .line 87
    iget-wide v4, v3, Lbc/a;->A:J

    .line 88
    .line 89
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 90
    .line 91
    const v3, 0x7f07050d

    .line 92
    .line 93
    .line 94
    invoke-static {v2, v3}, LE1/M;->f(Lz0/n;I)F

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    const/4 v10, 0x0

    .line 99
    const/16 v11, 0x8

    .line 100
    .line 101
    iget v7, v0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;->a:F

    .line 102
    .line 103
    move v9, v7

    .line 104
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    const/16 v22, 0x0

    .line 109
    .line 110
    const v23, 0x3fff8

    .line 111
    .line 112
    .line 113
    const-wide/16 v6, 0x0

    .line 114
    .line 115
    const-wide/16 v8, 0x0

    .line 116
    .line 117
    const/4 v10, 0x0

    .line 118
    const-wide/16 v11, 0x0

    .line 119
    .line 120
    const/4 v13, 0x0

    .line 121
    const/4 v14, 0x0

    .line 122
    const/4 v15, 0x0

    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    const/16 v17, 0x0

    .line 126
    .line 127
    const/16 v18, 0x0

    .line 128
    .line 129
    const/16 v21, 0x0

    .line 130
    .line 131
    move-object/from16 v20, v2

    .line 132
    .line 133
    move-object v2, v1

    .line 134
    invoke-static/range {v2 .. v23}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 135
    .line 136
    .line 137
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object v0
.end method
