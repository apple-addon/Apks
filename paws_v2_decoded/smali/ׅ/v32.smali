.class public final synthetic Lׅ/v32;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic B:Lpl/polidea/treeview/TreeViewList;


# direct methods
.method public synthetic constructor <init>(Lpl/polidea/treeview/TreeViewList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/v32;->B:Lpl/polidea/treeview/TreeViewList;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/v32;->B:Lpl/polidea/treeview/TreeViewList;

    .line 2
    .line 3
    iget-object p1, p1, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 4
    .line 5
    if-eqz p1, :cond_8

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    iget-object p4, p1, Lׅ/mv0;->В:Lׅ/ue0;

    .line 12
    .line 13
    instance-of p5, p3, Lׅ/lv0;

    .line 14
    .line 15
    if-eqz p5, :cond_8

    .line 16
    .line 17
    check-cast p3, Lׅ/lv0;

    .line 18
    .line 19
    iget-object p3, p3, Lׅ/lv0;->x:Lׅ/m40;

    .line 20
    .line 21
    invoke-virtual {p4, p3}, Lׅ/ue0;->х(Ljava/lang/Object;)Lׅ/u32;

    .line 22
    .line 23
    .line 24
    move-result-object p5

    .line 25
    iget-boolean p5, p5, Lׅ/u32;->А:Z

    .line 26
    .line 27
    if-eqz p5, :cond_7

    .line 28
    .line 29
    invoke-virtual {p3}, Lׅ/m40;->В()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_0

    .line 34
    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    invoke-virtual {p4, p3}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iget-object p2, p2, Lׅ/te0;->y:Ljava/util/LinkedList;

    .line 42
    .line 43
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result p5

    .line 51
    if-eqz p5, :cond_1

    .line 52
    .line 53
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p5

    .line 57
    check-cast p5, Lׅ/te0;

    .line 58
    .line 59
    iget-object p5, p5, Lׅ/te0;->B:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p5, Lׅ/m40;

    .line 62
    .line 63
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    iput-wide v0, p5, Lׅ/m40;->O:J

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {p4, p3}, Lׅ/ue0;->х(Ljava/lang/Object;)Lׅ/u32;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    iget-boolean p5, p2, Lׅ/u32;->А:Z

    .line 78
    .line 79
    if-nez p5, :cond_2

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    iget-boolean p2, p2, Lׅ/u32;->х:Z

    .line 83
    .line 84
    const/4 p5, 0x0

    .line 85
    const/4 v0, 0x1

    .line 86
    if-eqz p2, :cond_5

    .line 87
    .line 88
    invoke-virtual {p4, p3}, Lׅ/ue0;->А(Ljava/lang/Object;)Lׅ/te0;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    iget-object v1, p4, Lׅ/ue0;->A:Lׅ/te0;

    .line 93
    .line 94
    if-ne p2, v1, :cond_3

    .line 95
    .line 96
    iget-object p2, v1, Lׅ/te0;->y:Ljava/util/LinkedList;

    .line 97
    .line 98
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_4

    .line 107
    .line 108
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    check-cast v1, Lׅ/te0;

    .line 113
    .line 114
    invoke-static {v1, p5, v0}, Lׅ/ue0;->у(Lׅ/te0;ZZ)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    invoke-static {p2, p5, v0}, Lׅ/ue0;->у(Lׅ/te0;ZZ)V

    .line 119
    .line 120
    .line 121
    :cond_4
    invoke-virtual {p4}, Lׅ/ue0;->x()V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    invoke-virtual {p4, p3}, Lׅ/ue0;->A(Ljava/lang/Object;)Lׅ/te0;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-static {p2, v0, p5}, Lׅ/ue0;->у(Lׅ/te0;ZZ)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p4}, Lׅ/ue0;->x()V

    .line 133
    .line 134
    .line 135
    :goto_2
    iget-boolean p2, p3, Lׅ/m40;->H:Z

    .line 136
    .line 137
    if-eqz p2, :cond_8

    .line 138
    .line 139
    iget-object p1, p1, Lׅ/mv0;->К:Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 140
    .line 141
    if-eqz p1, :cond_8

    .line 142
    .line 143
    invoke-virtual {p3}, Lׅ/m40;->В()Z

    .line 144
    .line 145
    .line 146
    move-result p2

    .line 147
    if-nez p2, :cond_6

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_6
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 151
    .line 152
    invoke-virtual {p2, p3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    if-nez p2, :cond_8

    .line 157
    .line 158
    iget-boolean p2, p3, Lׅ/m40;->H:Z

    .line 159
    .line 160
    if-eqz p2, :cond_8

    .line 161
    .line 162
    invoke-virtual {p1, p3}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->x1(Lׅ/m40;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_7
    check-cast p2, Landroid/view/ViewGroup;

    .line 167
    .line 168
    const p1, 0x7f0d01f0

    .line 169
    .line 170
    .line 171
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    check-cast p1, Landroid/widget/CheckBox;

    .line 176
    .line 177
    invoke-virtual {p1}, Landroid/view/View;->performClick()Z

    .line 178
    .line 179
    .line 180
    :cond_8
    :goto_3
    return-void
.end method
