.class public abstract Lcom/apple/android/music/common/a;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/a$c;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public a:Lcom/apple/android/music/model/BaseContentItem;

.field public b:Landroidx/databinding/ViewDataBinding;

.field public c:I

.field public d:Lcom/apple/android/music/common/a$c;

.field public e:Lq8/w0;

.field public f:Z

.field public final g:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lt8/e;",
            ">;"
        }
    .end annotation
.end field

.field public h:LAh/a;

.field public j:LNj/J0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p2, 0x64

    .line 4
    iput p2, p0, Lcom/apple/android/music/common/a;->c:I

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/common/a;->f:Z

    .line 6
    instance-of p3, p1, Lcom/apple/android/music/common/activity/BaseActivity;

    if-eqz p3, :cond_0

    .line 7
    new-instance p3, Ljava/lang/ref/WeakReference;

    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    iget-object p1, p1, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 9
    invoke-direct {p3, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p3, p0, Lcom/apple/android/music/common/a;->g:Ljava/lang/ref/WeakReference;

    .line 10
    :cond_0
    invoke-virtual {p0, p2}, Landroid/view/View;->setFocusable(Z)V

    return-void
.end method

.method public static a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/apple/android/music/common/a;->setBindingComponent(Lq8/w0;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/a;->setCollectionItemView(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p3}, Lcom/apple/android/music/common/a;->setController(Lcom/apple/android/music/common/R0;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p4}, Lcom/apple/android/music/common/a;->setIsEditMode(Z)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, p5}, Lcom/apple/android/music/common/a;->setAddMusicToPlaylistMode(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p6}, Lcom/apple/android/music/common/a;->setIsItemSelected(Z)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p7}, Lcom/apple/android/music/common/a;->setPosition(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p8}, Lcom/apple/android/music/common/a;->setIsShowOffYourPlaylistMode(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p9}, Lcom/apple/android/music/common/a;->setSwipingActionSupported(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p10}, Lcom/apple/android/music/common/a;->setAvailable(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private getLibraryStateObserver()Lzh/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/k<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/common/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/a$b;-><init>(Lcom/apple/android/music/common/a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private setActionEnabled(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v0, 0xca

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private setAddMusicToPlaylistMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xd

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private setBindingComponent(Lq8/w0;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/a;->e:Lq8/w0;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/common/a;->e:Lq8/w0;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->getBindingLayoutId()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-static {v0, v1, p0, v2, p1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private setCollectionItemView(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->getBindingLayoutId()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-static {v0, v1, p0, v3, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 25
    .line 26
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/model/ItemWrapper;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, Lcom/apple/android/music/model/ItemWrapper;

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    instance-of v1, v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    instance-of v1, v0, Lcom/apple/android/music/model/PageModule;

    .line 55
    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 59
    .line 60
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v2, "itemWrapper.getSourceItem() instance of PageModule "

    .line 63
    .line 64
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v2, " / "

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v1, "a"

    .line 91
    .line 92
    invoke-static {v1, p1}, LR6/b;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-lez p1, :cond_3

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const/4 v0, 0x0

    .line 116
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 121
    .line 122
    iput-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    instance-of v0, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 126
    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 130
    .line 131
    iput-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 132
    .line 133
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 134
    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    const/4 v0, 0x6

    .line 142
    const/16 v1, 0x106

    .line 143
    .line 144
    if-ne p1, v0, :cond_4

    .line 145
    .line 146
    iget-object p1, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 147
    .line 148
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 155
    .line 156
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_5

    .line 161
    .line 162
    iget-object p1, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 163
    .line 164
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    :cond_5
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 170
    .line 171
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->h(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 175
    .line 176
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 177
    .line 178
    .line 179
    :cond_6
    return-void
.end method

.method private setController(Lcom/apple/android/music/common/R0;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    const/16 v0, 0x5f

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private setIsEditMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xdb

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private setPosition(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x150

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private setProgress(F)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x157

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final b(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->f()Lt8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/a;->g:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lt8/e;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 27
    .line 28
    .line 29
    move-result-wide v4

    .line 30
    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v2, v4}, Lt8/e;->c(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1, v3}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lt8/e;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 59
    .line 60
    .line 61
    move-result-wide v4

    .line 62
    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    const-string v5, "id"

    .line 70
    .line 71
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v2, v2, Lt8/e;->a:Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lt8/d;

    .line 81
    .line 82
    if-eqz v2, :cond_3

    .line 83
    .line 84
    sget-object v4, Lt8/d;->ERROR:Lt8/d;

    .line 85
    .line 86
    if-eq v2, v4, :cond_2

    .line 87
    .line 88
    sget-object v4, Lt8/d;->CANCEL:Lt8/d;

    .line 89
    .line 90
    if-ne v2, v4, :cond_3

    .line 91
    .line 92
    :cond_2
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 96
    .line 97
    .line 98
    :cond_3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-eqz v2, :cond_4

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Lt8/e;

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 111
    .line 112
    .line 113
    move-result-wide v4

    .line 114
    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v0, v2}, Lt8/e;->b(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    invoke-virtual {p1, v3}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 125
    .line 126
    .line 127
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_6

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_5

    .line 138
    .line 139
    const/4 v0, 0x3

    .line 140
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_5
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_8

    .line 153
    .line 154
    const/4 v0, 0x2

    .line 155
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 159
    .line 160
    .line 161
    move-result-wide v2

    .line 162
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->g(Ljava/lang/String;)F

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    const/4 v2, 0x0

    .line 171
    cmpl-float v2, v0, v2

    .line 172
    .line 173
    if-lez v2, :cond_7

    .line 174
    .line 175
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 176
    .line 177
    .line 178
    :cond_7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    .line 179
    .line 180
    .line 181
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/a;->setProgress(F)V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_9

    .line 190
    .line 191
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_9
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 196
    .line 197
    .line 198
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_a

    .line 203
    .line 204
    const/4 p1, 0x4

    .line 205
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 206
    .line 207
    .line 208
    :cond_a
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(LE9/b;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v0, v0, v2

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-wide v0, p1, LE9/b;->b:J

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    cmp-long p0, v0, p0

    .line 24
    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final g(LE9/b;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-wide v1, p1, LE9/b;->b:J

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v3, v1, v3

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    cmp-long v0, v1, v3

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    :cond_1
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public getBinding()Landroidx/databinding/ViewDataBinding;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getBindingLayoutId()I
.end method

.method public getProgressListener()Lt8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->d:Lcom/apple/android/music/common/a$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/a$c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/a$c;-><init>(Lcom/apple/android/music/common/a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/a;->d:Lcom/apple/android/music/common/a$c;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/a;->d:Lcom/apple/android/music/common/a$c;

    .line 13
    .line 14
    return-object p0
.end method

.method public final h(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/a;->setProgress(F)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 5
    .line 6
    sget-object v0, LUj/q;->a:LOj/e;

    .line 7
    .line 8
    const-string v1, "dispatcher"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/apple/android/music/common/a$a;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/a$a;-><init>(Lcom/apple/android/music/common/a;)V

    .line 20
    .line 21
    .line 22
    sget-object v2, LP9/f;->a:LP9/f;

    .line 23
    .line 24
    new-instance v2, LP9/h;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v2, v1, v3}, LP9/h;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    invoke-static {v0, v3, v3, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/common/a;->j:LNj/J0;

    .line 36
    .line 37
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/a;->j:LNj/J0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/a;->j:LNj/J0;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V
    .locals 0

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V
    .locals 1

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    const/high16 v0, -0x40800000    # -1.0f

    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    const/4 p1, 0x3

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V
    .locals 0

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x2

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    :cond_0
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 5

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    .line 12
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->getProgressListener()Lt8/c;

    move-result-object v0

    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    sget-object v1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 13
    const-string v1, "item"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long p0, v1, v3

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-interface {p1, p0, v0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_3

    .line 5
    .line 6
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0, p0, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setEnableButton(Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/a;->h:LAh/a;

    .line 48
    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    new-instance p1, LAh/a;

    .line 52
    .line 53
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/common/a;->h:LAh/a;

    .line 57
    .line 58
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/a;->h:LAh/a;

    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    invoke-direct {p0}, Lcom/apple/android/music/common/a;->getLibraryStateObserver()Lzh/k;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, v1}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, LJ3/A;

    .line 70
    .line 71
    const/4 v2, 0x3

    .line 72
    invoke-direct {v1, v2}, LJ3/A;-><init>(I)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 76
    .line 77
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p1, v0}, LAh/a;->c(LAh/b;)Z

    .line 89
    .line 90
    .line 91
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->getProgressListener()Lt8/c;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/a;->d:Lcom/apple/android/music/common/a$c;

    .line 100
    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 104
    .line 105
    .line 106
    :cond_4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/common/a;->h:LAh/a;

    .line 124
    .line 125
    if-eqz p0, :cond_6

    .line 126
    .line 127
    invoke-virtual {p0}, LAh/a;->d()V

    .line 128
    .line 129
    .line 130
    :cond_6
    return-void
.end method

.method public setAvailable(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xce

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setDownloading(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setEnableButton(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/a;->f:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->e()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->c()V

    .line 13
    .line 14
    .line 15
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/a;->f:Z

    .line 16
    .line 17
    return-void
.end method

.method public setIsItemSelected(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xe9

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setIsShowOffYourPlaylistMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xfe

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setLoading(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x157

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setState(I)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/a;->c:I

    .line 2
    .line 3
    const/16 v1, 0x5c

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/a;->setActionEnabled(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    invoke-virtual {p1, v1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iput p1, p0, Lcom/apple/android/music/common/a;->c:I

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    const/4 v2, 0x0

    .line 22
    if-eq p1, v0, :cond_4

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    if-eq p1, v3, :cond_3

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    if-eq p1, v3, :cond_2

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    if-eq p1, v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setLoading(Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 41
    .line 42
    .line 43
    :goto_0
    move v2, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/a;->setLoading(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/a;->setDownloading(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setDownloading(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->getProgressListener()Lt8/c;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/a;->setLoading(Z)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/a;->setDownloading(Z)V

    .line 73
    .line 74
    .line 75
    :goto_1
    iget p1, p0, Lcom/apple/android/music/common/a;->c:I

    .line 76
    .line 77
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/a;->setActionEnabled(I)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 81
    .line 82
    iget-object v3, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 83
    .line 84
    invoke-virtual {p1, v1, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    instance-of p1, p0, Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 88
    .line 89
    const/16 v1, 0x106

    .line 90
    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 94
    .line 95
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {p1, v1, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 105
    .line 106
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, v1, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public setSwipingActionSupported(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x101

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
