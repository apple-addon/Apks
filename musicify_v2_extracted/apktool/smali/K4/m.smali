.class public final LK4/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/B$b;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:LK4/g$d;


# direct methods
.method public constructor <init>(LK4/g$d;LK4/B$b;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/m;->d:LK4/g$d;

    .line 5
    .line 6
    iput-object p2, p0, LK4/m;->a:LK4/B$b;

    .line 7
    .line 8
    iput-object p3, p0, LK4/m;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LK4/m;->c:Landroid/os/Bundle;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, LK4/m;->d:LK4/g$d;

    .line 4
    .line 5
    iget-object v3, v2, LK4/g$d;->d:LK4/g;

    .line 6
    .line 7
    iget-object v3, v3, LK4/g;->e:LF/a;

    .line 8
    .line 9
    iget v4, v3, LF/b0;->c:I

    .line 10
    .line 11
    if-ge v1, v4, :cond_a

    .line 12
    .line 13
    invoke-virtual {v3, v1}, LF/b0;->l(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, LK4/g$c;

    .line 18
    .line 19
    iget-object v4, v3, LK4/g$c;->d:LK4/B$b;

    .line 20
    .line 21
    iget-object v5, p0, LK4/m;->a:LK4/B$b;

    .line 22
    .line 23
    invoke-virtual {v4, v5}, LK4/B$b;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_9

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object v4, v3, LK4/g$c;->f:Ljava/util/HashMap;

    .line 33
    .line 34
    iget-object v5, p0, LK4/m;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/util/List;

    .line 41
    .line 42
    if-eqz v4, :cond_9

    .line 43
    .line 44
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    :cond_0
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_9

    .line 53
    .line 54
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Lw2/b;

    .line 59
    .line 60
    iget-object v7, v6, Lw2/b;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v7, Landroid/os/Bundle;

    .line 63
    .line 64
    iget-object v8, p0, LK4/m;->c:Landroid/os/Bundle;

    .line 65
    .line 66
    const-string v9, "android.media.browse.extra.PAGE"

    .line 67
    .line 68
    const/4 v10, -0x1

    .line 69
    if-nez v8, :cond_1

    .line 70
    .line 71
    move v11, v10

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    invoke-virtual {v8, v9, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    :goto_2
    if-nez v7, :cond_2

    .line 78
    .line 79
    move v9, v10

    .line 80
    goto :goto_3

    .line 81
    :cond_2
    invoke-virtual {v7, v9, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    :goto_3
    const-string v12, "android.media.browse.extra.PAGE_SIZE"

    .line 86
    .line 87
    if-nez v8, :cond_3

    .line 88
    .line 89
    move v13, v10

    .line 90
    goto :goto_4

    .line 91
    :cond_3
    invoke-virtual {v8, v12, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 92
    .line 93
    .line 94
    move-result v13

    .line 95
    :goto_4
    if-nez v7, :cond_4

    .line 96
    .line 97
    move v7, v10

    .line 98
    goto :goto_5

    .line 99
    :cond_4
    invoke-virtual {v7, v12, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    :goto_5
    const v12, 0x7fffffff

    .line 104
    .line 105
    .line 106
    if-eq v11, v10, :cond_6

    .line 107
    .line 108
    if-ne v13, v10, :cond_5

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_5
    mul-int/2addr v11, v13

    .line 112
    add-int/2addr v13, v11

    .line 113
    add-int/lit8 v13, v13, -0x1

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_6
    :goto_6
    move v11, v0

    .line 117
    move v13, v12

    .line 118
    :goto_7
    if-eq v9, v10, :cond_8

    .line 119
    .line 120
    if-ne v7, v10, :cond_7

    .line 121
    .line 122
    goto :goto_8

    .line 123
    :cond_7
    mul-int/2addr v9, v7

    .line 124
    add-int/2addr v7, v9

    .line 125
    add-int/lit8 v12, v7, -0x1

    .line 126
    .line 127
    goto :goto_9

    .line 128
    :cond_8
    :goto_8
    move v9, v0

    .line 129
    :goto_9
    if-lt v13, v9, :cond_0

    .line 130
    .line 131
    if-lt v12, v11, :cond_0

    .line 132
    .line 133
    iget-object v6, v6, Lw2/b;->b:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v6, Landroid/os/Bundle;

    .line 136
    .line 137
    iget-object v7, v2, LK4/g$d;->d:LK4/g;

    .line 138
    .line 139
    invoke-virtual {v7, v5, v3, v6, v8}, LK4/g;->j(Ljava/lang/String;LK4/g$c;Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 144
    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_a
    return-void
.end method
