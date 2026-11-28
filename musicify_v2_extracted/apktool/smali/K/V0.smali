.class public final synthetic LK/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LK/V0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, LK/V0;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw0/n6;

    .line 9
    .line 10
    sget-object v2, Ly0/W;->d:Lz1/X;

    .line 11
    .line 12
    sget-object v3, Ly0/W;->e:Lz1/X;

    .line 13
    .line 14
    sget-object v4, Ly0/W;->f:Lz1/X;

    .line 15
    .line 16
    sget-object v5, Ly0/W;->g:Lz1/X;

    .line 17
    .line 18
    sget-object v6, Ly0/W;->h:Lz1/X;

    .line 19
    .line 20
    sget-object v7, Ly0/W;->i:Lz1/X;

    .line 21
    .line 22
    sget-object v8, Ly0/W;->m:Lz1/X;

    .line 23
    .line 24
    sget-object v9, Ly0/W;->n:Lz1/X;

    .line 25
    .line 26
    sget-object v10, Ly0/W;->o:Lz1/X;

    .line 27
    .line 28
    sget-object v11, Ly0/W;->a:Lz1/X;

    .line 29
    .line 30
    sget-object v12, Ly0/W;->b:Lz1/X;

    .line 31
    .line 32
    sget-object v13, Ly0/W;->c:Lz1/X;

    .line 33
    .line 34
    sget-object v14, Ly0/W;->j:Lz1/X;

    .line 35
    .line 36
    sget-object v15, Ly0/W;->k:Lz1/X;

    .line 37
    .line 38
    sget-object v16, Ly0/W;->l:Lz1/X;

    .line 39
    .line 40
    move-object/from16 v17, v2

    .line 41
    .line 42
    move-object/from16 v18, v3

    .line 43
    .line 44
    move-object/from16 v19, v4

    .line 45
    .line 46
    move-object/from16 v20, v5

    .line 47
    .line 48
    move-object/from16 v21, v6

    .line 49
    .line 50
    move-object/from16 v22, v7

    .line 51
    .line 52
    move-object/from16 v23, v8

    .line 53
    .line 54
    move-object/from16 v24, v9

    .line 55
    .line 56
    move-object/from16 v25, v10

    .line 57
    .line 58
    move-object/from16 v26, v11

    .line 59
    .line 60
    move-object/from16 v27, v12

    .line 61
    .line 62
    move-object/from16 v28, v13

    .line 63
    .line 64
    move-object/from16 v29, v14

    .line 65
    .line 66
    move-object/from16 v30, v15

    .line 67
    .line 68
    move-object/from16 v31, v16

    .line 69
    .line 70
    invoke-direct/range {v1 .. v31}, Lw0/n6;-><init>(Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V

    .line 71
    .line 72
    .line 73
    return-object v1

    .line 74
    :pswitch_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 75
    .line 76
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0

    .line 81
    :pswitch_1
    const v0, 0x7f08078e

    .line 82
    .line 83
    .line 84
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0

    .line 89
    :pswitch_2
    const-string v0, "Error loading more social room items"

    .line 90
    .line 91
    return-object v0

    .line 92
    :pswitch_3
    invoke-static {}, Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier;->a()Ljava/util/Map;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :pswitch_4
    sget-object v0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 98
    .line 99
    new-instance v0, Lh8/a;

    .line 100
    .line 101
    const v1, 0x7f0a063c

    .line 102
    .line 103
    .line 104
    const v2, 0x7f0a00d2

    .line 105
    .line 106
    .line 107
    const v3, 0x7f0a063b

    .line 108
    .line 109
    .line 110
    invoke-direct {v0, v3, v1, v2}, Lh8/a;-><init>(III)V

    .line 111
    .line 112
    .line 113
    filled-new-array {v0}, [Lh8/a;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    return-object v0

    .line 122
    :pswitch_5
    const-string v0, "AppleCuratorViewModel: Failed to get curator or grouping data"

    .line 123
    .line 124
    return-object v0

    .line 125
    :pswitch_6
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->h()Landroidx/lifecycle/MutableLiveData;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    return-object v0

    .line 130
    :pswitch_7
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->E()Lkotlin/Unit;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0

    .line 135
    :pswitch_8
    new-instance v0, LK/U0;

    .line 136
    .line 137
    invoke-direct {v0}, LK/U0;-><init>()V

    .line 138
    .line 139
    .line 140
    return-object v0

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
