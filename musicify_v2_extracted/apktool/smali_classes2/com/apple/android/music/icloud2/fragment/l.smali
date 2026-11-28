.class public final Lcom/apple/android/music/icloud2/fragment/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/l;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/l;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 7
    .line 8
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
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v13, p2

    .line 8
    .line 9
    check-cast v13, Lz0/n;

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
    const-string v3, "$this$PreferenceCard"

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
    invoke-interface {v13}, Lz0/n;->j()Z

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
    invoke-interface {v13}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 42
    .line 43
    iget-object v1, v0, Lcom/apple/android/music/icloud2/fragment/l;->a:Lz0/t0;

    .line 44
    .line 45
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/lang/String;

    .line 50
    .line 51
    const v3, -0x62091162

    .line 52
    .line 53
    .line 54
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 66
    .line 67
    if-nez v3, :cond_2

    .line 68
    .line 69
    if-ne v4, v5, :cond_3

    .line 70
    .line 71
    :cond_2
    new-instance v4, LK/P;

    .line 72
    .line 73
    const/4 v3, 0x3

    .line 74
    invoke-direct {v4, v1, v3}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v13, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_3
    move-object v3, v4

    .line 81
    check-cast v3, Loi/l;

    .line 82
    .line 83
    invoke-interface {v13}, Lz0/n;->J()V

    .line 84
    .line 85
    .line 86
    const v4, 0x7f1404a6

    .line 87
    .line 88
    .line 89
    invoke-static {v13, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    const v4, -0x6208ec55

    .line 94
    .line 95
    .line 96
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/l;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 100
    .line 101
    invoke-interface {v13, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    or-int/2addr v4, v6

    .line 110
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    if-nez v4, :cond_4

    .line 115
    .line 116
    if-ne v6, v5, :cond_5

    .line 117
    .line 118
    :cond_4
    new-instance v6, Lb9/e0;

    .line 119
    .line 120
    const/4 v4, 0x0

    .line 121
    invoke-direct {v6, v0, v1, v4}, Lb9/e0;-><init>(Ljava/lang/Object;Lz0/t0;I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v13, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    move-object v11, v6

    .line 128
    check-cast v11, Loi/a;

    .line 129
    .line 130
    invoke-interface {v13}, Lz0/n;->J()V

    .line 131
    .line 132
    .line 133
    const/4 v15, 0x0

    .line 134
    const/16 v16, 0x41c

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    const/4 v5, 0x0

    .line 138
    const/4 v6, 0x0

    .line 139
    const/4 v8, 0x1

    .line 140
    const/4 v9, 0x7

    .line 141
    const/4 v10, 0x7

    .line 142
    const/4 v12, 0x0

    .line 143
    const/high16 v14, 0x6d80000

    .line 144
    .line 145
    invoke-static/range {v2 .. v16}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 146
    .line 147
    .line 148
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    .line 150
    return-object v0
.end method
