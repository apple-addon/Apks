.class public final synthetic LG5/h;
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
    iput p1, p0, LG5/h;->a:I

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
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, LG5/h;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const-wide v0, 0xff6200eeL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    const-wide v0, 0xff3700b3L

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 23
    .line 24
    .line 25
    move-result-wide v5

    .line 26
    const-wide v0, 0xff03dac6L

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v7

    .line 35
    const-wide v0, 0xff018786L

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v9

    .line 44
    sget-wide v11, LV0/y;->e:J

    .line 45
    .line 46
    const-wide v0, 0xffb00020L

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v15

    .line 55
    sget-wide v19, LV0/y;->b:J

    .line 56
    .line 57
    new-instance v2, Lq0/o;

    .line 58
    .line 59
    move-wide v13, v11

    .line 60
    move-wide/from16 v17, v11

    .line 61
    .line 62
    move-wide/from16 v21, v19

    .line 63
    .line 64
    move-wide/from16 v23, v19

    .line 65
    .line 66
    move-wide/from16 v25, v11

    .line 67
    .line 68
    invoke-direct/range {v2 .. v26}, Lq0/o;-><init>(JJJJJJJJJJJJ)V

    .line 69
    .line 70
    .line 71
    return-object v2

    .line 72
    :pswitch_0
    invoke-static {}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->d()Landroidx/lifecycle/MediatorLiveData;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    return-object v0

    .line 77
    :pswitch_1
    invoke-static {}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->b()Lw9/a;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    :pswitch_2
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->f()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :pswitch_3
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->a()Landroidx/lifecycle/MutableLiveData;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0

    .line 92
    :pswitch_4
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->e:I

    .line 93
    .line 94
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object v0

    .line 97
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->b()Lcom/google/gson/Gson;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    return-object v0

    .line 102
    :pswitch_6
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->q()Lkotlin/Unit;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    return-object v0

    .line 107
    :pswitch_7
    const/4 v0, 0x0

    .line 108
    :try_start_0
    const-class v1, LG5/i;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-eqz v1, :cond_0

    .line 115
    .line 116
    new-instance v2, LG5/g;

    .line 117
    .line 118
    new-instance v3, LF5/d;

    .line 119
    .line 120
    invoke-direct {v3, v1}, LF5/d;-><init>(Ljava/lang/ClassLoader;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v2, v1, v3}, LG5/g;-><init>(Ljava/lang/ClassLoader;LF5/d;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_0
    move-object v2, v0

    .line 128
    :goto_0
    if-eqz v2, :cond_5

    .line 129
    .line 130
    invoke-virtual {v2}, LG5/g;->a()Landroidx/window/extensions/layout/WindowLayoutComponent;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    if-eqz v2, :cond_5

    .line 135
    .line 136
    new-instance v3, LF5/d;

    .line 137
    .line 138
    invoke-direct {v3, v1}, LF5/d;-><init>(Ljava/lang/ClassLoader;)V

    .line 139
    .line 140
    .line 141
    sget-object v1, LF5/f;->a:LF5/f;

    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    invoke-static {}, LF5/f;->a()I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    const/16 v4, 0x9

    .line 151
    .line 152
    if-lt v1, v4, :cond_1

    .line 153
    .line 154
    new-instance v1, LI5/f;

    .line 155
    .line 156
    invoke-direct {v1, v2, v3}, LI5/d;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;LF5/d;)V

    .line 157
    .line 158
    .line 159
    :goto_1
    move-object v0, v1

    .line 160
    goto :goto_2

    .line 161
    :cond_1
    const/4 v4, 0x6

    .line 162
    if-lt v1, v4, :cond_2

    .line 163
    .line 164
    new-instance v1, LI5/e;

    .line 165
    .line 166
    invoke-direct {v1, v2, v3}, LI5/d;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;LF5/d;)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_2
    const/4 v4, 0x2

    .line 171
    if-lt v1, v4, :cond_3

    .line 172
    .line 173
    new-instance v1, LI5/d;

    .line 174
    .line 175
    invoke-direct {v1, v2, v3}, LI5/d;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;LF5/d;)V

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_3
    const/4 v4, 0x1

    .line 180
    if-ne v1, v4, :cond_4

    .line 181
    .line 182
    new-instance v1, LI5/c;

    .line 183
    .line 184
    invoke-direct {v1, v2, v3}, LI5/c;-><init>(Landroidx/window/extensions/layout/WindowLayoutComponent;LF5/d;)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_4
    new-instance v1, LI5/a;

    .line 189
    .line 190
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :catchall_0
    :cond_5
    :goto_2
    return-object v0

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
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
