.class public Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final W:Z


# instance fields
.field public D:Lׅ/ov0;

.field public final E:Ljava/util/TreeSet;

.field public final F:Lׅ/gk1;

.field public final G:Lׅ/je0;

.field public I:Z

.field public J:Ljava/lang/String;

.field public L:Z

.field public M:Z

.field public N:Z

.field public Q:Lcom/maxmpz/widget/MsgBus;

.field public R:Lcom/maxmpz/widget/MsgBus;

.field public S:Lcom/maxmpz/widget/base/FastButton;

.field public T:Lcom/maxmpz/widget/base/FastButton;

.field public U:Lcom/maxmpz/widget/base/FastButton;

.field public V:Z

.field public final t:Landroid/os/Handler;

.field public u:Lpl/polidea/treeview/TreeViewList;

.field public v:Lׅ/ue0;

.field public final w:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final z:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->t:Landroid/os/Handler;

    .line 4
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->w:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 6
    new-instance p1, Ljava/util/TreeSet;

    sget-object p2, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    invoke-direct {p1, p2}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 7
    new-instance p1, Lׅ/gk1;

    invoke-direct {p1}, Lׅ/gk1;-><init>()V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/gk1;

    .line 8
    new-instance p1, Lׅ/je0;

    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->G:Lׅ/je0;

    .line 11
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/maxmpz/widget/MsgBus;

    .line 12
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/maxmpz/widget/MsgBus;

    return-void
.end method


