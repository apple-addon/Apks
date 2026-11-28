.class public final synthetic Lׅ/op1;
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
    iput p4, p0, Lׅ/op1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/op1;->B:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/op1;->А:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/op1;->A:Ljava/io/Serializable;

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
    .locals 12

    .line 1
    iget v0, p0, Lׅ/op1;->В:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lׅ/op1;->A:Ljava/io/Serializable;

    .line 6
    .line 7
    iget-object v4, p0, Lׅ/op1;->А:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v5, p0, Lׅ/op1;->B:Ljava/lang/Object;

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v5, Lׅ/ks1;

    .line 15
    .line 16
    check-cast v4, Landroid/content/pm/PackageManager;

    .line 17
    .line 18
    check-cast v3, Lׅ/bx;

    .line 19
    .line 20
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string p2, "SettingsHelperUiIcon"

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    :try_start_0
    new-instance v0, Landroid/content/ComponentName;

    .line 36
    .line 37
    iget-object v6, v5, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 38
    .line 39
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-direct {v0, v6, p1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v0, v1, v1}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    invoke-static {p2, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :goto_0
    const/4 v6, 0x0

    .line 55
    :goto_1
    iget v0, v3, Lׅ/bx;->A:I

    .line 56
    .line 57
    if-ge v6, v0, :cond_1

    .line 58
    .line 59
    iget-object v0, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, [Landroid/content/ComponentName;

    .line 62
    .line 63
    aget-object v0, v0, v6

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {p1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-nez v7, :cond_0

    .line 74
    .line 75
    const/4 v7, 0x2

    .line 76
    :try_start_1
    invoke-virtual {v4, v0, v7, v1}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    invoke-static {p2, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 82
    .line 83
    .line 84
    :cond_0
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    iget-object p1, v5, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 88
    .line 89
    const p2, 0x7f08021e

    .line 90
    .line 91
    .line 92
    invoke-static {p1, p2, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 97
    .line 98
    .line 99
    :cond_2
    return v1

    .line 100
    :pswitch_0
    check-cast v5, Lׅ/xp1;

    .line 101
    .line 102
    move-object v10, v4

    .line 103
    check-cast v10, Lׅ/zp1;

    .line 104
    .line 105
    move-object v7, v3

    .line 106
    check-cast v7, Lׅ/ni;

    .line 107
    .line 108
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 109
    .line 110
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    move-object v0, p2

    .line 114
    check-cast v0, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    new-instance v6, Lׅ/up1;

    .line 121
    .line 122
    move-object v9, p1

    .line 123
    move-object v11, p2

    .line 124
    invoke-direct/range {v6 .. v11}, Lׅ/up1;-><init>(Lׅ/ni;ILandroid/preference/Preference;Lׅ/zp1;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    if-eqz v5, :cond_3

    .line 128
    .line 129
    if-ne v8, v1, :cond_3

    .line 130
    .line 131
    const p1, 0x7f0804ef

    .line 132
    .line 133
    .line 134
    const p2, 0x7f080246

    .line 135
    .line 136
    .line 137
    invoke-virtual {v10, p1, p2, v6}, Lׅ/zp1;->q0(IILkotlin/jvm/functions/Function0;)V

    .line 138
    .line 139
    .line 140
    const/4 v1, 0x0

    .line 141
    goto :goto_3

    .line 142
    :cond_3
    invoke-virtual {v6}, Lׅ/up1;->invoke()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    :goto_3
    return v1

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
