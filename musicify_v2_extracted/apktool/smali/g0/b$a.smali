.class public final Lg0/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lg0/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lg0/b$b;

.field public final b:LSa/q;

.field public final c:LK/x;

.field public final d:Landroid/view/View;


# direct methods
.method public constructor <init>(Lg0/b$b;LSa/q;LK/x;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/b$a;->a:Lg0/b$b;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/b$a;->b:LSa/q;

    .line 7
    .line 8
    iput-object p3, p0, Lg0/b$a;->c:LK/x;

    .line 9
    .line 10
    iput-object p4, p0, Lg0/b$a;->d:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()LU0/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lg0/b$a;->c:LK/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK/x;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU0/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public final b(Landroid/view/Menu;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lg0/b$a;->d(Landroid/view/Menu;)Z

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Landroid/view/Menu;->size()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-lez p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final c(Landroid/view/Menu;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lg0/b$a;->d(Landroid/view/Menu;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final d(Landroid/view/Menu;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lg0/b$a;->b:LSa/q;

    .line 6
    .line 7
    invoke-virtual {v2}, LSa/q;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Le0/c;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    return v4

    .line 22
    :cond_0
    invoke-interface {v1}, Landroid/view/Menu;->clear()V

    .line 23
    .line 24
    .line 25
    iget-object v2, v2, Le0/c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v3, v2

    .line 28
    check-cast v3, Ljava/util/Collection;

    .line 29
    .line 30
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v5, 0x1

    .line 35
    move v6, v4

    .line 36
    move v7, v5

    .line 37
    move v8, v7

    .line 38
    :goto_0
    if-ge v6, v3, :cond_a

    .line 39
    .line 40
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    check-cast v9, Le0/b;

    .line 45
    .line 46
    instance-of v10, v9, Le0/d;

    .line 47
    .line 48
    const/4 v11, 0x2

    .line 49
    if-eqz v10, :cond_1

    .line 50
    .line 51
    add-int/lit8 v10, v7, 0x1

    .line 52
    .line 53
    move-object v12, v9

    .line 54
    check-cast v12, Le0/d;

    .line 55
    .line 56
    iget-object v12, v12, Le0/d;->b:Ljava/lang/String;

    .line 57
    .line 58
    invoke-interface {v1, v8, v7, v7, v12}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    invoke-interface {v7, v11}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 63
    .line 64
    .line 65
    new-instance v11, Lg0/a;

    .line 66
    .line 67
    check-cast v9, Le0/d;

    .line 68
    .line 69
    invoke-direct {v11, v9, v0}, Lg0/a;-><init>(Le0/d;Lg0/b$a;)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v7, v11}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 73
    .line 74
    .line 75
    :goto_1
    move v7, v10

    .line 76
    goto/16 :goto_5

    .line 77
    .line 78
    :cond_1
    instance-of v10, v9, Le0/h;

    .line 79
    .line 80
    if-eqz v10, :cond_8

    .line 81
    .line 82
    add-int/lit8 v10, v7, 0x1

    .line 83
    .line 84
    iget-object v12, v0, Lg0/b$a;->d:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v12

    .line 90
    check-cast v9, Le0/h;

    .line 91
    .line 92
    iget-object v13, v9, Le0/h;->b:Landroid/view/textclassifier/TextClassification;

    .line 93
    .line 94
    iget v9, v9, Le0/h;->c:I

    .line 95
    .line 96
    const v14, 0x1020041

    .line 97
    .line 98
    .line 99
    if-gez v9, :cond_2

    .line 100
    .line 101
    invoke-virtual {v13}, Landroid/view/textclassifier/TextClassification;->getLabel()Ljava/lang/CharSequence;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-interface {v1, v14, v14, v7, v9}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-interface {v7, v11}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v13}, Landroid/view/textclassifier/TextClassification;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    invoke-interface {v7, v9}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 117
    .line 118
    .line 119
    new-instance v9, Lg0/C;

    .line 120
    .line 121
    invoke-direct {v9, v12, v13}, Lg0/C;-><init>(Landroid/content/Context;Landroid/view/textclassifier/TextClassification;)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v7, v9}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    if-nez v9, :cond_3

    .line 129
    .line 130
    move v15, v5

    .line 131
    goto :goto_2

    .line 132
    :cond_3
    move v15, v4

    .line 133
    :goto_2
    invoke-virtual {v13}, Landroid/view/textclassifier/TextClassification;->getActions()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    invoke-interface {v13, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    check-cast v9, Landroid/app/RemoteAction;

    .line 142
    .line 143
    if-eqz v15, :cond_4

    .line 144
    .line 145
    move v13, v14

    .line 146
    goto :goto_3

    .line 147
    :cond_4
    move v13, v4

    .line 148
    :goto_3
    invoke-virtual {v9}, Landroid/app/RemoteAction;->getTitle()Ljava/lang/CharSequence;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-interface {v1, v14, v13, v7, v4}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-eqz v15, :cond_5

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_5
    const/4 v11, 0x0

    .line 160
    :goto_4
    invoke-interface {v4, v11}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 161
    .line 162
    .line 163
    if-nez v15, :cond_6

    .line 164
    .line 165
    invoke-virtual {v9}, Landroid/app/RemoteAction;->shouldShowIcon()Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-eqz v7, :cond_7

    .line 170
    .line 171
    :cond_6
    invoke-virtual {v9}, Landroid/app/RemoteAction;->getIcon()Landroid/graphics/drawable/Icon;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-virtual {v7, v12}, Landroid/graphics/drawable/Icon;->loadDrawable(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-interface {v4, v7}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    .line 180
    .line 181
    .line 182
    :cond_7
    new-instance v7, Lg0/D;

    .line 183
    .line 184
    invoke-direct {v7, v9}, Lg0/D;-><init>(Landroid/app/RemoteAction;)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v4, v7}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 188
    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_8
    instance-of v4, v9, Le0/f;

    .line 192
    .line 193
    if-eqz v4, :cond_9

    .line 194
    .line 195
    add-int/lit8 v8, v8, 0x1

    .line 196
    .line 197
    :cond_9
    :goto_5
    add-int/lit8 v6, v6, 0x1

    .line 198
    .line 199
    const/4 v4, 0x0

    .line 200
    goto/16 :goto_0

    .line 201
    .line 202
    :cond_a
    return v5
.end method

.method public final onDestroyActionMode()V
    .locals 0

    .line 1
    iget-object p0, p0, Lg0/b$a;->a:Lg0/b$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lg0/b$b;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
