.class public final synthetic Lׅ/jq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/yq1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/jq1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/jq1;->A:Lׅ/yq1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/jq1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/jq1;->A:Lׅ/yq1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/yq1;->e()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lׅ/jq1;->A:Lׅ/yq1;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/yq1;->h()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Lׅ/jq1;->A:Lׅ/yq1;

    .line 19
    .line 20
    iget-boolean v1, v0, Lׅ/yq1;->с:Z

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, v0, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lׅ/yq1;->r(Landroid/preference/Preference;)V

    .line 31
    .line 32
    .line 33
    iput-object v2, v0, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 34
    .line 35
    iput-object v2, v0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v1, v0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 43
    .line 44
    invoke-static {v3, v1}, Lׅ/yq1;->Н(Landroid/preference/Preference;Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lׅ/yq1;->r(Landroid/preference/Preference;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iput-object v2, v0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 54
    .line 55
    :cond_3
    :goto_0
    return-void

    .line 56
    :pswitch_2
    iget-object v0, p0, Lׅ/jq1;->A:Lׅ/yq1;

    .line 57
    .line 58
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const-string v3, "RestLibrary"

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lׅ/bf1;

    .line 75
    .line 76
    if-eqz v2, :cond_6

    .line 77
    .line 78
    iget-object v2, v2, Lׅ/bf1;->B:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-nez v1, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    invoke-virtual {v1}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 92
    .line 93
    if-nez v2, :cond_5

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v1}, Landroid/content/ContentProviderClient;->release()Z

    .line 101
    .line 102
    .line 103
    const-string v1, "_id <= 1000"

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    const-string v4, "reverb_presets"

    .line 107
    .line 108
    invoke-virtual {v2, v4, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v2}, Lׅ/tt0;->К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 112
    .line 113
    .line 114
    :goto_1
    return-void

    .line 115
    :cond_6
    new-instance v0, Ljava/lang/AssertionError;

    .line 116
    .line 117
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 118
    .line 119
    .line 120
    throw v0

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
