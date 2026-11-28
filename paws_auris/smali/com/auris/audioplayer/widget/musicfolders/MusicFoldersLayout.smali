.class public Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final W:Z


# instance fields
.field public D:Lׅ/vw0;

.field public final E:Ljava/util/TreeSet;

.field public final F:Lׅ/sl1;

.field public final G:Lׅ/ye0;

.field public I:Z

.field public J:Ljava/lang/String;

.field public L:Z

.field public M:Z

.field public N:Z

.field public Q:Lcom/auris/widget/MsgBus;

.field public R:Lcom/auris/widget/MsgBus;

.field public S:Lcom/auris/widget/base/FastButton;

.field public T:Lcom/auris/widget/base/FastButton;

.field public U:Lcom/auris/widget/base/FastButton;

.field public V:Z

.field public final t:Landroid/os/Handler;

.field public u:Lpl/polidea/treeview/TreeViewList;

.field public v:Lׅ/jf0;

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
    sput-boolean v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->t:Landroid/os/Handler;

    .line 15
    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->w:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    .line 24
    new-instance p1, Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 30
    .line 31
    new-instance p1, Ljava/util/TreeSet;

    .line 32
    .line 33
    sget-object p2, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 39
    .line 40
    new-instance p1, Lׅ/sl1;

    .line 41
    .line 42
    invoke-direct {p1}, Lׅ/sl1;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/sl1;

    .line 46
    .line 47
    new-instance p1, Lׅ/ye0;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->G:Lׅ/ye0;

    .line 53
    .line 54
    sget-object p1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/auris/widget/MsgBus;

    .line 57
    .line 58
    iput-object p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/auris/widget/MsgBus;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final A1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/auris/widget/base/FastButton;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/jf0;->X()Ljava/util/List;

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
    new-instance v0, Lׅ/tw0;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 32
    .line 33
    invoke-direct {v0, v2, v3, p0}, Lׅ/tw0;-><init>(Landroid/content/Context;Lׅ/jf0;Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Lpl/polidea/treeview/TreeViewList;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 42
    .line 43
    iput-boolean v1, v0, Lpl/polidea/treeview/TreeViewList;->K:Z

    .line 44
    .line 45
    invoke-virtual {v0}, Lpl/polidea/treeview/TreeViewList;->В()V

    .line 46
    .line 47
    .line 48
    iget-object v0, v0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/tw0;->В:Lׅ/jf0;

    .line 51
    .line 52
    invoke-virtual {v0}, Lׅ/jf0;->x()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/auris/widget/base/FastButton;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/auris/widget/base/FastButton;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 87
    .line 88
    .line 89
    :goto_0
    new-instance v0, Lׅ/u70;

    .line 90
    .line 91
    const/16 v1, 0x11

    .line 92
    .line 93
    invoke-direct {v0, v1, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    const-wide/16 v1, 0x66

    .line 97
    .line 98
    iget-object v3, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->t:Landroid/os/Handler;

    .line 99
    .line 100
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final B1(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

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
    invoke-static {v0, p1, v1}, Lׅ/pj1;->P0(Landroid/content/Context;[Ljava/lang/String;Z)I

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auris/audioplayer/common/BaseActivity;->setAsLastStartedNonTempActivity()V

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
    iput-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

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
    check-cast v1, Lcom/auris/widget/base/FastLayout;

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
    check-cast v2, Lcom/auris/widget/base/FastButton;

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
    check-cast v3, Lcom/auris/widget/base/FastButton;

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
    check-cast v1, Lcom/auris/widget/base/FastButton;

    .line 67
    .line 68
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    const v4, 0x7f0d058a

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
    iput-object v3, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/auris/widget/base/FastButton;

    .line 81
    .line 82
    sget-boolean v3, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 83
    .line 84
    const v5, 0x7f080038

    .line 85
    .line 86
    .line 87
    if-eqz v3, :cond_0

    .line 88
    .line 89
    invoke-virtual {v2, v5}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 90
    .line 91
    .line 92
    const v3, 0x7f08081e

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v3}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 96
    .line 97
    .line 98
    iput-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/auris/widget/base/FastButton;

    .line 99
    .line 100
    iput-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/auris/widget/base/FastButton;

    .line 101
    .line 102
    const/16 v1, 0x8

    .line 103
    .line 104
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/auris/widget/base/FastButton;

    .line 108
    .line 109
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/auris/widget/base/FastButton;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_0
    const v3, 0x7f0803e0

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v3}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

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
    const v3, 0x7f0808a4

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v3}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 135
    .line 136
    .line 137
    iput-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/auris/widget/base/FastButton;

    .line 138
    .line 139
    iput-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/auris/widget/base/FastButton;

    .line 140
    .line 141
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/auris/widget/base/FastButton;

    .line 142
    .line 143
    const v2, 0x7f0800f9

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 147
    .line 148
    .line 149
    :goto_0
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/auris/widget/base/FastButton;

    .line 150
    .line 151
    invoke-virtual {p0, v5}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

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
    const v2, 0x7f08067c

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
    iget-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->G:Lׅ/ye0;

    .line 177
    .line 178
    iput v1, v2, Lׅ/ye0;->В:I

    .line 179
    .line 180
    const v1, 0x7f02035e

    .line 181
    .line 182
    .line 183
    iput v1, v2, Lׅ/ye0;->B:I

    .line 184
    .line 185
    const v1, 0x7f020366

    .line 186
    .line 187
    .line 188
    iput v1, v2, Lׅ/ye0;->А:I

    .line 189
    .line 190
    const v1, 0x7f020371

    .line 191
    .line 192
    .line 193
    iput v1, v2, Lׅ/ye0;->A:I

    .line 194
    .line 195
    const v1, 0x7f0d015b

    .line 196
    .line 197
    .line 198
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    iput-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/auris/widget/MsgBus;

    .line 203
    .line 204
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 205
    .line 206
    .line 207
    const v1, 0x7f0d015d

    .line 208
    .line 209
    .line 210
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    iput-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/auris/widget/MsgBus;

    .line 215
    .line 216
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()V

    .line 220
    .line 221
    .line 222
    invoke-static {v0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    const v1, 0x7f08030c

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/DialogBehavior;->o(I)V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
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
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    if-ne v0, v3, :cond_1

    .line 13
    .line 14
    sget-boolean v0, Lׅ/s41;->О:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1a

    .line 17
    .line 18
    sget-object v0, Lׅ/m30;->e1:Lׅ/xu1;

    .line 19
    .line 20
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_c

    .line 25
    .line 26
    :cond_0
    invoke-virtual {v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    invoke-direct {v2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 33
    .line 34
    .line 35
    const v3, 0x7f0803e3

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const v6, 0x7f080817

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v6}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v6, "\n\n"

    .line 58
    .line 59
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const v6, 0x7f0806c2

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v6}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v2, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    new-instance v3, Lׅ/uw0;

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    invoke-direct {v3, v0, v6}, Lׅ/uw0;-><init>(Lcom/auris/audioplayer/BaseDialogActivity;I)V

    .line 84
    .line 85
    .line 86
    const v6, 0x7f080545

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v6, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    const v3, 0x7f080205

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v3, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v2, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    new-instance v3, Lׅ/uw0;

    .line 105
    .line 106
    const/4 v4, 0x1

    .line 107
    invoke-direct {v3, v0, v4}, Lׅ/uw0;-><init>(Lcom/auris/audioplayer/BaseDialogActivity;I)V

    .line 108
    .line 109
    .line 110
    const v0, 0x7f080252

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v0, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_1
    const v3, 0x7f0d04bc

    .line 121
    .line 122
    .line 123
    if-ne v0, v3, :cond_1a

    .line 124
    .line 125
    instance-of v0, v2, Lcom/auris/widget/app/ActivityResult;

    .line 126
    .line 127
    if-eqz v0, :cond_1a

    .line 128
    .line 129
    move-object v0, v2

    .line 130
    check-cast v0, Lcom/auris/widget/app/ActivityResult;

    .line 131
    .line 132
    iget-object v2, v0, Lcom/auris/widget/app/ActivityResult;->activity:Landroid/app/Activity;

    .line 133
    .line 134
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-static {v3}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-ne v2, v3, :cond_1a

    .line 143
    .line 144
    iget v2, v0, Lcom/auris/widget/app/ActivityResult;->request:I

    .line 145
    .line 146
    iget v3, v0, Lcom/auris/widget/app/ActivityResult;->result:I

    .line 147
    .line 148
    iget-object v0, v0, Lcom/auris/widget/app/ActivityResult;->data:Landroid/content/Intent;

    .line 149
    .line 150
    const/4 v6, -0x1

    .line 151
    const/4 v7, 0x0

    .line 152
    const/16 v8, 0x4e22

    .line 153
    .line 154
    if-ne v3, v6, :cond_10

    .line 155
    .line 156
    if-ne v2, v8, :cond_10

    .line 157
    .line 158
    if-eqz v0, :cond_10

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    if-eqz v9, :cond_10

    .line 165
    .line 166
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v9}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    const/16 v11, 0xbb8

    .line 178
    .line 179
    const v12, 0x7f0802c3

    .line 180
    .line 181
    .line 182
    const v13, 0x7f08099a

    .line 183
    .line 184
    .line 185
    if-nez v10, :cond_2

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_2
    const-string v14, "com.android.externalstorage.documents"

    .line 189
    .line 190
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v14

    .line 194
    if-eqz v14, :cond_3

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_3
    sget-object v14, Lׅ/rl1;->X:[Ljava/lang/String;

    .line 198
    .line 199
    invoke-static {v14, v10}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 200
    .line 201
    .line 202
    move-result v10

    .line 203
    if-ltz v10, :cond_4

    .line 204
    .line 205
    :goto_0
    const-string v0, "MusicFoldersLayout"

    .line 206
    .line 207
    new-instance v2, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    const-string v3, "onActivityResult IGNORE bad provider uri="

    .line 210
    .line 211
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 222
    .line 223
    .line 224
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v0, v7, v2, v3, v11}, Lׅ/u12;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_4
    :goto_1
    iget-object v10, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 241
    .line 242
    if-nez v10, :cond_5

    .line 243
    .line 244
    iget-boolean v14, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 245
    .line 246
    if-eqz v14, :cond_e

    .line 247
    .line 248
    :cond_5
    if-eqz v10, :cond_7

    .line 249
    .line 250
    invoke-static {v10}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 251
    .line 252
    .line 253
    move-result v14

    .line 254
    if-eqz v14, :cond_7

    .line 255
    .line 256
    const/16 v14, 0x2f

    .line 257
    .line 258
    invoke-virtual {v10, v14}, Ljava/lang/String;->indexOf(I)I

    .line 259
    .line 260
    .line 261
    move-result v14

    .line 262
    if-ne v14, v6, :cond_6

    .line 263
    .line 264
    invoke-virtual {v10, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v14

    .line 268
    goto :goto_2

    .line 269
    :cond_6
    invoke-virtual {v10, v4, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v14

    .line 273
    goto :goto_2

    .line 274
    :cond_7
    move-object v14, v5

    .line 275
    :goto_2
    invoke-static {v9}, Lׅ/rl1;->a(Landroid/net/Uri;)Z

    .line 276
    .line 277
    .line 278
    move-result v15

    .line 279
    if-eqz v15, :cond_8

    .line 280
    .line 281
    iget-boolean v15, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 282
    .line 283
    if-eqz v15, :cond_8

    .line 284
    .line 285
    sget-boolean v15, Lׅ/qj1;->В:Z

    .line 286
    .line 287
    if-eqz v15, :cond_c

    .line 288
    .line 289
    :cond_8
    if-eqz v10, :cond_e

    .line 290
    .line 291
    if-eqz v14, :cond_9

    .line 292
    .line 293
    invoke-virtual {v9}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v15

    .line 297
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v15

    .line 301
    if-eqz v15, :cond_c

    .line 302
    .line 303
    :cond_9
    if-nez v14, :cond_a

    .line 304
    .line 305
    invoke-static {v9}, Lׅ/rl1;->a(Landroid/net/Uri;)Z

    .line 306
    .line 307
    .line 308
    move-result v15

    .line 309
    if-eqz v15, :cond_c

    .line 310
    .line 311
    :cond_a
    if-nez v14, :cond_e

    .line 312
    .line 313
    invoke-static {v9}, Lׅ/rl1;->a(Landroid/net/Uri;)Z

    .line 314
    .line 315
    .line 316
    move-result v14

    .line 317
    if-eqz v14, :cond_e

    .line 318
    .line 319
    invoke-static {v9}, Lׅ/rl1;->a(Landroid/net/Uri;)Z

    .line 320
    .line 321
    .line 322
    move-result v14

    .line 323
    if-eqz v14, :cond_b

    .line 324
    .line 325
    invoke-static {v7, v9}, Lׅ/rl1;->H(ZLandroid/net/Uri;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v14

    .line 329
    if-eqz v14, :cond_b

    .line 330
    .line 331
    const/16 v15, 0x3a

    .line 332
    .line 333
    invoke-virtual {v14, v15}, Ljava/lang/String;->indexOf(I)I

    .line 334
    .line 335
    .line 336
    move-result v15

    .line 337
    if-eq v15, v6, :cond_b

    .line 338
    .line 339
    invoke-virtual {v14, v7, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v14

    .line 343
    goto :goto_3

    .line 344
    :cond_b
    move-object v14, v5

    .line 345
    :goto_3
    invoke-static {v10}, Lׅ/uh;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v15

    .line 349
    invoke-static {v14, v15}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 350
    .line 351
    .line 352
    move-result v14

    .line 353
    if-nez v14, :cond_e

    .line 354
    .line 355
    :cond_c
    const-string v0, "MusicFoldersLayout"

    .line 356
    .line 357
    new-instance v2, Ljava/lang/StringBuilder;

    .line 358
    .line 359
    const-string v3, "onActivityResult IGNORE bad authority provider uri="

    .line 360
    .line 361
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    const-string v3, " vs clickedItemPath="

    .line 368
    .line 369
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    const-string v3, " mProviderPermissionSelectionMode="

    .line 376
    .line 377
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    iget-boolean v3, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 381
    .line 382
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    iget-boolean v2, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 397
    .line 398
    if-eqz v2, :cond_d

    .line 399
    .line 400
    goto :goto_4

    .line 401
    :cond_d
    const v13, 0x7f080999

    .line 402
    .line 403
    .line 404
    :goto_4
    invoke-virtual {v0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v2

    .line 408
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    invoke-static {v0, v7, v2, v3, v11}, Lׅ/u12;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 413
    .line 414
    .line 415
    return-void

    .line 416
    :cond_e
    invoke-static {v9}, Lׅ/rl1;->O(Landroid/net/Uri;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    invoke-static {v10}, Lׅ/rl1;->g(Ljava/lang/String;)Z

    .line 421
    .line 422
    .line 423
    move-result v11

    .line 424
    if-eqz v11, :cond_11

    .line 425
    .line 426
    invoke-static {v10}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v12

    .line 430
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 431
    .line 432
    .line 433
    move-result-object v11

    .line 434
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 435
    .line 436
    .line 437
    move-result-object v11

    .line 438
    invoke-virtual {v11}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 439
    .line 440
    .line 441
    move-result-object v11

    .line 442
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 443
    .line 444
    .line 445
    move-result-object v11

    .line 446
    :goto_5
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 447
    .line 448
    .line 449
    move-result v13

    .line 450
    if-eqz v13, :cond_11

    .line 451
    .line 452
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v13

    .line 456
    check-cast v13, Landroid/content/UriPermission;

    .line 457
    .line 458
    invoke-virtual {v13}, Landroid/content/UriPermission;->getUri()Landroid/net/Uri;

    .line 459
    .line 460
    .line 461
    move-result-object v13

    .line 462
    if-eqz v13, :cond_f

    .line 463
    .line 464
    invoke-static {v9}, Lׅ/rl1;->a(Landroid/net/Uri;)Z

    .line 465
    .line 466
    .line 467
    move-result v14

    .line 468
    if-eqz v14, :cond_f

    .line 469
    .line 470
    invoke-static {v13}, Lׅ/rl1;->O(Landroid/net/Uri;)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v14

    .line 474
    invoke-static {v14}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 475
    .line 476
    .line 477
    move-result v15

    .line 478
    if-nez v15, :cond_f

    .line 479
    .line 480
    invoke-static {v14}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v15

    .line 484
    const/16 v16, 0x0

    .line 485
    .line 486
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 487
    .line 488
    .line 489
    move-result v17

    .line 490
    move-object v14, v13

    .line 491
    const/4 v13, 0x0

    .line 492
    move-object/from16 v18, v14

    .line 493
    .line 494
    const/4 v14, 0x0

    .line 495
    move-object/from16 v4, v18

    .line 496
    .line 497
    invoke-virtual/range {v12 .. v17}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 498
    .line 499
    .line 500
    move-result v13

    .line 501
    if-eqz v13, :cond_f

    .line 502
    .line 503
    const-string v0, "MusicFoldersLayout"

    .line 504
    .line 505
    const-string v2, "onActivityResult IGNORED as probePath="

    .line 506
    .line 507
    const-string v3, " oldPermissionPath="

    .line 508
    .line 509
    const-string v6, " uri="

    .line 510
    .line 511
    invoke-static {v2, v12, v3, v15, v6}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    move-result-object v2

    .line 515
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    const-string v3, " permUri="

    .line 519
    .line 520
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 531
    .line 532
    .line 533
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    const/16 v2, 0x1388

    .line 538
    .line 539
    const v3, 0x7f0808aa

    .line 540
    .line 541
    .line 542
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v3

    .line 546
    invoke-static {v0, v7, v3, v5, v2}, Lׅ/u12;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 547
    .line 548
    .line 549
    return-void

    .line 550
    :cond_f
    const/4 v4, 0x1

    .line 551
    goto :goto_5

    .line 552
    :cond_10
    move-object v10, v5

    .line 553
    :cond_11
    if-ne v3, v6, :cond_18

    .line 554
    .line 555
    if-ne v2, v8, :cond_18

    .line 556
    .line 557
    if-eqz v0, :cond_18

    .line 558
    .line 559
    const/4 v4, 0x1

    .line 560
    iput-boolean v4, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->I:Z

    .line 561
    .line 562
    if-eqz v10, :cond_17

    .line 563
    .line 564
    new-instance v4, Lׅ/oy;

    .line 565
    .line 566
    const-class v6, Ljava/lang/String;

    .line 567
    .line 568
    invoke-direct {v4, v6}, Lׅ/oy;-><init>(Ljava/lang/Class;)V

    .line 569
    .line 570
    .line 571
    const-string v6, "Music"

    .line 572
    .line 573
    const-string v8, "Download"

    .line 574
    .line 575
    const-string v9, "Podcasts"

    .line 576
    .line 577
    const-string v11, "Playlists"

    .line 578
    .line 579
    filled-new-array {v6, v8, v9, v11}, [Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v6

    .line 583
    const-string v8, "/"

    .line 584
    .line 585
    invoke-virtual {v10, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v8

    .line 589
    array-length v8, v8

    .line 590
    const/4 v9, 0x1

    .line 591
    if-ne v8, v9, :cond_12

    .line 592
    .line 593
    const/4 v8, 0x1

    .line 594
    goto :goto_6

    .line 595
    :cond_12
    const/4 v8, 0x0

    .line 596
    :goto_6
    invoke-static {v10}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v11

    .line 600
    if-eqz v8, :cond_13

    .line 601
    .line 602
    invoke-static {v11}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 603
    .line 604
    .line 605
    move-result v8

    .line 606
    if-nez v8, :cond_13

    .line 607
    .line 608
    const/4 v8, 0x0

    .line 609
    :goto_7
    const/4 v9, 0x4

    .line 610
    if-ge v8, v9, :cond_14

    .line 611
    .line 612
    aget-object v9, v6, v8

    .line 613
    .line 614
    new-instance v10, Ljava/lang/StringBuilder;

    .line 615
    .line 616
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 620
    .line 621
    .line 622
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 623
    .line 624
    .line 625
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object v9

    .line 629
    invoke-virtual {v4, v9}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 630
    .line 631
    .line 632
    add-int/lit8 v8, v8, 0x1

    .line 633
    .line 634
    goto :goto_7

    .line 635
    :cond_13
    invoke-virtual {v4, v11}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    :cond_14
    iget v6, v4, Lׅ/oy;->A:I

    .line 639
    .line 640
    if-lez v6, :cond_17

    .line 641
    .line 642
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 643
    .line 644
    .line 645
    move-result-object v6

    .line 646
    sget-object v8, Lׅ/pj1;->A:Lׅ/qq;

    .line 647
    .line 648
    invoke-virtual {v8, v6}, Lׅ/qq;->A(Landroid/content/Context;)[Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v6

    .line 652
    const/4 v8, 0x0

    .line 653
    :goto_8
    array-length v9, v6

    .line 654
    if-ge v8, v9, :cond_16

    .line 655
    .line 656
    aget-object v14, v6, v8

    .line 657
    .line 658
    const/4 v15, 0x0

    .line 659
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 660
    .line 661
    .line 662
    move-result v16

    .line 663
    const/4 v12, 0x0

    .line 664
    const/4 v13, 0x0

    .line 665
    invoke-virtual/range {v11 .. v16}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 666
    .line 667
    .line 668
    move-result v9

    .line 669
    if-nez v9, :cond_15

    .line 670
    .line 671
    invoke-virtual {v4, v14}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 672
    .line 673
    .line 674
    goto :goto_9

    .line 675
    :cond_15
    iget-object v9, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 676
    .line 677
    monitor-enter v9

    .line 678
    :try_start_0
    iget-object v10, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 679
    .line 680
    invoke-virtual {v10, v14}, Ljava/util/TreeSet;->remove(Ljava/lang/Object;)Z

    .line 681
    .line 682
    .line 683
    monitor-exit v9

    .line 684
    :goto_9
    add-int/lit8 v8, v8, 0x1

    .line 685
    .line 686
    goto :goto_8

    .line 687
    :catchall_0
    move-exception v0

    .line 688
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 689
    throw v0

    .line 690
    :cond_16
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 691
    .line 692
    .line 693
    move-result-object v6

    .line 694
    iget-object v8, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 695
    .line 696
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 697
    .line 698
    .line 699
    move-result-object v8

    .line 700
    invoke-virtual {v8}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 701
    .line 702
    .line 703
    move-result-object v8

    .line 704
    iget v9, v4, Lׅ/oy;->A:I

    .line 705
    .line 706
    invoke-static {v8, v9}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v8

    .line 710
    check-cast v8, [Ljava/lang/Object;

    .line 711
    .line 712
    iget-object v9, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 713
    .line 714
    iget v4, v4, Lׅ/oy;->A:I

    .line 715
    .line 716
    invoke-static {v9, v7, v8, v7, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 717
    .line 718
    .line 719
    check-cast v8, [Ljava/lang/String;

    .line 720
    .line 721
    const/4 v4, 0x1

    .line 722
    invoke-static {v6, v8, v4}, Lׅ/pj1;->P0(Landroid/content/Context;[Ljava/lang/String;Z)I

    .line 723
    .line 724
    .line 725
    goto :goto_a

    .line 726
    :cond_17
    const/4 v4, 0x1

    .line 727
    :goto_a
    invoke-virtual {v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 728
    .line 729
    .line 730
    move-result-object v6

    .line 731
    invoke-virtual {v6, v2, v3, v0, v4}, Lcom/auris/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(IILandroid/content/Intent;Z)V

    .line 732
    .line 733
    .line 734
    iput-boolean v4, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 735
    .line 736
    invoke-virtual {v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()V

    .line 737
    .line 738
    .line 739
    goto :goto_b

    .line 740
    :cond_18
    const/4 v4, 0x1

    .line 741
    if-ne v2, v8, :cond_19

    .line 742
    .line 743
    invoke-virtual {v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 744
    .line 745
    .line 746
    move-result-object v6

    .line 747
    invoke-virtual {v6, v2, v3, v0, v4}, Lcom/auris/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(IILandroid/content/Intent;Z)V

    .line 748
    .line 749
    .line 750
    :cond_19
    :goto_b
    iput-object v5, v1, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 751
    .line 752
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
    iget-object v2, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/auris/widget/base/FastButton;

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
    sput-boolean v5, Lׅ/sl1;->x:Z

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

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
    invoke-static {v2, v1, v5}, Lׅ/pj1;->P0(Landroid/content/Context;[Ljava/lang/String;Z)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    iget-boolean v2, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->I:Z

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
    new-instance v1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 54
    .line 55
    .line 56
    const v2, 0x7f08065d

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const v2, 0x7f0803f6

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const v2, 0x7f080001

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    :goto_0
    iput-boolean v5, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    sget-boolean v1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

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
    invoke-static/range {v2 .. v11}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 100
    .line 101
    .line 102
    :goto_1
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_3
    iget-object v2, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->S:Lcom/auris/widget/base/FastButton;

    .line 111
    .line 112
    if-ne v1, v2, :cond_4

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u1()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v1}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_4
    iget-object v2, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/auris/widget/base/FastButton;

    .line 126
    .line 127
    if-ne v1, v2, :cond_6

    .line 128
    .line 129
    iput-object v3, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->J:Ljava/lang/String;

    .line 130
    .line 131
    iput-boolean v4, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->L:Z

    .line 132
    .line 133
    iget-boolean v1, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->N:Z

    .line 134
    .line 135
    if-nez v1, :cond_5

    .line 136
    .line 137
    iput-boolean v4, v0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->N:Z

    .line 138
    .line 139
    new-instance v6, Lׅ/j41;

    .line 140
    .line 141
    const v1, 0x7f08003d

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    const v1, 0x7f080178

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    const v1, 0x7f080999

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1(I)Ljava/lang/String;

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
    invoke-direct/range {v6 .. v15}, Lׅ/j41;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_5
    new-instance v7, Lׅ/j41;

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
    invoke-direct/range {v7 .. v16}, Lׅ/j41;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 188
    .line 189
    .line 190
    move-object v6, v7

    .line 191
    :goto_2
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1()Lcom/auris/audioplayer/BaseDialogActivity;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    const/16 v2, 0x4e22

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Lcom/auris/audioplayer/common/BaseActivity;->ignoreNextActivityResultForPermission(I)V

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
    invoke-static {v1, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    const v2, 0x7f0d0042

    .line 212
    .line 213
    .line 214
    invoke-interface {v1, v2, v5, v5, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_6
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->Q:Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->R:Lcom/auris/widget/MsgBus;

    .line 23
    .line 24
    :cond_1
    iget-boolean v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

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
    invoke-static/range {v1 .. v10}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/sl1;

    .line 51
    .line 52
    invoke-virtual {v0}, Lׅ/sl1;->close()V

    .line 53
    .line 54
    .line 55
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->onDetachedFromWindow()V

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
    iget-boolean p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->V:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->V:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->y1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final t1(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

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
    invoke-static {p1, v2}, Lׅ/yu0;->m(Ljava/lang/String;Ljava/lang/String;)Z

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
    invoke-static {v2, p1}, Lׅ/yu0;->m(Ljava/lang/String;Ljava/lang/String;)Z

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

.method public final u1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u:Lpl/polidea/treeview/TreeViewList;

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/vw0;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iput-boolean v1, v0, Lׅ/vw0;->х:Z

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/vw0;

    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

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
    check-cast v2, Lׅ/x50;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lׅ/vw0;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iput-boolean v1, v2, Lׅ/vw0;->х:Z

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final v1(Lׅ/x50;Z)V
    .locals 3

    .line 1
    iput-boolean p2, p1, Lׅ/x50;->р:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, Lׅ/x50;->P:Z

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :try_start_0
    invoke-virtual {v1, p1}, Lׅ/jf0;->A(Ljava/lang/Object;)Lׅ/if0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p1, p1, Lׅ/if0;->y:Ljava/util/LinkedList;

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
    check-cast v1, Lׅ/if0;

    .line 32
    .line 33
    iget-object v1, v1, Lׅ/if0;->B:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Lׅ/x50;

    .line 36
    .line 37
    instance-of v2, v1, Lׅ/v50;

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    iput-boolean v0, v1, Lׅ/x50;->P:Z

    .line 42
    .line 43
    iput-boolean p2, v1, Lׅ/x50;->р:Z

    .line 44
    .line 45
    invoke-virtual {p0, v1, p2}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v1(Lׅ/x50;Z)V
    :try_end_0
    .catch Lׅ/ux0; {:try_start_0 .. :try_end_0} :catch_0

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

.method public final w1(Lׅ/x50;)V
    .locals 7

    .line 1
    new-instance v2, Lׅ/vw0;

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
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->w:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->G:Lׅ/ye0;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1, v3}, Lׅ/vw0;-><init>(Landroid/content/Context;Ljava/util/concurrent/atomic/AtomicInteger;Lׅ/ye0;)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_4

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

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
    iget-boolean v1, p1, Lׅ/x50;->Р:Z

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/vw0;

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
    iput-boolean v1, p1, Lׅ/x50;->Р:Z

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {v1}, Lׅ/jf0;->x()V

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
    iput-object v2, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/vw0;

    .line 54
    .line 55
    :goto_1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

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
    sget-object v6, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 65
    .line 66
    new-instance v0, Lׅ/as0;

    .line 67
    .line 68
    const/4 v5, 0x2

    .line 69
    move-object v1, p0

    .line 70
    move-object v4, p1

    .line 71
    invoke-direct/range {v0 .. v5}, Lׅ/as0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final x1()Lcom/auris/audioplayer/BaseDialogActivity;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auris/audioplayer/BaseDialogActivity;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->р(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auris/audioplayer/BaseDialogActivity;

    .line 12
    .line 13
    return-object v0
.end method

.method public final y1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/pj1;->A:Lׅ/qq;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/qq;->A(Landroid/content/Context;)[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    array-length v1, v0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v1, :cond_0

    .line 15
    .line 16
    aget-object v4, v0, v3

    .line 17
    .line 18
    iget-object v5, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 19
    .line 20
    invoke-virtual {v5, v4}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget v0, Lׅ/rl1;->Х:I

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    add-int/2addr v0, v1

    .line 30
    sput v0, Lׅ/rl1;->Х:I

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->u1()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->T:Lcom/auris/widget/base/FastButton;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->U:Lcom/auris/widget/base/FastButton;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/DialogBehavior;->O(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Lׅ/jf0;

    .line 57
    .line 58
    invoke-direct {v0}, Lׅ/jf0;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/jf0;

    .line 62
    .line 63
    iput-boolean v2, v0, Lׅ/jf0;->y:Z

    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/widget/musicfolders/MusicFoldersLayout;->w1(Lׅ/x50;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final z1(I)Ljava/lang/String;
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
