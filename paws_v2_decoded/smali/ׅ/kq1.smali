.class public final synthetic Lׅ/kq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/lo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/kq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/kq1;->B:Lׅ/lo1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/kq1;->В:I

    .line 4
    .line 5
    const v2, 0x7f080001

    .line 6
    .line 7
    .line 8
    const v3, 0x7f08021e

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    const/4 v5, 0x0

    .line 13
    packed-switch v1, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance v1, Lׅ/mq1;

    .line 17
    .line 18
    iget-object v2, v0, Lׅ/kq1;->B:Lׅ/lo1;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-direct {v1, v2, v3}, Lׅ/mq1;-><init>(Lׅ/lo1;I)V

    .line 22
    .line 23
    .line 24
    new-instance v6, Lׅ/mq1;

    .line 25
    .line 26
    invoke-direct {v6, v2, v4}, Lׅ/mq1;-><init>(Lׅ/lo1;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v1, v6, v5}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 30
    .line 31
    .line 32
    return v3

    .line 33
    :pswitch_0
    iget-object v7, v0, Lׅ/kq1;->B:Lׅ/lo1;

    .line 34
    .line 35
    iget-object v1, v7, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 36
    .line 37
    const v4, 0x7f0806c5

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    const v4, 0x7f0807b7

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    new-instance v12, Lׅ/jq1;

    .line 60
    .line 61
    invoke-direct {v12, v7, v5}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual/range {v7 .. v12}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    return v5

    .line 68
    :pswitch_1
    iget-object v13, v0, Lׅ/kq1;->B:Lׅ/lo1;

    .line 69
    .line 70
    iget-object v1, v13, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 71
    .line 72
    const v6, 0x7f0806c3

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v14

    .line 79
    const v6, 0x7f0807b5

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v15

    .line 86
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v16

    .line 90
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v17

    .line 94
    new-instance v2, Lׅ/eo1;

    .line 95
    .line 96
    invoke-direct {v2, v1, v4}, Lׅ/eo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 97
    .line 98
    .line 99
    move-object/from16 v18, v2

    .line 100
    .line 101
    invoke-virtual/range {v13 .. v18}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 102
    .line 103
    .line 104
    return v5

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
