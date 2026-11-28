.class public final synthetic Lׅ/fp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/zp1;

.field public final synthetic K:Lׅ/x10;

.field public final synthetic X:Z

.field public final synthetic x:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic y:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public synthetic constructor <init>(Lׅ/zp1;IZLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/x10;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/fp1;->B:Lׅ/zp1;

    .line 5
    .line 6
    iput p2, p0, Lׅ/fp1;->A:I

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/fp1;->X:Z

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/fp1;->x:Lkotlin/jvm/internal/Ref$IntRef;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/fp1;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 13
    .line 14
    iput-object p6, p0, Lׅ/fp1;->K:Lׅ/x10;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lׅ/fp1;->B:Lׅ/zp1;

    .line 14
    .line 15
    iget-object v3, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 16
    .line 17
    iget-boolean v4, p0, Lׅ/fp1;->X:Z

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    const/4 v4, -0x3

    .line 22
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    const v4, 0x7f0801b9

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    const/4 v4, -0x1

    .line 40
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    const v5, 0x7f080571

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    :goto_0
    const/16 v7, 0x1f

    .line 60
    .line 61
    if-ge v6, v7, :cond_2

    .line 62
    .line 63
    const/4 v7, 0x1

    .line 64
    shl-int/2addr v7, v6

    .line 65
    iget v8, p0, Lׅ/fp1;->A:I

    .line 66
    .line 67
    and-int/2addr v7, v8

    .line 68
    if-eqz v7, :cond_1

    .line 69
    .line 70
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    invoke-static {v3, v6}, Lׅ/vp0;->r(Landroid/content/Context;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    iget-object v3, p0, Lׅ/fp1;->x:Lkotlin/jvm/internal/Ref$IntRef;

    .line 88
    .line 89
    iget v6, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 90
    .line 91
    if-nez v6, :cond_3

    .line 92
    .line 93
    iput v4, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 94
    .line 95
    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    new-array v4, v4, [I

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    const/4 v7, 0x0

    .line 106
    :goto_1
    if-ge v7, v6, :cond_5

    .line 107
    .line 108
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    check-cast v8, Ljava/lang/Number;

    .line 116
    .line 117
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    aput v8, v4, v7

    .line 122
    .line 123
    iget v9, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 124
    .line 125
    if-ne v8, v9, :cond_4

    .line 126
    .line 127
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    iget-object v9, p0, Lׅ/fp1;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 132
    .line 133
    iput-object v8, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 134
    .line 135
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    invoke-virtual {p1, v4}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 139
    .line 140
    .line 141
    new-array v0, v5, [Ljava/lang/CharSequence;

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, [Ljava/lang/CharSequence;

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    iget v0, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 153
    .line 154
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValue(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, v5}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 162
    .line 163
    .line 164
    new-instance v0, Lׅ/pp1;

    .line 165
    .line 166
    const/4 v1, 0x2

    .line 167
    iget-object v3, p0, Lׅ/fp1;->K:Lׅ/x10;

    .line 168
    .line 169
    invoke-direct {v0, v1, v3, v2}, Lׅ/pp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 173
    .line 174
    .line 175
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p1
.end method
