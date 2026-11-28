.class public final Lׅ/oc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/c81;
.implements Lׅ/ed1;


# static fields
.field public static final A:Lׅ/oc0;

.field public static final B:Lׅ/oc0;

.field public static final H:Lׅ/oc0;

.field public static final K:Lׅ/oc0;

.field public static final X:Lׅ/oc0;

.field public static final x:Lׅ/oc0;

.field public static final y:Lׅ/oc0;

.field public static Р:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/oc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/oc0;->B:Lׅ/oc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/oc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/oc0;->A:Lׅ/oc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/oc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/oc0;->X:Lׅ/oc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/oc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/oc0;->x:Lׅ/oc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/oc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/oc0;->y:Lׅ/oc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/oc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/oc0;->K:Lׅ/oc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/oc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/oc0;->H:Lׅ/oc0;

    .line 49
    .line 50
    return-void
.end method

.method public static K(FFFF)Landroid/graphics/Path;
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static final x(Lׅ/lw1;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "name"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "uri"

    .line 12
    .line 13
    invoke-virtual {v0, v1, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Lׅ/m02;

    .line 17
    .line 18
    invoke-direct {p2, v0}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p1, p2}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static final y(Landroid/content/Context;Landroid/content/ComponentName;Landroid/content/Intent;)Landroid/content/Intent;
    .locals 13

    .line 1
    sget-object v0, Lcom/auris/audioplayer/player/auraudioAPIReceiver;->X:Landroid/content/ComponentName;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p2, v1}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lׅ/mc;

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    invoke-direct {v2, v3}, Lׅ/mc;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lׅ/mc;

    .line 22
    .line 23
    const/4 v5, 0x3

    .line 24
    invoke-direct {v4, v5}, Lׅ/mc;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance v6, Lׅ/mc;

    .line 28
    .line 29
    invoke-direct {v6, v3}, Lׅ/mc;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v7, Lׅ/mc;

    .line 33
    .line 34
    invoke-direct {v7, v3}, Lׅ/mc;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance v8, Lׅ/mc;

    .line 38
    .line 39
    invoke-direct {v8, v3}, Lׅ/mc;-><init>(I)V

    .line 40
    .line 41
    .line 42
    new-instance v9, Lׅ/mc;

    .line 43
    .line 44
    const/4 v10, 0x4

    .line 45
    invoke-direct {v9, v10}, Lׅ/mc;-><init>(I)V

    .line 46
    .line 47
    .line 48
    new-instance v10, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v11, Lׅ/mc;

    .line 54
    .line 55
    invoke-direct {v11, v5}, Lׅ/mc;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    new-instance v5, Lׅ/tg0;

    .line 62
    .line 63
    const/4 v12, 0x0

    .line 64
    invoke-direct {v5, v1, v12}, Lׅ/tg0;-><init>(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v9, v5}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    new-instance v9, Lׅ/tg0;

    .line 72
    .line 73
    invoke-direct {v9, v1, v3}, Lׅ/tg0;-><init>(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v8, v9}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    instance-of v3, p0, Landroid/app/Application;

    .line 81
    .line 82
    if-nez v3, :cond_0

    .line 83
    .line 84
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    :cond_0
    const-string v3, "RestLibrary"

    .line 89
    .line 90
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Lׅ/mg1;

    .line 95
    .line 96
    if-eqz p0, :cond_1

    .line 97
    .line 98
    iget-object p0, p0, Lׅ/mg1;->В:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    new-instance v3, Lׅ/tg0;

    .line 104
    .line 105
    const/4 v8, 0x1

    .line 106
    invoke-direct {v3, p0, v8}, Lׅ/tg0;-><init>(Ljava/lang/String;I)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v4, v3}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    new-instance v3, Lׅ/mc;

    .line 114
    .line 115
    const/4 v4, 0x6

    .line 116
    invoke-direct {v3, v4}, Lׅ/mc;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v6, v3}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    new-instance v6, Lׅ/mc;

    .line 124
    .line 125
    invoke-direct {v6, v4}, Lׅ/mc;-><init>(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v2, v6}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    new-instance v6, Lׅ/mc;

    .line 133
    .line 134
    const/4 v9, 0x7

    .line 135
    invoke-direct {v6, v9}, Lׅ/mc;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-interface {p0, v6}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    new-instance v6, Lׅ/mc;

    .line 143
    .line 144
    invoke-direct {v6, v4}, Lׅ/mc;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v7, v6}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    new-instance v6, Lׅ/ug0;

    .line 152
    .line 153
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    const/4 v7, -0x1

    .line 157
    iput v7, v6, Lׅ/ug0;->В:I

    .line 158
    .line 159
    iput-object v2, v6, Lׅ/ug0;->B:Lׅ/f81;

    .line 160
    .line 161
    iput-object p0, v6, Lׅ/ug0;->А:Lׅ/f81;

    .line 162
    .line 163
    iput-object v3, v6, Lׅ/ug0;->A:Lׅ/f81;

    .line 164
    .line 165
    iput-object v4, v6, Lׅ/ug0;->х:Lׅ/f81;

    .line 166
    .line 167
    iput-object v1, v6, Lׅ/ug0;->Х:Lׅ/f81;

    .line 168
    .line 169
    iput-object v5, v6, Lׅ/ug0;->X:Lׅ/f81;

    .line 170
    .line 171
    iput-object v10, v6, Lׅ/ug0;->x:Ljava/util/HashMap;

    .line 172
    .line 173
    iput-boolean v8, v6, Lׅ/ug0;->y:Z

    .line 174
    .line 175
    iput-object v11, v6, Lׅ/ug0;->у:Lׅ/mc;

    .line 176
    .line 177
    iput-boolean v8, v6, Lׅ/ug0;->К:Z

    .line 178
    .line 179
    iput-boolean v8, v6, Lׅ/ug0;->K:Z

    .line 180
    .line 181
    invoke-virtual {v6, p2}, Lׅ/ug0;->В(Landroid/content/Intent;)Landroid/content/Intent;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-virtual {p0, v0}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 189
    .line 190
    .line 191
    return-object p0

    .line 192
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 193
    .line 194
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 195
    .line 196
    .line 197
    throw p0
