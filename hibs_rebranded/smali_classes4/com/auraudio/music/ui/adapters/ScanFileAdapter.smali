.class public Lcom/auraudio/music/ui/adapters/ScanFileAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;,
        Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;
    }
.end annotation


# static fields
.field private static final String:Z = false


# instance fields
.field private context:Landroid/content/Context;

.field private currentChecked:I

.field public filelist:[Ljava/io/File;

.field public ischekck:Z

.field public list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->context:Landroid/content/Context;

    .line 17
    .line 18
    invoke-interface {v0, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "PATHS"

    .line 26
    .line 27
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArraySharedPreference(Ljava/lang/String;Landroid/content/Context;)[Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    array-length v0, p1

    .line 32
    :goto_0
    if-ge v1, v0, :cond_1

    .line 33
    .line 34
    aget-object v2, p1, v1

    .line 35
    .line 36
    const-string v3, ""

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    const-string v3, "scanf_null"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_0

    .line 51
    .line 52
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$008(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$010(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 6
    .line 7
    return v0
.end method


# virtual methods
.method public currentfilelist()[Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    array-length v0, v0

    .line 8
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 6

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 11
    .line 12
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->context:Landroid/content/Context;

    .line 16
    .line 17
    const v0, 0x7f0d01b5

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {p2, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const v0, 0x7f0a0427

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/TextView;

    .line 33
    .line 34
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->tv:Landroid/widget/TextView;

    .line 35
    .line 36
    const v0, 0x7f0a0326

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/CheckBox;

    .line 44
    .line 45
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 46
    .line 47
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->tv:Landroid/widget/TextView;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 53
    .line 54
    aget-object v1, v1, p1

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 64
    .line 65
    const v1, 0x7f0804c4

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setButtonDrawable(I)V

    .line 69
    .line 70
    .line 71
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 72
    .line 73
    const/4 v1, 0x1

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-lez v0, :cond_4

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_4

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Ljava/lang/String;

    .line 110
    .line 111
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 112
    .line 113
    aget-object v4, v4, p1

    .line 114
    .line 115
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_3

    .line 124
    .line 125
    const/4 v2, 0x1

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    new-instance v5, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v4, "/"

    .line 136
    .line 137
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_2

    .line 149
    .line 150
    iget-object v3, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 151
    .line 152
    const v4, 0x7f0801c8

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3, v4}, Landroid/widget/CompoundButton;->setButtonDrawable(I)V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_4
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 160
    .line 161
    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 162
    .line 163
    .line 164
    :goto_2
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 165
    .line 166
    new-instance v1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;

    .line 167
    .line 168
    invoke-direct {v1, p0, p1, p3}, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;-><init>(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;ILcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 172
    .line 173
    .line 174
    return-object p2
.end method

.method public saveSelectFilePath()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    new-array v0, v0, [Ljava/lang/String;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    const/4 v1, 0x0

    .line 20
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v1, v2, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/String;

    .line 35
    .line 36
    aput-object v2, v0, v1

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const-string v1, "PATHS"

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v2, "scanf_null"

    .line 50
    .line 51
    filled-new-array {v2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->context:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->context:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v2, v1, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    :goto_2
    return-void
.end method

.method public saveSynchronizationSelectFilePath()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    new-array v0, v0, [Ljava/lang/String;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    const/4 v1, 0x0

    .line 20
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v1, v2, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/String;

    .line 35
    .line 36
    aput-object v2, v0, v1

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const-string v1, "Synchronization_PATHS"

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v2, ""

    .line 50
    .line 51
    filled-new-array {v2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->context:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->context:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v2, v1, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    :goto_2
    return-void
.end method

.method public setData([Ljava/io/File;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 13
    .line 14
    array-length v1, p1

    .line 15
    if-lez v1, :cond_3

    .line 16
    .line 17
    aget-object v0, p1, v0

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v4, 0x1

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    iput-boolean v4, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 49
    .line 50
    :cond_2
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 57
    .line 58
    add-int/2addr v2, v4

    .line 59
    iput v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 63
    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    array-length p1, p1

    .line 67
    iput p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->currentChecked:I

    .line 68
    .line 69
    :cond_4
    return-void
.end method
