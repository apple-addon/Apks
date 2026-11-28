.class public final synthetic Lׅ/br1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic A:Ljava/io/Serializable;

.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/br1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/br1;->B:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/br1;->А:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/br1;->A:Ljava/io/Serializable;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 8

    .line 1
    iget v0, p0, Lׅ/br1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lׅ/br1;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p2, Lׅ/vt1;

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/br1;->А:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Landroid/content/pm/PackageManager;

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/br1;->A:Ljava/io/Serializable;

    .line 16
    .line 17
    move-object v2, v0

    .line 18
    check-cast v2, Lׅ/oy;

    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v3, "SettingsHelperUiIcon"

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    :try_start_0
    new-instance v0, Landroid/content/ComponentName;

    .line 37
    .line 38
    iget-object v5, p2, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-direct {v0, v5, p1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0, v4, v4}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    invoke-static {v3, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    :goto_0
    const/4 v5, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    :goto_1
    iget v0, v2, Lׅ/oy;->A:I

    .line 58
    .line 59
    if-ge v6, v0, :cond_1

    .line 60
    .line 61
    iget-object v0, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, [Landroid/content/ComponentName;

    .line 64
    .line 65
    aget-object v0, v0, v6

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {p1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-nez v7, :cond_0

    .line 76
    .line 77
    const/4 v7, 0x2

    .line 78
    :try_start_1
    invoke-virtual {v1, v0, v7, v4}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catchall_1
    move-exception v0

    .line 83
    invoke-static {v3, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    :cond_0
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    iget-object p1, p2, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 90
    .line 91
    const p2, 0x7f0801b7

    .line 92
    .line 93
    .line 94
    invoke-static {p1, p2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 99
    .line 100
    .line 101
    :cond_2
    return v4

    .line 102
    :pswitch_0
    iget-object v0, p0, Lׅ/br1;->B:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lׅ/lr1;

    .line 105
    .line 106
    iget-object v1, p0, Lׅ/br1;->А:Ljava/lang/Object;

    .line 107
    .line 108
    move-object v6, v1

    .line 109
    check-cast v6, Lׅ/nr1;

    .line 110
    .line 111
    iget-object v1, p0, Lׅ/br1;->A:Ljava/io/Serializable;

    .line 112
    .line 113
    move-object v3, v1

    .line 114
    check-cast v3, Lׅ/ni;

    .line 115
    .line 116
    const-string v1, "null cannot be cast to non-null type kotlin.Int"

    .line 117
    .line 118
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    move-object v1, p2

    .line 122
    check-cast v1, Ljava/lang/Integer;

    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    new-instance v2, Lׅ/hr1;

    .line 129
    .line 130
    move-object v5, p1

    .line 131
    move-object v7, p2

    .line 132
    invoke-direct/range {v2 .. v7}, Lׅ/hr1;-><init>(Lׅ/ni;ILandroid/preference/Preference;Lׅ/nr1;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    const/4 p1, 0x1

    .line 136
    if-eqz v0, :cond_3

    .line 137
    .line 138
    if-ne v4, p1, :cond_3

    .line 139
    .line 140
    const p1, 0x7f080465

    .line 141
    .line 142
    .line 143
    const p2, 0x7f0801da

    .line 144
    .line 145
    .line 146
    invoke-virtual {v6, p1, p2, v2}, Lׅ/nr1;->i0(IILkotlin/jvm/functions/Function0;)V

    .line 147
    .line 148
    .line 149
    const/4 p1, 0x0

    .line 150
    goto :goto_3

    .line 151
    :cond_3
    invoke-virtual {v2}, Lׅ/hr1;->invoke()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    :goto_3
    return p1

    .line 155
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
