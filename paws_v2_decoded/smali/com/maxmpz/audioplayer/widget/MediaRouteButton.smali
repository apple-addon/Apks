.class public Lcom/maxmpz/audioplayer/widget/MediaRouteButton;
.super Lcom/maxmpz/widget/base/FastButton;
.source "_"

# interfaces
.implements Lׅ/tx;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final N0:[I

.field public static final O0:[I

.field public static final P0:Landroid/util/SparseArray;

.field public static Q0:Z


# instance fields
.field public A0:Lׅ/nr0;

.field public B0:Z

.field public C0:Lׅ/zq0;

.field public D0:Landroid/graphics/drawable/Drawable;

.field public E0:Z

.field public F0:Z

.field public G0:Ljava/lang/String;

.field public H0:Lcom/maxmpz/widget/MsgBus;

.field public I0:Z

.field public final J0:Lׅ/wq0;

.field public final K0:Lׅ/wq0;

.field public L0:Z

.field public M0:I

.field public z0:Lׅ/ur0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const v0, 0x10100a0

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->N0:[I

    .line 9
    .line 10
    const v0, 0x101009f

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->O0:[I

    .line 18
    .line 19
    new-instance v0, Landroid/util/SparseArray;

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->P0:Landroid/util/SparseArray;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    sget-object p1, Lׅ/nr0;->А:Lׅ/nr0;

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 5
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->H0:Lcom/maxmpz/widget/MsgBus;

    .line 6
    new-instance p1, Lׅ/wq0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lׅ/wq0;-><init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;I)V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->J0:Lׅ/wq0;

    .line 7
    new-instance p1, Lׅ/wq0;

    const/4 p3, 0x1

    invoke-direct {p1, p0, p3}, Lׅ/wq0;-><init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;I)V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->K0:Lׅ/wq0;

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result p1

    xor-int/lit8 p4, p1, 0x1

    iput-boolean p4, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->I0:Z

    if-nez p1, :cond_0

    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const p4, 0x7f0105b3

    .line 10
    invoke-static {p1, p4}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    move-result p1

    if-eqz p1, :cond_3

    .line 11
    sget-object p4, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->P0:Landroid/util/SparseArray;

    invoke-virtual {p4, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Landroid/graphics/drawable/Drawable$ConstantState;

    if-eqz p4, :cond_2

    .line 12
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 13
    iget-object p4, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->C0:Lׅ/zq0;

    if-eqz p4, :cond_1

    .line 14
    iput-boolean p3, p4, Lׅ/zq0;->А:Z

    .line 15
    :cond_1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->D0:Landroid/graphics/drawable/Drawable;

    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    if-eqz p1, :cond_3

    .line 17
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->c0(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    .line 18
    :cond_2
    new-instance p4, Lׅ/zq0;

    invoke-direct {p4, p0, p1}, Lׅ/zq0;-><init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;I)V

    iput-object p4, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->C0:Lׅ/zq0;

    .line 19
    sget-object p1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    new-instance p4, Lׅ/wq0;

    const/4 v0, 0x2

    invoke-direct {p4, p0, v0}, Lׅ/wq0;-><init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;I)V

    invoke-virtual {p1, p4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 20
    :cond_3
    :goto_0
    sget-boolean p1, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Q0:Z

    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->K0(ZZ)V

    .line 21
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->b0()V

    .line 22
    invoke-virtual {p0, p3}, Landroid/view/View;->setClickable(Z)V

    .line 23
    invoke-virtual {p0, p3}, Landroid/view/View;->setFocusable(Z)V

    return-void
.end method


# virtual methods
.method public final D0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/view/View;->setLongClickable(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Y()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->M0:I

    .line 2
    .line 3
    return v0
.end method

.method public final K0(ZZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 2
    .line 3
    .line 4
    sget-boolean p2, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Q0:Z

    .line 5
    .line 6
    or-int/2addr p1, p2

    .line 7
    sput-boolean p1, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Q0:Z

    .line 8
    .line 9
    return-void
.end method

.method public final V(Landroid/net/Uri;)Lׅ/yq0;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_4

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Ljava/lang/String;)Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 23
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x1

    .line 35
    if-ne v3, v5, :cond_0

    .line 36
    .line 37
    :try_start_1
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 49
    .line 50
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v2, "Single path segment is not a resource ID: "

    .line 53
    .line 54
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_0
    const/4 v6, 0x2

    .line 69
    if-ne v3, v6, :cond_2

    .line 70
    .line 71
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    check-cast v3, Ljava/lang/String;

    .line 76
    .line 77
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1, v3, v2, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    :goto_0
    if-eqz v0, :cond_1

    .line 88
    .line 89
    new-instance p1, Lׅ/yq0;

    .line 90
    .line 91
    invoke-direct {p1}, Lׅ/yq0;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object v1, p1, Lׅ/yq0;->А:Landroid/content/res/Resources;

    .line 95
    .line 96
    iput v0, p1, Lׅ/yq0;->B:I

    .line 97
    .line 98
    return-object p1

    .line 99
    :cond_1
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 100
    .line 101
    new-instance v1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v2, "No resource found for: "

    .line 104
    .line 105
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw v0

    .line 119
    :cond_2
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 120
    .line 121
    new-instance v1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v2, "More than two path segments: "

    .line 124
    .line 125
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v0

    .line 139
    :cond_3
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 140
    .line 141
    new-instance v1, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    const-string v2, "No path: "

    .line 144
    .line 145
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v0

    .line 159
    :catch_1
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 160
    .line 161
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v2, "No package found for authority: "

    .line 164
    .line 165
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw v0

    .line 179
    :cond_4
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 180
    .line 181
    new-instance v1, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    const-string v2, "No authority: "

    .line 184
    .line 185
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw v0
.end method

.method public final W()Lׅ/ur0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->z0:Lׅ/ur0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lׅ/pl2;->P:Lׅ/ur0;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lׅ/ur0;->A(Landroid/content/Context;)Lׅ/ur0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sput-object v1, Lׅ/pl2;->P:Lׅ/ur0;

    .line 22
    .line 23
    :cond_0
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->z0:Lׅ/ur0;

    .line 24
    .line 25
    new-instance v0, Lׅ/xr0;

    .line 26
    .line 27
    invoke-direct {v0}, Lׅ/xr0;-><init>()V

    .line 28
    .line 29
    .line 30
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/16 v2, 0x1e

    .line 33
    .line 34
    if-lt v1, v2, :cond_1

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-boolean v1, v0, Lׅ/xr0;->В:Z

    .line 38
    .line 39
    :cond_1
    new-instance v1, Lׅ/yr0;

    .line 40
    .line 41
    invoke-direct {v1, v0}, Lׅ/yr0;-><init>(Lׅ/xr0;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v1}, Lׅ/ur0;->x(Lׅ/yr0;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->z0:Lׅ/ur0;

    .line 48
    .line 49
    return-object v0
.end method

.method public final Y()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->I0:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->H0:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    const v2, 0x7f0d04b0

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/maxmpz/widget/MsgBus;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->H0:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->J0:Lׅ/wq0;

    .line 32
    .line 33
    const-wide/16 v1, 0x1f4

    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final Z()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->I0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_a

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->W()Lׅ/ur0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lׅ/ur0;->х()Lׅ/tr0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lׅ/tr0;->A()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lׅ/tr0;->x(Lׅ/nr0;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    :goto_0
    if-eqz v1, :cond_2

    .line 38
    .line 39
    iget v4, v0, Lׅ/tr0;->y:I

    .line 40
    .line 41
    if-ne v4, v3, :cond_2

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v4, 0x0

    .line 46
    :goto_1
    iget-object v5, v0, Lׅ/tr0;->A:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v5, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->G0:Ljava/lang/String;

    .line 49
    .line 50
    iget-boolean v5, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->E0:Z

    .line 51
    .line 52
    if-eq v5, v1, :cond_3

    .line 53
    .line 54
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->E0:Z

    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    const/4 v5, 0x0

    .line 59
    :goto_2
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->F0:Z

    .line 60
    .line 61
    if-eq v6, v4, :cond_4

    .line 62
    .line 63
    iput-boolean v4, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->F0:Z

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    :cond_4
    if-eqz v5, :cond_5

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->b0()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 72
    .line 73
    .line 74
    :cond_5
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 75
    .line 76
    if-eqz v6, :cond_8

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->W()Lׅ/ur0;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    iget-object v7, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {v7, v3}, Lׅ/ur0;->Х(Lׅ/nr0;I)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-nez v6, :cond_7

    .line 92
    .line 93
    sget-boolean v6, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Q0:Z

    .line 94
    .line 95
    if-eqz v6, :cond_6

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_6
    const/4 v3, 0x0

    .line 99
    :cond_7
    :goto_3
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->setEnabled(Z)V

    .line 100
    .line 101
    .line 102
    :cond_8
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->D0:Landroid/graphics/drawable/Drawable;

    .line 103
    .line 104
    if-eqz v3, :cond_a

    .line 105
    .line 106
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getCurrent()Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    instance-of v6, v3, Landroid/graphics/drawable/AnimationDrawable;

    .line 111
    .line 112
    if-eqz v6, :cond_a

    .line 113
    .line 114
    check-cast v3, Landroid/graphics/drawable/AnimationDrawable;

    .line 115
    .line 116
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 117
    .line 118
    if-eqz v6, :cond_a

    .line 119
    .line 120
    if-nez v5, :cond_9

    .line 121
    .line 122
    if-eqz v4, :cond_a

    .line 123
    .line 124
    :cond_9
    invoke-virtual {v3}, Landroid/graphics/drawable/AnimationDrawable;->isRunning()Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-nez v6, :cond_a

    .line 129
    .line 130
    invoke-virtual {v3}, Landroid/graphics/drawable/AnimationDrawable;->start()V

    .line 131
    .line 132
    .line 133
    :cond_a
    if-nez v4, :cond_10

    .line 134
    .line 135
    if-eqz v1, :cond_10

    .line 136
    .line 137
    if-eqz v5, :cond_10

    .line 138
    .line 139
    iget-object v0, v0, Lׅ/tr0;->Х:Landroid/net/Uri;

    .line 140
    .line 141
    if-eqz v0, :cond_10

    .line 142
    .line 143
    const-string v1, ""

    .line 144
    .line 145
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    const-string v4, "android.resource"

    .line 150
    .line 151
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    const/4 v5, 0x0

    .line 156
    const-string v6, "MediaRouteButton"

    .line 157
    .line 158
    const-string v7, "Unable to open content: "

    .line 159
    .line 160
    if-eqz v4, :cond_b

    .line 161
    .line 162
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->V(Landroid/net/Uri;)Lׅ/yq0;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    iget-object v3, v1, Lׅ/yq0;->А:Landroid/content/res/Resources;

    .line 167
    .line 168
    iget v1, v1, Lׅ/yq0;->B:I

    .line 169
    .line 170
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-virtual {v4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-virtual {v3, v1, v4}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 179
    .line 180
    .line 181
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    goto :goto_7

    .line 183
    :catch_0
    move-exception v1

    .line 184
    new-instance v3, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v6, v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 197
    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_b
    const-string v4, "content"

    .line 201
    .line 202
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-nez v4, :cond_d

    .line 207
    .line 208
    const-string v4, "file"

    .line 209
    .line 210
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_c

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_c
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0}, Landroid/graphics/drawable/Drawable;->createFromPath(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    goto :goto_7

    .line 226
    :cond_d
    :goto_4
    :try_start_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-virtual {v3, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 235
    .line 236
    .line 237
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 238
    :try_start_2
    invoke-static {v3, v5}, Landroid/graphics/drawable/Drawable;->createFromStream(Ljava/io/InputStream;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 239
    .line 240
    .line 241
    move-result-object v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 242
    if-eqz v3, :cond_e

    .line 243
    .line 244
    :goto_5
    :try_start_3
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 245
    .line 246
    .line 247
    goto :goto_7

    .line 248
    :catch_1
    move-exception v0

    .line 249
    invoke-static {v6, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 250
    .line 251
    .line 252
    goto :goto_7

    .line 253
    :catchall_0
    move-exception v0

    .line 254
    move-object v5, v3

    .line 255
    goto :goto_8

    .line 256
    :catch_2
    move-exception v4

    .line 257
    goto :goto_6

    .line 258
    :catchall_1
    move-exception v0

    .line 259
    goto :goto_8

    .line 260
    :catch_3
    move-exception v4

    .line 261
    move-object v3, v5

    .line 262
    :goto_6
    :try_start_4
    new-instance v8, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    invoke-direct {v8, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-static {v6, v0, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 275
    .line 276
    .line 277
    if-eqz v3, :cond_e

    .line 278
    .line 279
    goto :goto_5

    .line 280
    :cond_e
    :goto_7
    if-eqz v5, :cond_10

    .line 281
    .line 282
    invoke-virtual {p0, v5, v2}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 283
    .line 284
    .line 285
    goto :goto_a

    .line 286
    :goto_8
    if-eqz v5, :cond_f

    .line 287
    .line 288
    :try_start_5
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 289
    .line 290
    .line 291
    goto :goto_9

    .line 292
    :catch_4
    move-exception v2

    .line 293
    invoke-static {v6, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 294
    .line 295
    .line 296
    :cond_f
    :goto_9
    throw v0

    .line 297
    :cond_10
    :goto_a
    return-void
.end method

.method public final a0(Lׅ/nr0;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/nr0;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/nr0;->В()V

    .line 16
    .line 17
    .line 18
    iget-object p1, p1, Lׅ/nr0;->B:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 31
    .line 32
    sget-object v1, Lׅ/pl2;->р:Lׅ/wr0;

    .line 33
    .line 34
    sget-object v2, Lׅ/pl2;->P:Lׅ/ur0;

    .line 35
    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {v2}, Lׅ/ur0;->A(Landroid/content/Context;)Lׅ/ur0;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    sput-object v2, Lׅ/pl2;->P:Lׅ/ur0;

    .line 47
    .line 48
    :cond_0
    const/4 v3, 0x4

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    iget-object v4, v1, Lׅ/wr0;->B:Lׅ/nr0;

    .line 52
    .line 53
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_1

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Lׅ/ur0;->X(Lׅ/or0;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, v1, Lׅ/wr0;->B:Lׅ/nr0;

    .line 63
    .line 64
    invoke-virtual {v2, v0, v1, v3}, Lׅ/ur0;->В(Lׅ/nr0;Lׅ/or0;I)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    if-nez v1, :cond_3

    .line 69
    .line 70
    new-instance v1, Lׅ/wr0;

    .line 71
    .line 72
    invoke-direct {v1, p1, v0}, Lׅ/wr0;-><init>(Landroid/content/Context;Lׅ/nr0;)V

    .line 73
    .line 74
    .line 75
    sput-object v1, Lׅ/pl2;->р:Lׅ/wr0;

    .line 76
    .line 77
    invoke-virtual {v2, v0, v1, v3}, Lׅ/ur0;->В(Lׅ/nr0;Lׅ/or0;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 82
    .line 83
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Z()V

    .line 84
    .line 85
    .line 86
    :cond_4
    return-void
.end method

.method public final b0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->F0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f080183

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->G0:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v1, v0}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->E0:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->G0:Ljava/lang/String;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f080184

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final c0(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getCurrent()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    instance-of v0, p1, Landroid/graphics/drawable/AnimationDrawable;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p1, Landroid/graphics/drawable/AnimationDrawable;

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->F0:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/graphics/drawable/AnimationDrawable;->isRunning()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/graphics/drawable/AnimationDrawable;->start()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v0, v0, v1

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final k0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->M0:I

    .line 2
    .line 3
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Y()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d067c

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->K0:Lׅ/wq0;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    const-wide/16 p2, 0x64

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->F0:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->O0:[I

    .line 12
    .line 13
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->E0:Z

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    sget-object v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->N0:[I

    .line 22
    .line 23
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 24
    .line 25
    .line 26
    :cond_1
    return-object p1
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->H0:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-static {v0, p0}, Lcom/maxmpz/widget/MsgBusHelper;->А(Lcom/maxmpz/widget/MsgBus;Lcom/maxmpz/widget/MsgBusSubscriber;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->H0:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->K0:Lׅ/wq0;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->J0:Lׅ/wq0;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->C0:Lׅ/zq0;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    iput-boolean v1, v0, Lׅ/zq0;->А:Z

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->D0:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getCurrent()Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    instance-of v1, v0, Landroid/graphics/drawable/AnimationDrawable;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    check-cast v0, Landroid/graphics/drawable/AnimationDrawable;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimationDrawable;->stop()V

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->D0:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->c0(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final performClick()Z
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastButton;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->z0:Lׅ/ur0;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    if-nez v0, :cond_4

    .line 11
    .line 12
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 13
    .line 14
    if-nez v1, :cond_4

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->playSoundEffect(I)V

    .line 18
    .line 19
    .line 20
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->B0:Z

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->W()Lׅ/ur0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lׅ/ur0;->х()Lׅ/tr0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lׅ/tr0;->A()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const-wide/16 v2, 0x0

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lׅ/tr0;->x(Lׅ/nr0;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-class v4, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 60
    .line 61
    invoke-direct {v0, v1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 62
    .line 63
    .line 64
    new-instance v1, Lׅ/xq0;

    .line 65
    .line 66
    const/4 v4, 0x1

    .line 67
    invoke-direct {v1, p0, v0, v4}, Lׅ/xq0;-><init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;Landroid/content/Intent;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    :goto_0
    new-instance v0, Landroid/content/Intent;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-class v4, Lcom/maxmpz/audioplayer/dialogs/MediaRouteChooserActivity;

    .line 81
    .line 82
    invoke-direct {v0, v1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->A0:Lׅ/nr0;

    .line 86
    .line 87
    iget-object v1, v1, Lׅ/nr0;->В:Landroid/os/Bundle;

    .line 88
    .line 89
    const-string v4, "route_selector"

    .line 90
    .line 91
    invoke-virtual {v0, v4, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    new-instance v1, Lׅ/xq0;

    .line 95
    .line 96
    const/4 v4, 0x0

    .line 97
    invoke-direct {v1, p0, v0, v4}, Lׅ/xq0;-><init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;Landroid/content/Intent;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 101
    .line 102
    .line 103
    :goto_1
    const/4 v0, 0x1

    .line 104
    :cond_4
    :goto_2
    return v0
.end method

.method public final performLongClick()Z
    .locals 8

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastButton;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "settings/audio_output_device_opts?uniqName=com.maxmpz.audioplayer/output.cc&device=chromecast"

    .line 16
    .line 17
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Lcom/maxmpz/widget/app/В;->Х(Landroid/content/Context;Landroid/net/Uri;)Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f0d015c

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    const v4, 0x7f0d003e

    .line 39
    .line 40
    .line 41
    move-object v3, p0

    .line 42
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lׅ/p31;->А(Landroid/content/Context;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const/4 v1, 0x1

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 57
    .line 58
    .line 59
    :cond_0
    return v1

    .line 60
    :cond_1
    move-object v3, p0

    .line 61
    return v0
.end method

.method public final setEnabled(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    sget-boolean v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Q0:Z

    .line 5
    .line 6
    or-int/2addr p1, v0

    .line 7
    sput-boolean p1, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Q0:Z

    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/view/View;->setLongClickable(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
