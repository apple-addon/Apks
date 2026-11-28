.class public final Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\"\u0010\u0008\u001a\u00020\u00068\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u001a\u001a\u0004\u0008\u001f\u0010\u001c\"\u0004\u0008 \u0010\u001eR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "itemToShare",
        "shareOptionItem",
        "",
        "",
        "lyricsToShare",
        "shareLyricsUrl",
        "",
        "setShareItemDetails",
        "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;[Ljava/lang/String;Ljava/lang/String;)V",
        "LAh/b;",
        "subscribeToSharePlatformIntent",
        "()LAh/b;",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/mediaservices/utils/b;",
        "Landroid/content/Intent;",
        "intentObservable",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getIntentObservable",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "getItemToShare",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "setItemToShare",
        "(Lcom/apple/android/music/model/CollectionItemView;)V",
        "getShareOptionItem",
        "setShareOptionItem",
        "mLyricsToShare",
        "[Ljava/lang/String;",
        "mShareLyricsUrl",
        "Ljava/lang/String;",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ShareSheetViewModel"


# instance fields
.field private final intentObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/mediaservices/utils/b<",
            "Landroid/content/Intent;",
            ">;>;"
        }
    .end annotation
.end field

.field public itemToShare:Lcom/apple/android/music/model/CollectionItemView;

.field private mLyricsToShare:[Ljava/lang/String;

.field private mShareLyricsUrl:Ljava/lang/String;

.field public shareOptionItem:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->intentObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 15
    .line 16
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final getIntentObservable()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/mediaservices/utils/b<",
            "Landroid/content/Intent;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->intentObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemToShare()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->itemToShare:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "itemToShare"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getShareOptionItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->shareOptionItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "shareOptionItem"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final setItemToShare(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->itemToShare:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    return-void
.end method

.method public final setShareItemDetails(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;[Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "itemToShare"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "shareOptionItem"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->setItemToShare(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->setShareOptionItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->mLyricsToShare:[Ljava/lang/String;

    .line 18
    .line 19
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->mShareLyricsUrl:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public final setShareOptionItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->shareOptionItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    return-void
.end method

.method public final subscribeToSharePlatformIntent()LAh/b;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->mLyricsToShare:[Ljava/lang/String;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v2, :cond_6

    .line 8
    .line 9
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->mShareLyricsUrl:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v2, :cond_6

    .line 12
    .line 13
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getItemToShare()Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-object v5, v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->mShareLyricsUrl:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v6, v0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->mLyricsToShare:[Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getShareOptionItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    .line 36
    move-result-object v12

    .line 37
    sget v7, Lcom/apple/android/music/utils/f1;->a:I

    .line 38
    .line 39
    new-instance v13, Lcom/apple/android/music/common/views/m0;

    .line 40
    .line 41
    invoke-direct {v13, v2}, Lcom/apple/android/music/common/views/m0;-><init>(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    const-string v7, "itemToShare"

    .line 45
    .line 46
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v10, 0x0

    .line 51
    const-string v7, ""

    .line 52
    .line 53
    const/4 v8, 0x0

    .line 54
    const/16 v11, 0x3e

    .line 55
    .line 56
    invoke-static/range {v6 .. v11}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    array-length v8, v6

    .line 65
    const/4 v9, 0x3

    .line 66
    const/4 v10, 0x0

    .line 67
    if-gt v8, v9, :cond_0

    .line 68
    .line 69
    const/16 v8, 0x50

    .line 70
    .line 71
    if-gt v7, v8, :cond_0

    .line 72
    .line 73
    move v7, v1

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move v7, v10

    .line 76
    :goto_0
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    if-eqz v7, :cond_1

    .line 85
    .line 86
    const v9, 0x7f070595

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    const v9, 0x7f070596

    .line 91
    .line 92
    .line 93
    :goto_1
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    new-instance v9, Landroid/text/SpannableStringBuilder;

    .line 98
    .line 99
    invoke-direct {v9}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    new-instance v11, Lui/f;

    .line 103
    .line 104
    array-length v14, v6

    .line 105
    sub-int/2addr v14, v1

    .line 106
    invoke-direct {v11, v10, v14, v1}, Lui/d;-><init>(III)V

    .line 107
    .line 108
    .line 109
    iget v11, v11, Lui/d;->b:I

    .line 110
    .line 111
    if-ltz v11, :cond_3

    .line 112
    .line 113
    :goto_2
    aget-object v14, v6, v10

    .line 114
    .line 115
    invoke-virtual {v9, v14}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 116
    .line 117
    .line 118
    if-ge v10, v11, :cond_2

    .line 119
    .line 120
    new-instance v14, Landroid/text/style/AbsoluteSizeSpan;

    .line 121
    .line 122
    invoke-direct {v14, v8}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    .line 123
    .line 124
    .line 125
    const/16 v15, 0x21

    .line 126
    .line 127
    move/from16 v16, v1

    .line 128
    .line 129
    const-string v1, "\n \n"

    .line 130
    .line 131
    invoke-virtual {v9, v1, v14, v15}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;Ljava/lang/Object;I)Landroid/text/SpannableStringBuilder;

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_2
    move/from16 v16, v1

    .line 136
    .line 137
    :goto_3
    if-eq v10, v11, :cond_3

    .line 138
    .line 139
    add-int/lit8 v10, v10, 0x1

    .line 140
    .line 141
    move/from16 v1, v16

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_3
    invoke-static {v9}, Landroid/text/SpannableString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iget-object v6, v13, Lcom/apple/android/music/common/views/p0;->a:Landroidx/databinding/ViewDataBinding;

    .line 149
    .line 150
    instance-of v8, v6, Lq8/l7;

    .line 151
    .line 152
    if-eqz v8, :cond_4

    .line 153
    .line 154
    move-object v3, v6

    .line 155
    check-cast v3, Lq8/l7;

    .line 156
    .line 157
    :cond_4
    if-eqz v3, :cond_5

    .line 158
    .line 159
    invoke-virtual {v3, v1}, Lq8/l7;->o0(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3, v7}, Lq8/l7;->p0(Z)V

    .line 163
    .line 164
    .line 165
    :cond_5
    invoke-virtual {v13, v4}, Lcom/apple/android/music/common/views/p0;->setItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v13}, Lcom/apple/android/music/common/views/m0;->a()V

    .line 169
    .line 170
    .line 171
    invoke-static {v2, v13, v4, v12, v5}, Lcom/apple/android/music/utils/f1;->h(Landroid/content/Context;Lcom/apple/android/music/common/views/p0;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)LKh/u;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    goto :goto_4

    .line 176
    :cond_6
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 177
    .line 178
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getItemToShare()Lcom/apple/android/music/model/CollectionItemView;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getShareOptionItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    sget v5, Lcom/apple/android/music/utils/f1;->a:I

    .line 191
    .line 192
    new-instance v5, Lcom/apple/android/music/common/views/p0;

    .line 193
    .line 194
    invoke-direct {v5, v1}, Lcom/apple/android/music/common/views/p0;-><init>(Landroid/content/Context;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v5, v2}, Lcom/apple/android/music/common/views/p0;->setItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v1, v5, v2, v4, v3}, Lcom/apple/android/music/utils/f1;->h(Landroid/content/Context;Lcom/apple/android/music/common/views/p0;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)LKh/u;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    :goto_4
    new-instance v2, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$b;

    .line 205
    .line 206
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$b;-><init>(Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;)V

    .line 207
    .line 208
    .line 209
    new-instance v3, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$c;

    .line 210
    .line 211
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$c;-><init>(Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v2, v3}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    return-object v0
.end method
