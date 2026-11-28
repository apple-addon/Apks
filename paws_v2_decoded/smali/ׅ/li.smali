.class public final synthetic Lׅ/li;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Z

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Lׅ/jn0;IZLjava/util/ArrayList;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/li;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/li;->x:Ljava/lang/Object;

    iput p2, p0, Lׅ/li;->A:I

    iput-boolean p3, p0, Lׅ/li;->X:Z

    iput-object p4, p0, Lׅ/li;->y:Ljava/io/Serializable;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/mi;Ljava/lang/String;ZI)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/li;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/li;->x:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/li;->y:Ljava/io/Serializable;

    iput-boolean p3, p0, Lׅ/li;->X:Z

    iput p4, p0, Lׅ/li;->A:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/li;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/li;->x:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/jn0;

    .line 9
    .line 10
    iget v1, p0, Lׅ/li;->A:I

    .line 11
    .line 12
    iget-boolean v2, p0, Lׅ/li;->X:Z

    .line 13
    .line 14
    iget-object v3, p0, Lׅ/li;->y:Ljava/io/Serializable;

    .line 15
    .line 16
    move-object v4, v3

    .line 17
    check-cast v4, Ljava/util/ArrayList;

    .line 18
    .line 19
    const/4 v8, 0x0

    .line 20
    const/16 v9, 0x3e

    .line 21
    .line 22
    const-string v5, "\n"

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    invoke-static/range {v4 .. v9}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget v4, v0, Lׅ/jn0;->у:I

    .line 31
    .line 32
    if-ne v1, v4, :cond_4

    .line 33
    .line 34
    iget-boolean v1, v0, Lׅ/jn0;->К:Z

    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v1, 0x0

    .line 40
    iput-boolean v1, v0, Lׅ/jn0;->К:Z

    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/jn0;->A()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/jn0;->х()V

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-object v0, v0, Lׅ/jn0;->х:Lׅ/bs1;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    iget-object v0, v0, Lׅ/bs1;->В:Lׅ/cs1;

    .line 56
    .line 57
    iget-boolean v2, v0, Lׅ/yq1;->с:Z

    .line 58
    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {v0}, Lׅ/cs1;->N()V

    .line 63
    .line 64
    .line 65
    const-string v2, "long_volume_controls"

    .line 66
    .line 67
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 68
    .line 69
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Landroid/preference/SwitchPreference;

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 76
    .line 77
    .line 78
    iget-object v2, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 79
    .line 80
    new-instance v3, Lׅ/xr1;

    .line 81
    .line 82
    invoke-direct {v3, v0, v1}, Lׅ/xr1;-><init>(Lׅ/cs1;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    invoke-virtual {v0, v1}, Lׅ/jn0;->Х(Z)V

    .line 90
    .line 91
    .line 92
    iget-object v1, v0, Lׅ/jn0;->х:Lׅ/bs1;

    .line 93
    .line 94
    if-eqz v1, :cond_4

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_3

    .line 101
    .line 102
    iget-object v0, v0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 103
    .line 104
    const v2, 0x7f080487

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    :cond_3
    invoke-virtual {v1, v3}, Lׅ/bs1;->В(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    :goto_0
    return-void

    .line 115
    :pswitch_0
    iget-object v0, p0, Lׅ/li;->x:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, Lׅ/mi;

    .line 118
    .line 119
    iget-object v1, p0, Lׅ/li;->y:Ljava/io/Serializable;

    .line 120
    .line 121
    check-cast v1, Ljava/lang/String;

    .line 122
    .line 123
    iget-boolean v2, p0, Lׅ/li;->X:Z

    .line 124
    .line 125
    iget v3, p0, Lׅ/li;->A:I

    .line 126
    .line 127
    invoke-virtual {v0, v1, v3, v2}, Lׅ/mi;->А(Ljava/lang/String;IZ)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
