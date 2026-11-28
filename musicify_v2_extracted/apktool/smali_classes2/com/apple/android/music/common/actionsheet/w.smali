.class public final synthetic Lcom/apple/android/music/common/actionsheet/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/w;->a:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/w;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/w;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/w;->a:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/w;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    invoke-interface {v1, p1}, Lcom/apple/android/music/model/CollectionItemView;->setUrl(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v1, v1, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/w;->c:Landroid/content/Context;

    .line 29
    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v1, v1, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    .line 39
    .line 40
    array-length v2, v1

    .line 41
    const/4 v3, 0x0

    .line 42
    move v4, v3

    .line 43
    :goto_0
    if-ge v4, v2, :cond_0

    .line 44
    .line 45
    aget-object v5, v1, v4

    .line 46
    .line 47
    iget v5, v5, Lcom/apple/android/music/common/actionsheet/A;->titleResourceId:I

    .line 48
    .line 49
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {p1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    add-int/lit8 v4, v4, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    :goto_1
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/t;->getItemCount()I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-ge v3, p0, :cond_2

    .line 70
    .line 71
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/actionsheet/t;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_1

    .line 90
    .line 91
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 92
    .line 93
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 94
    .line 95
    .line 96
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    return-void
.end method
