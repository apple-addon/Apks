.class public Lcom/auraudio/music/Cayin/FileFloderActivity$e;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/FileFloderActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/FileFloderActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/FileFloderActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/Cayin/FileFloderActivity;->y3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d01cb

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_0
    const p3, 0x7f0a040f

    .line 22
    .line 23
    .line 24
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Landroid/widget/ImageView;

    .line 29
    .line 30
    const v0, 0x7f0a0974

    .line 31
    .line 32
    .line 33
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/TextView;

    .line 38
    .line 39
    const v1, 0x7f0a0976

    .line 40
    .line 41
    .line 42
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/widget/TextView;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 49
    .line 50
    invoke-static {v2}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/auraudio/music/tools/StorageModel;

    .line 59
    .line 60
    iget v3, v2, Lcom/auraudio/music/tools/StorageModel;->mCoverResourceId:I

    .line 61
    .line 62
    invoke-virtual {p3, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const v4, 0x7f0603e2

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, p3, v4}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 73
    .line 74
    .line 75
    iget-object p3, v2, Lcom/auraudio/music/tools/StorageModel;->mStorageName:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    iget-object p3, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 81
    .line 82
    invoke-static {p3}, Lcom/auraudio/music/Cayin/FileFloderActivity;->y3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    iget-wide v3, v2, Lcom/auraudio/music/tools/StorageModel;->mTotalSize:J

    .line 87
    .line 88
    invoke-static {p3, v3, v4}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/auraudio/music/Cayin/FileFloderActivity;->y3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-wide v2, v2, Lcom/auraudio/music/tools/StorageModel;->mFreeSize:J

    .line 99
    .line 100
    invoke-static {v0, v2, v3}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-nez p1, :cond_1

    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/Cayin/FileFloderActivity;->y3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const-string v2, "configSize"

    .line 113
    .line 114
    const/4 v3, 0x4

    .line 115
    invoke-virtual {p1, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const-string v2, "freeSize"

    .line 124
    .line 125
    invoke-interface {p1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 130
    .line 131
    .line 132
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$e;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    const v2, 0x7f130667

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const/4 v2, 0x2

    .line 146
    new-array v2, v2, [Ljava/lang/Object;

    .line 147
    .line 148
    const/4 v3, 0x0

    .line 149
    aput-object p3, v2, v3

    .line 150
    .line 151
    const/4 p3, 0x1

    .line 152
    aput-object v0, v2, p3

    .line 153
    .line 154
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    return-object p2
.end method