# virtual methods
.method public final A1(I)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final B1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/maxmpz/widget/base/FastButton;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/ue0;->X()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_0

    .line 24
    .line 25
    new-instance v0, Lׅ/mv0;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 32
    .line 33
    invoke-direct {v0, v2, v3, p0}, Lׅ/mv0;-><init>(Landroid/content/Context;Lׅ/ue0;Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Lpl/polidea/treeview/TreeViewList;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 42
    .line 43
    iput-boolean v1, v0, Lpl/polidea/treeview/TreeViewList;->K:Z

    .line 44
    .line 45
    invoke-virtual {v0}, Lpl/polidea/treeview/TreeViewList;->В()V

    .line 46
    .line 47
    .line 48
    iget-object v0, v0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 51
    .line 52
    invoke-virtual {v0}, Lׅ/ue0;->x()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/maxmpz/widget/base/FastButton;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 72
    .line 73
    .line 74
    :cond_1
    const v0, 0x7f0d0271

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/maxmpz/widget/base/FastButton;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 87
    .line 88
    .line 89
    :goto_0
    new-instance v0, Lׅ/f50;

    .line 90
    .line 91
    const/16 v1, 0x13

    .line 92
    .line 93
    invoke-direct {v0, v1, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    const-wide/16 v1, 0x66

    .line 97
    .line 98
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->t:Landroid/os/Handler;

    .line 99
    .line 100
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final C1(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    move-object v3, v2

    .line 18
    check-cast v3, Ljava/lang/String;

    .line 19
    .line 20
    const/4 v7, 0x0

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v8

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v6, p1

    .line 28
    invoke-virtual/range {v3 .. v8}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 35
    .line 36
    .line 37
    :cond_0
    move-object p1, v6

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v0}, Ljava/util/TreeSet;->size()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    new-array p1, p1, [Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, [Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-static {v0, p1, v1}, Lׅ/ei1;->P0(Landroid/content/Context;[Ljava/lang/String;Z)I

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setAsLastStartedNonTempActivity()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x7f0d026e

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lpl/polidea/treeview/TreeViewList;

    .line 23
    .line 24
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 25
    .line 26
    const v2, 0x7f0d0153

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 34
    .line 35
    const v2, 0x7f0d0234

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/maxmpz/widget/base/FastButton;

    .line 43
    .line 44
    invoke-virtual {v2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 45
    .line 46
    .line 47
    const v3, 0x7f0d0233

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lcom/maxmpz/widget/base/FastButton;

    .line 55
    .line 56
    invoke-virtual {v3, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    const v4, 0x7f0d0232

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/maxmpz/widget/base/FastButton;

    .line 67
    .line 68
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    const v4, 0x7f0d059a

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    check-cast v4, Landroid/widget/TextView;

    .line 79
    .line 80
    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/maxmpz/widget/base/FastButton;

    .line 81
    .line 82
    sget-boolean v3, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 83
    .line 84
    const v5, 0x7f080039

    .line 85
    .line 86
    .line 87
    if-eqz v3, :cond_0

    .line 88
    .line 89
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 90
    .line 91
    .line 92
    const v3, 0x7f0808bd

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 96
    .line 97
    .line 98
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/maxmpz/widget/base/FastButton;

    .line 99
    .line 100
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/maxmpz/widget/base/FastButton;

    .line 101
    .line 102
    const/16 v1, 0x8

    .line 103
    .line 104
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/maxmpz/widget/base/FastButton;

    .line 108
    .line 109
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_0
    const v3, 0x7f08046a

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    const/4 v3, 0x0

    .line 128
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    .line 129
    .line 130
    .line 131
    const v3, 0x7f080943

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 135
    .line 136
    .line 137
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/maxmpz/widget/base/FastButton;

    .line 138
    .line 139
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/maxmpz/widget/base/FastButton;

    .line 140
    .line 141
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/maxmpz/widget/base/FastButton;

    .line 142
    .line 143
    const v2, 0x7f080169

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 147
    .line 148
    .line 149
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/maxmpz/widget/base/FastButton;

    .line 150
    .line 151
    invoke-virtual {p0, v5}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    const v1, 0x7f0d0271

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Landroid/widget/TextView;

    .line 166
    .line 167
    const v2, 0x7f080711

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 171
    .line 172
    .line 173
    const v1, 0x7f02035f

    .line 174
    .line 175
    .line 176
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->G:Lׅ/je0;

    .line 177
    .line 178
    iput v1, v2, Lׅ/je0;->В:I

    .line 179
    .line 180
    const v1, 0x7f02035e

    .line 181
    .line 182
    .line 183
    iput v1, v2, Lׅ/je0;->B:I

    .line 184
    .line 185
    const v1, 0x7f020366

    .line 186
    .line 187
    .line 188
    iput v1, v2, Lׅ/je0;->А:I

    .line 189
    .line 190
    const v1, 0x7f020371

    .line 191
    .line 192
    .line 193
    iput v1, v2, Lׅ/je0;->A:I

    .line 194
    .line 195
    const v1, 0x7f0d015b

    .line 196
    .line 197
    .line 198
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/maxmpz/widget/MsgBus;

    .line 203
    .line 204
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 205
    .line 206
    .line 207
    const v1, 0x7f0d015d

    .line 208
    .line 209
    .line 210
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/maxmpz/widget/MsgBus;

    .line 215
    .line 216
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1()V

    .line 220
    .line 221
    .line 222
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    const v1, 0x7f080399

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->o(I)V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const v3, 0x7f0d03e6

    .line 8
    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    if-ne v0, v3, :cond_1

    .line 14
    .line 15
    sget-boolean v0, Lׅ/p31;->О:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1a

    .line 18
    .line 19
    sget-object v0, Lׅ/a20;->f1:Lׅ/mt1;

    .line 20
    .line 21
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_c

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 34
    .line 35
    .line 36
    const v3, 0x7f0803e3

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v3, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const v7, 0x7f0808b6

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v7}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v7, "\n\n"

    .line 59
    .line 60
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const v7, 0x7f080754

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v7}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    new-instance v3, Lׅ/nv0;

    .line 82
    .line 83
    invoke-direct {v3, v0, v4}, Lׅ/nv0;-><init>(Lcom/maxmpz/audioplayer/BaseDialogActivity;I)V

    .line 84
    .line 85
    .line 86
    const v4, 0x7f0805d0

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v4, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    const v3, 0x7f080205

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v3, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    new-instance v3, Lׅ/nv0;

    .line 105
    .line 106
    invoke-direct {v3, v0, v5}, Lׅ/nv0;-><init>(Lcom/maxmpz/audioplayer/BaseDialogActivity;I)V

    .line 107
    .line 108
    .line 109
    const v0, 0x7f0802c0

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_1
    const v3, 0x7f0d04bc

    .line 120
    .line 121
    .line 122
    if-ne v0, v3, :cond_1a

    .line 123
    .line 124
    instance-of v0, v2, Lcom/maxmpz/widget/app/ActivityResult;

    .line 125
    .line 126
    if-eqz v0, :cond_1a

    .line 127
    .line 128
    move-object v0, v2

    .line 129
    check-cast v0, Lcom/maxmpz/widget/app/ActivityResult;

    .line 130
    .line 131
    iget-object v2, v0, Lcom/maxmpz/widget/app/ActivityResult;->activity:Landroid/app/Activity;

    .line 132
    .line 133
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {v3}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    if-ne v2, v3, :cond_1a

    .line 142
    .line 143
    iget v2, v0, Lcom/maxmpz/widget/app/ActivityResult;->request:I

    .line 144
    .line 145
    iget v3, v0, Lcom/maxmpz/widget/app/ActivityResult;->result:I

    .line 146
    .line 147
    iget-object v0, v0, Lcom/maxmpz/widget/app/ActivityResult;->data:Landroid/content/Intent;

    .line 148
    .line 149
    const/4 v7, -0x1

    .line 150
    const/16 v8, 0x4e22

    .line 151
    .line 152
    if-ne v3, v7, :cond_10

    .line 153
    .line 154
    if-ne v2, v8, :cond_10

    .line 155
    .line 156
    if-eqz v0, :cond_10

    .line 157
    .line 158
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    if-eqz v9, :cond_10

    .line 163
    .line 164
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 165
    .line 166
    .line 167
    move-result-object v9

    .line 168
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v9}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    const/16 v11, 0xbb8

    .line 176
    .line 177
    const v12, 0x7f080353

    .line 178
    .line 179
    .line 180
    const v13, 0x7f080a64

    .line 181
    .line 182
    .line 183
    if-nez v10, :cond_2

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_2
    const-string v14, "com.android.externalstorage.documents"

    .line 187
    .line 188
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    if-eqz v14, :cond_3

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_3
    sget-object v14, Lׅ/fk1;->X:[Ljava/lang/String;

    .line 196
    .line 197
    invoke-static {v14, v10}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 198
    .line 199
    .line 200
    move-result v10

    .line 201
    if-ltz v10, :cond_4

    .line 202
    .line 203
    :goto_0
    const-string v0, "MusicFoldersLayout"

    .line 204
    .line 205
    new-instance v2, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    const-string v3, "onActivityResult IGNORE bad provider uri="

    .line 208
    .line 209
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-static {v0, v4, v2, v3, v11}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_4
    :goto_1
    iget-object v10, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 239
    .line 240
    if-nez v10, :cond_5

    .line 241
    .line 242
    iget-boolean v14, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 243
    .line 244
    if-eqz v14, :cond_e

    .line 245
    .line 246
    :cond_5
    if-eqz v10, :cond_7

    .line 247
    .line 248
    invoke-static {v10}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 249
    .line 250
    .line 251
    move-result v14

    .line 252
    if-eqz v14, :cond_7

    .line 253
    .line 254
    const/16 v14, 0x2f

    .line 255
    .line 256
    invoke-virtual {v10, v14}, Ljava/lang/String;->indexOf(I)I

    .line 257
    .line 258
    .line 259
    move-result v14

    .line 260
    if-ne v14, v7, :cond_6

    .line 261
    .line 262
    invoke-virtual {v10, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v14

    .line 266
    goto :goto_2

    .line 267
    :cond_6
    invoke-virtual {v10, v5, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v14

    .line 271
    goto :goto_2

    .line 272
    :cond_7
    move-object v14, v6

    .line 273
    :goto_2
    invoke-static {v9}, Lׅ/fk1;->о(Landroid/net/Uri;)Z

    .line 274
    .line 275
    .line 276
    move-result v15

    .line 277
    if-eqz v15, :cond_8

    .line 278
    .line 279
    iget-boolean v15, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 280
    .line 281
    if-eqz v15, :cond_8

    .line 282
    .line 283
    sget-boolean v15, Lׅ/fi1;->В:Z

    .line 284
    .line 285
    if-eqz v15, :cond_c

    .line 286
    .line 287
    :cond_8
    if-eqz v10, :cond_e

    .line 288
    .line 289
    if-eqz v14, :cond_9

    .line 290
    .line 291
    invoke-virtual {v9}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v15

    .line 295
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v15

    .line 299
    if-eqz v15, :cond_c

    .line 300
    .line 301
    :cond_9
    if-nez v14, :cond_a

    .line 302
    .line 303
    invoke-static {v9}, Lׅ/fk1;->о(Landroid/net/Uri;)Z

    .line 304
    .line 305
    .line 306
    move-result v15

    .line 307
    if-eqz v15, :cond_c

    .line 308
    .line 309
    :cond_a
    if-nez v14, :cond_e

    .line 310
    .line 311
    invoke-static {v9}, Lׅ/fk1;->о(Landroid/net/Uri;)Z

    .line 312
    .line 313
    .line 314
    move-result v14

    .line 315
    if-eqz v14, :cond_e

    .line 316
    .line 317
    invoke-static {v9}, Lׅ/fk1;->о(Landroid/net/Uri;)Z

    .line 318
    .line 319
    .line 320
    move-result v14

    .line 321
    if-eqz v14, :cond_b

    .line 322
    .line 323
    invoke-static {v4, v9}, Lׅ/fk1;->K(ZLandroid/net/Uri;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v14

    .line 327
    if-eqz v14, :cond_b

    .line 328
    .line 329
    const/16 v15, 0x3a

    .line 330
    .line 331
    invoke-virtual {v14, v15}, Ljava/lang/String;->indexOf(I)I

    .line 332
    .line 333
    .line 334
    move-result v15

    .line 335
    if-eq v15, v7, :cond_b

    .line 336
    .line 337
    invoke-virtual {v14, v4, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v14

    .line 341
    goto :goto_3

    .line 342
    :cond_b
    move-object v14, v6

    .line 343
    :goto_3
    invoke-static {v10}, Lׅ/vp0;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v15

    .line 347
    invoke-static {v14, v15}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 348
    .line 349
    .line 350
    move-result v14

    .line 351
    if-nez v14, :cond_e

    .line 352
    .line 353
    :cond_c
    const-string v0, "MusicFoldersLayout"

    .line 354
    .line 355
    new-instance v2, Ljava/lang/StringBuilder;

    .line 356
    .line 357
    const-string v3, "onActivityResult IGNORE bad authority provider uri="

    .line 358
    .line 359
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    const-string v3, " vs clickedItemPath="

    .line 366
    .line 367
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    const-string v3, " mProviderPermissionSelectionMode="

    .line 374
    .line 375
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    iget-boolean v3, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 379
    .line 380
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 388
    .line 389
    .line 390
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    iget-boolean v2, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 395
    .line 396
    if-eqz v2, :cond_d

    .line 397
    .line 398
    goto :goto_4

    .line 399
    :cond_d
    const v13, 0x7f080a63

    .line 400
    .line 401
    .line 402
    :goto_4
    invoke-virtual {v0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-static {v0, v4, v2, v3, v11}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 411
    .line 412
    .line 413
    return-void

    .line 414
    :cond_e
    invoke-static {v9}, Lׅ/fk1;->P(Landroid/net/Uri;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v10

    .line 418
    invoke-static {v10}, Lׅ/fk1;->с(Ljava/lang/String;)Z

    .line 419
    .line 420
    .line 421
    move-result v11

    .line 422
    if-eqz v11, :cond_11

    .line 423
    .line 424
    invoke-static {v10}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v12

    .line 428
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 429
    .line 430
    .line 431
    move-result-object v11

    .line 432
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 433
    .line 434
    .line 435
    move-result-object v11

    .line 436
    invoke-virtual {v11}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 437
    .line 438
    .line 439
    move-result-object v11

    .line 440
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 441
    .line 442
    .line 443
    move-result-object v11

    .line 444
    :goto_5
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 445
    .line 446
    .line 447
    move-result v13

    .line 448
    if-eqz v13, :cond_11

    .line 449
    .line 450
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v13

    .line 454
    check-cast v13, Landroid/content/UriPermission;

    .line 455
    .line 456
    invoke-virtual {v13}, Landroid/content/UriPermission;->getUri()Landroid/net/Uri;

    .line 457
    .line 458
    .line 459
    move-result-object v13

    .line 460
    if-eqz v13, :cond_f

    .line 461
    .line 462
    invoke-static {v9}, Lׅ/fk1;->о(Landroid/net/Uri;)Z

    .line 463
    .line 464
    .line 465
    move-result v14

    .line 466
    if-eqz v14, :cond_f

    .line 467
    .line 468
    invoke-static {v13}, Lׅ/fk1;->P(Landroid/net/Uri;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v14

    .line 472
    invoke-static {v14}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 473
    .line 474
    .line 475
    move-result v15

    .line 476
    if-nez v15, :cond_f

    .line 477
    .line 478
    invoke-static {v14}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v15

    .line 482
    const/16 v16, 0x0

    .line 483
    .line 484
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 485
    .line 486
    .line 487
    move-result v17

    .line 488
    move-object v14, v13

    .line 489
    const/4 v13, 0x0

    .line 490
    move-object/from16 v18, v14

    .line 491
    .line 492
    const/4 v14, 0x0

    .line 493
    move-object/from16 v5, v18

    .line 494
    .line 495
    invoke-virtual/range {v12 .. v17}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 496
    .line 497
    .line 498
    move-result v13

    .line 499
    if-eqz v13, :cond_f

    .line 500
    .line 501
    const-string v0, "MusicFoldersLayout"

    .line 502
    .line 503
    const-string v2, "onActivityResult IGNORED as probePath="

    .line 504
    .line 505
    const-string v3, " oldPermissionPath="

    .line 506
    .line 507
    const-string v7, " uri="

    .line 508
    .line 509
    invoke-static {v2, v12, v3, v15, v7}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 514
    .line 515
    .line 516
    const-string v3, " permUri="

    .line 517
    .line 518
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 529
    .line 530
    .line 531
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    const/16 v2, 0x1388

    .line 536
    .line 537
    const v3, 0x7f080949

    .line 538
    .line 539
    .line 540
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v3

    .line 544
    invoke-static {v0, v4, v3, v6, v2}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 545
    .line 546
    .line 547
    return-void

    .line 548
    :cond_f
    const/4 v5, 0x1

    .line 549
    goto :goto_5

    .line 550
    :cond_10
    move-object v10, v6

    .line 551
    :cond_11
    if-ne v3, v7, :cond_18

    .line 552
    .line 553
    if-ne v2, v8, :cond_18

    .line 554
    .line 555
    if-eqz v0, :cond_18

    .line 556
    .line 557
    const/4 v5, 0x1

    .line 558
    iput-boolean v5, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->I:Z

    .line 559
    .line 560
    if-eqz v10, :cond_17

    .line 561
    .line 562
    new-instance v5, Lׅ/bx;

    .line 563
    .line 564
    const-class v7, Ljava/lang/String;

    .line 565
    .line 566
    invoke-direct {v5, v7}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 567
    .line 568
    .line 569
    const-string v7, "Music"

    .line 570
    .line 571
    const-string v8, "Download"

    .line 572
    .line 573
    const-string v9, "Podcasts"

    .line 574
    .line 575
    const-string v11, "Playlists"

    .line 576
    .line 577
    filled-new-array {v7, v8, v9, v11}, [Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v7

    .line 581
    const-string v8, "/"

    .line 582
    .line 583
    invoke-virtual {v10, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v8

    .line 587
    array-length v8, v8

    .line 588
    const/4 v9, 0x1

    .line 589
    if-ne v8, v9, :cond_12

    .line 590
    .line 591
    const/4 v8, 0x1

    .line 592
    goto :goto_6

    .line 593
    :cond_12
    const/4 v8, 0x0

    .line 594
    :goto_6
    invoke-static {v10}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v11

    .line 598
    if-eqz v8, :cond_13

    .line 599
    .line 600
    invoke-static {v11}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 601
    .line 602
    .line 603
    move-result v8

    .line 604
    if-nez v8, :cond_13

    .line 605
    .line 606
    const/4 v8, 0x0

    .line 607
    :goto_7
    const/4 v9, 0x4

    .line 608
    if-ge v8, v9, :cond_14

    .line 609
    .line 610
    aget-object v9, v7, v8

    .line 611
    .line 612
    new-instance v10, Ljava/lang/StringBuilder;

    .line 613
    .line 614
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v9

    .line 627
    invoke-virtual {v5, v9}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 628
    .line 629
    .line 630
    add-int/lit8 v8, v8, 0x1

    .line 631
    .line 632
    goto :goto_7

    .line 633
    :cond_13
    invoke-virtual {v5, v11}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 634
    .line 635
    .line 636
    :cond_14
    iget v7, v5, Lׅ/bx;->A:I

    .line 637
    .line 638
    if-lez v7, :cond_17

    .line 639
    .line 640
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 641
    .line 642
    .line 643
    move-result-object v7

    .line 644
    sget-object v8, Lׅ/ei1;->x:Lׅ/jp;

    .line 645
    .line 646
    invoke-virtual {v8, v7}, Lׅ/jp;->X(Landroid/content/Context;)Lׅ/g7;

    .line 647
    .line 648
    .line 649
    move-result-object v7

    .line 650
    iget-object v7, v7, Lׅ/g7;->A:Ljava/lang/Object;

    .line 651
    .line 652
    check-cast v7, [Ljava/lang/String;

    .line 653
    .line 654
    const/4 v8, 0x0

    .line 655
    :goto_8
    array-length v9, v7

    .line 656
    if-ge v8, v9, :cond_16

    .line 657
    .line 658
    aget-object v14, v7, v8

    .line 659
    .line 660
    const/4 v15, 0x0

    .line 661
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 662
    .line 663
    .line 664
    move-result v16

    .line 665
    const/4 v12, 0x0

    .line 666
    const/4 v13, 0x0

    .line 667
    invoke-virtual/range {v11 .. v16}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 668
    .line 669
    .line 670
    move-result v9

    .line 671
    if-nez v9, :cond_15

    .line 672
    .line 673
    invoke-virtual {v5, v14}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 674
    .line 675
    .line 676
    goto :goto_9

    .line 677
    :cond_15
    iget-object v9, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 678
    .line 679
    monitor-enter v9

    .line 680
    :try_start_0
    iget-object v10, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 681
    .line 682
    invoke-virtual {v10, v14}, Ljava/util/TreeSet;->remove(Ljava/lang/Object;)Z

    .line 683
    .line 684
    .line 685
    monitor-exit v9

    .line 686
    :goto_9
    add-int/lit8 v8, v8, 0x1

    .line 687
    .line 688
    goto :goto_8

    .line 689
    :catchall_0
    move-exception v0

    .line 690
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 691
    throw v0

    .line 692
    :cond_16
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 693
    .line 694
    .line 695
    move-result-object v7

    .line 696
    iget-object v8, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 697
    .line 698
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    .line 700
    .line 701
    move-result-object v8

    .line 702
    invoke-virtual {v8}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 703
    .line 704
    .line 705
    move-result-object v8

    .line 706
    iget v9, v5, Lׅ/bx;->A:I

    .line 707
    .line 708
    invoke-static {v8, v9}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v8

    .line 712
    check-cast v8, [Ljava/lang/Object;

    .line 713
    .line 714
    iget-object v9, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 715
    .line 716
    iget v5, v5, Lׅ/bx;->A:I

    .line 717
    .line 718
    invoke-static {v9, v4, v8, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 719
    .line 720
    .line 721
    check-cast v8, [Ljava/lang/String;

    .line 722
    .line 723
    const/4 v5, 0x1

    .line 724
    invoke-static {v7, v8, v5}, Lׅ/ei1;->P0(Landroid/content/Context;[Ljava/lang/String;Z)I

    .line 725
    .line 726
    .line 727
    goto :goto_a

    .line 728
    :cond_17
    const/4 v5, 0x1

    .line 729
    :goto_a
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 730
    .line 731
    .line 732
    move-result-object v4

    .line 733
    invoke-virtual {v4, v2, v3, v0, v5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(IILandroid/content/Intent;Z)V

    .line 734
    .line 735
    .line 736
    iput-boolean v5, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 737
    .line 738
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1()V

    .line 739
    .line 740
    .line 741
    goto :goto_b

    .line 742
    :cond_18
    const/4 v5, 0x1

    .line 743
    if-ne v2, v8, :cond_19

    .line 744
    .line 745
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 746
    .line 747
    .line 748
    move-result-object v4

    .line 749
    invoke-virtual {v4, v2, v3, v0, v5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(IILandroid/content/Intent;Z)V

    .line 750
    .line 751
    .line 752
    :cond_19
    :goto_b
    iput-object v6, v1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 753
    .line 754
    :cond_1a
    :goto_c
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/maxmpz/widget/base/FastButton;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    if-ne v1, v2, :cond_3

    .line 11
    .line 12
    sput-boolean v5, Lׅ/gk1;->x:Z

    .line 13
    .line 14
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/TreeSet;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    new-array v2, v2, [Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, [Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2, v1, v5}, Lׅ/ei1;->P0(Landroid/content/Context;[Ljava/lang/String;Z)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->I:Z

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v2, 0x2

    .line 44
    if-ne v1, v2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 54
    .line 55
    .line 56
    const v2, 0x7f0806f0

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const v2, 0x7f08047f

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const v2, 0x7f080001

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    :goto_0
    iput-boolean v5, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    const-string v3, "folders selected"

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    const/4 v6, 0x0

    .line 94
    const/4 v7, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    const/4 v10, 0x0

    .line 98
    const/4 v11, 0x1

    .line 99
    invoke-static/range {v2 .. v11}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 100
    .line 101
    .line 102
    :goto_1
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_3
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/maxmpz/widget/base/FastButton;

    .line 111
    .line 112
    if-ne v1, v2, :cond_4

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v1()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_4
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/maxmpz/widget/base/FastButton;

    .line 126
    .line 127
    if-ne v1, v2, :cond_6

    .line 128
    .line 129
    iput-object v3, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 130
    .line 131
    iput-boolean v4, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 132
    .line 133
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->N:Z

    .line 134
    .line 135
    if-nez v1, :cond_5

    .line 136
    .line 137
    iput-boolean v4, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->N:Z

    .line 138
    .line 139
    new-instance v6, Lׅ/h31;

    .line 140
    .line 141
    const v1, 0x7f08003e

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    const v1, 0x7f0801dd

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    const v1, 0x7f080a63

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->A1(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    const/4 v15, 0x1

    .line 163
    const/4 v7, 0x1

    .line 164
    const/4 v8, 0x1

    .line 165
    const/4 v9, 0x0

    .line 166
    const-string v12, ""

    .line 167
    .line 168
    const-string v13, ""

    .line 169
    .line 170
    invoke-direct/range {v6 .. v15}, Lׅ/h31;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_5
    new-instance v7, Lׅ/h31;

    .line 175
    .line 176
    const/4 v15, 0x0

    .line 177
    const/16 v16, 0x1

    .line 178
    .line 179
    const/4 v8, 0x1

    .line 180
    const/4 v9, 0x1

    .line 181
    const/4 v10, 0x0

    .line 182
    const/4 v11, 0x0

    .line 183
    const/4 v12, 0x0

    .line 184
    const-string v13, ""

    .line 185
    .line 186
    const/4 v14, 0x0

    .line 187
    invoke-direct/range {v7 .. v16}, Lׅ/h31;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 188
    .line 189
    .line 190
    move-object v6, v7

    .line 191
    :goto_2
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    const/16 v2, 0x4e22

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->ignoreNextActivityResultForPermission(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    const v2, 0x7f0d015c

    .line 205
    .line 206
    .line 207
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    const v2, 0x7f0d0042

    .line 212
    .line 213
    .line 214
    invoke-interface {v1, v2, v5, v5, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_6
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    :cond_1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    const-string v2, "folders selected"

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v10, 0x1

    .line 47
    invoke-static/range {v1 .. v10}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/gk1;

    .line 51
    .line 52
    invoke-virtual {v0}, Lׅ/gk1;->close()V

    .line 53
    .line 54
    .line 55
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->V:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->V:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final u1(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_2

    .line 24
    .line 25
    invoke-static {p1, v2}, Lׅ/s21;->z(Ljava/lang/String;Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-static {v2, p1}, Lׅ/s21;->z(Ljava/lang/String;Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-void

    .line 43
    :cond_3
    invoke-virtual {v0, p1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final v1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/ov0;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iput-boolean v1, v0, Lׅ/ov0;->х:Z

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/ov0;

    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lׅ/m40;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lׅ/ov0;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iput-boolean v1, v2, Lׅ/ov0;->х:Z

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final w1(Lׅ/m40;Z)V
    .locals 3

    .line 1
    iput-boolean p2, p1, Lׅ/m40;->р:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, Lׅ/m40;->P:Z

    .line 5
    .line 6
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :try_start_0
    invoke-virtual {v1, p1}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p1, p1, Lׅ/te0;->y:Ljava/util/LinkedList;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lׅ/te0;

    .line 32
    .line 33
    iget-object v1, v1, Lׅ/te0;->B:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Lׅ/m40;

    .line 36
    .line 37
    instance-of v2, v1, Lׅ/k40;

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    iput-boolean v0, v1, Lׅ/m40;->P:Z

    .line 42
    .line 43
    iput-boolean p2, v1, Lׅ/m40;->р:Z

    .line 44
    .line 45
    invoke-virtual {p0, v1, p2}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->w1(Lׅ/m40;Z)V
    :try_end_0
    .catch Lׅ/ow0; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p1

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    :goto_1
    return-void

    .line 52
    :goto_2
    const-string p2, "MusicFoldersLayout"

    .line 53
    .line 54
    const-string v0, ""

    .line 55
    .line 56
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final x1(Lׅ/m40;)V
    .locals 7

    .line 1
    new-instance v2, Lׅ/ov0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->w:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->G:Lׅ/je0;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1, v3}, Lׅ/ov0;-><init>(Landroid/content/Context;Ljava/util/concurrent/atomic/AtomicInteger;Lׅ/je0;)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_4

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    iget-boolean v1, p1, Lׅ/m40;->Р:Z

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/ov0;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v1, 0x1

    .line 39
    iput-boolean v1, p1, Lׅ/m40;->Р:Z

    .line 40
    .line 41
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {v1}, Lׅ/ue0;->x()V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    return-void

    .line 53
    :cond_4
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/ov0;

    .line 54
    .line 55
    :goto_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/util/TreeSet;->clone()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    move-object v3, v0

    .line 62
    check-cast v3, Ljava/util/TreeSet;

    .line 63
    .line 64
    sget-object v6, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 65
    .line 66
    new-instance v0, Lׅ/gr0;

    .line 67
    .line 68
    const/4 v5, 0x2

    .line 69
    move-object v1, p0

    .line 70
    move-object v4, p1

    .line 71
    invoke-direct/range {v0 .. v5}, Lׅ/gr0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final y1()Lcom/maxmpz/audioplayer/BaseDialogActivity;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->р(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 12
    .line 13
    return-object v0
.end method

.method public final z1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/ei1;->x:Lׅ/jp;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/jp;->X(Landroid/content/Context;)Lׅ/g7;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, [Ljava/lang/String;

    .line 14
    .line 15
    array-length v1, v0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v3, v1, :cond_0

    .line 19
    .line 20
    aget-object v4, v0, v3

    .line 21
    .line 22
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 23
    .line 24
    invoke-virtual {v5, v4}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget v0, Lׅ/fk1;->Х:I

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    add-int/2addr v0, v1

    .line 34
    sput v0, Lׅ/fk1;->Х:I

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v1()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/maxmpz/widget/base/FastButton;

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/maxmpz/widget/base/FastButton;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Lׅ/ue0;

    .line 61
    .line 62
    invoke-direct {v0}, Lׅ/ue0;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 66
    .line 67
    iput-boolean v2, v0, Lׅ/ue0;->y:Z

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1(Lׅ/m40;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
