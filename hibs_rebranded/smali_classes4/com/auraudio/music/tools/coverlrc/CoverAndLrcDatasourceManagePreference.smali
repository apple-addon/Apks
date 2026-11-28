.class public Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final COVER_AM:Ljava/lang/String; = "AM"

.field public static final COVER_BD:Ljava/lang/String; = "BD"

.field public static final COVER_GCM:Ljava/lang/String; = "GCM"

.field public static final COVER_KG:Ljava/lang/String; = "KG"

.field public static final COVER_MiGu:Ljava/lang/String; = "MG"

.field public static final COVER_WY:Ljava/lang/String; = "WY"

.field public static final LRC_BD:Ljava/lang/String; = "BD"

.field public static final LRC_HiBy:Ljava/lang/String; = "HiBy"

.field public static final LRC_KG:Ljava/lang/String; = "KG"

.field public static final LRC_KW:Ljava/lang/String; = "KW"

.field public static final LRC_MiGu:Ljava/lang/String; = "MG"

.field public static final LRC_WY:Ljava/lang/String; = "WY"

.field private static final SP_COVER_DS_KEY:Ljava/lang/String; = "coverDataSourcesV2"

.field private static final SP_LRC_DS_KEY:Ljava/lang/String; = "lrcDataSourcesV2"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static loadCoverDataSources(Landroid/content/Context;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "coverDataSourcesV2"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    :try_start_0
    new-instance v1, Lcom/google/gson/Gson;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$1;

    .line 25
    .line 26
    invoke-direct {v2}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$1;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    :goto_0
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 62
    .line 63
    iget-boolean v3, v2, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->isFromPlugin:Z

    .line 64
    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v3, v2}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-nez v2, :cond_1

    .line 78
    .line 79
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    if-nez v0, :cond_3

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$2;

    .line 86
    .line 87
    invoke-direct {v0}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$2;-><init>()V

    .line 88
    .line 89
    .line 90
    :cond_3
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v1}, LM5/b;->c()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_7

    .line 99
    .line 100
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_7

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    check-cast v2, LM5/g;

    .line 115
    .line 116
    iget-object v3, v2, LM5/g;->b:Ljava/lang/String;

    .line 117
    .line 118
    if-nez v3, :cond_4

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_6

    .line 130
    .line 131
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    check-cast v4, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 136
    .line 137
    iget-object v5, v2, LM5/g;->b:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v4, v4, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-eqz v4, :cond_5

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_6
    new-instance v3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 149
    .line 150
    iget-object v2, v2, LM5/g;->b:Ljava/lang/String;

    .line 151
    .line 152
    const/4 v4, 0x0

    .line 153
    const/4 v5, 0x1

    .line 154
    invoke-direct {v3, v2, v4, v5}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;ZZ)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_7
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;->saveCoverDataSources(Landroid/content/Context;Ljava/util/List;)V

    .line 162
    .line 163
    .line 164
    return-object v0
.end method

.method public static loadLrcDataSources(Landroid/content/Context;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "lrcDataSourcesV2"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    :try_start_0
    new-instance v1, Lcom/google/gson/Gson;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$3;

    .line 25
    .line 26
    invoke-direct {v2}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$3;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    :goto_0
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;

    .line 62
    .line 63
    iget-boolean v3, v2, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->isFromPlugin:Z

    .line 64
    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v3, v2}, LM5/b;->e(Ljava/lang/String;)LM5/g;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-nez v2, :cond_1

    .line 78
    .line 79
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    if-nez v0, :cond_3

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$4;

    .line 86
    .line 87
    invoke-direct {v0}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$4;-><init>()V

    .line 88
    .line 89
    .line 90
    :cond_3
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v1}, LM5/b;->f()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_7

    .line 99
    .line 100
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_7

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    check-cast v2, LM5/g;

    .line 115
    .line 116
    iget-object v3, v2, LM5/g;->b:Ljava/lang/String;

    .line 117
    .line 118
    if-nez v3, :cond_4

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_6

    .line 130
    .line 131
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    check-cast v4, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;

    .line 136
    .line 137
    iget-object v5, v2, LM5/g;->b:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v4, v4, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-eqz v4, :cond_5

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_6
    new-instance v3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;

    .line 149
    .line 150
    iget-object v2, v2, LM5/g;->b:Ljava/lang/String;

    .line 151
    .line 152
    const/4 v4, 0x0

    .line 153
    const/4 v5, 0x1

    .line 154
    invoke-direct {v3, v2, v4, v5}, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;-><init>(Ljava/lang/String;ZZ)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_7
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;->saveLrcDataSources(Landroid/content/Context;Ljava/util/List;)V

    .line 162
    .line 163
    .line 164
    return-object v0
.end method

.method public static saveCoverDataSources(Landroid/content/Context;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "coverDataSourcesV2"

    .line 19
    .line 20
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static saveLrcDataSources(Landroid/content/Context;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "lrcDataSourcesV2"

    .line 19
    .line 20
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