.end method

.method public static К(Landroid/content/Context;)Landroid/content/ComponentName;
    .locals 2

    .line 1
    sget-object v0, Lcom/auris/audioplayer/player/auraudioAPIReceiver;->X:Landroid/content/ComponentName;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/ComponentName;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-class v1, Lcom/auris/audioplayer/player/auraudioAPIReceiver;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/auris/audioplayer/player/auraudioAPIReceiver;->X:Landroid/content/ComponentName;

    .line 21
    .line 22
    :cond_0
    return-object v0
.end method

.method public static final у(Lcom/auris/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auris/widget/player/EqPresetPopupListLayout;->X0:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-ne p3, p6, :cond_1

    .line 5
    .line 6
    if-nez p5, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, p5}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    :goto_0
    if-eqz p4, :cond_2

    .line 17
    .line 18
    aget p3, p4, p3

    .line 19
    .line 20
    if-eqz p3, :cond_2

    .line 21
    .line 22
    const-string p1, "..."

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/4 p2, 0x0

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    invoke-virtual {p0, p2}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/16 p1, 0x8

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public A(Landroid/view/MotionEvent;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public B()V
    .locals 0

    .line 1
    return-void
.end method

.method public X()V
    .locals 0

    .line 1
    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lׅ/ew2;

    .line 2
    .line 3
    check-cast p2, Lׅ/xz1;

    .line 4
    .line 5
    sget-object v0, Lׅ/ui2;->h:Lׅ/sn0;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v1, v2, v3}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lׅ/df2;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->у(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, v0}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v3, v1}, Lׅ/vc2;->h0(ILandroid/os/Parcel;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-virtual {p2, p1}, Lׅ/xz1;->B(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public А(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public В(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic Х(Lׅ/o22;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    return-void
.end method

.method public х(Landroid/view/MotionEvent;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method
