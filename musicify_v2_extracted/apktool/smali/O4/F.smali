.class public final LO4/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/F$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LR4/e;

.field public final c:Landroid/content/Intent;

.field public final d:LO4/H;

.field public final e:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LO4/w;)V
    .locals 4

    .line 1
    const-string v0, "navController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LO4/w;->a:Landroid/content/Context;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LO4/F;->a:Landroid/content/Context;

    .line 12
    .line 13
    new-instance v1, LR4/e;

    .line 14
    .line 15
    invoke-direct {v1, v0}, LR4/e;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, LO4/F;->b:LR4/e;

    .line 19
    .line 20
    new-instance v1, LI/Y0;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v1, v2}, LI/Y0;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v1, v0}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, LI/Z0;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-direct {v2, v3}, LI/Z0;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1, v2}, LFj/t;->I(LFj/i;Loi/l;)LFj/e;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1}, LFj/t;->E(LFj/i;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/app/Activity;

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    new-instance v2, Landroid/content/Intent;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    new-instance v2, Landroid/content/Intent;

    .line 73
    .line 74
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 75
    .line 76
    .line 77
    :cond_1
    :goto_0
    const v0, 0x10008000

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    iput-object v2, p0, LO4/F;->c:Landroid/content/Intent;

    .line 84
    .line 85
    new-instance v0, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, LO4/F;->e:Ljava/util/ArrayList;

    .line 91
    .line 92
    iget-object p1, p1, LO4/w;->b:LR4/m;

    .line 93
    .line 94
    invoke-virtual {p1}, LR4/m;->g()LO4/H;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, LO4/F;->d:LO4/H;

    .line 99
    .line 100
    return-void
.end method


# virtual methods
.method public final a()Lk2/x;
    .locals 10

    .line 1
    iget-object v0, p0, LO4/F;->d:LO4/H;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget-object v1, p0, LO4/F;->e:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_5

    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    const/4 v6, 0x0

    .line 33
    if-eqz v5, :cond_2

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, LO4/F$a;

    .line 40
    .line 41
    iget v7, v5, LO4/F$a;->a:I

    .line 42
    .line 43
    invoke-virtual {p0, v7}, LO4/F;->b(I)LO4/G;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    if-eqz v8, :cond_1

    .line 48
    .line 49
    invoke-virtual {v8, v4}, LO4/G;->e(LO4/G;)[I

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    array-length v7, v4

    .line 54
    :goto_1
    if-ge v6, v7, :cond_0

    .line 55
    .line 56
    aget v9, v4, v6

    .line 57
    .line 58
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    iget-object v9, v5, LO4/F$a;->b:Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    add-int/lit8 v6, v6, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    move-object v4, v8

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    sget v1, LO4/G;->f:I

    .line 76
    .line 77
    iget-object p0, p0, LO4/F;->b:LR4/e;

    .line 78
    .line 79
    invoke-static {p0, v7}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 84
    .line 85
    new-instance v2, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v3, "Navigation destination "

    .line 88
    .line 89
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string p0, " cannot be found in the navigation graph "

    .line 96
    .line 97
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v1

    .line 111
    :cond_2
    invoke-static {v2}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-object v1, p0, LO4/F;->c:Landroid/content/Intent;

    .line 116
    .line 117
    const-string v2, "android-support-nav:controller:deepLinkIds"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    const-string v0, "android-support-nav:controller:deepLinkArgs"

    .line 123
    .line 124
    invoke-virtual {v1, v0, v3}, Landroid/content/Intent;->putParcelableArrayListExtra(Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;

    .line 125
    .line 126
    .line 127
    new-instance v0, Lk2/x;

    .line 128
    .line 129
    iget-object p0, p0, LO4/F;->a:Landroid/content/Context;

    .line 130
    .line 131
    invoke-direct {v0, p0}, Lk2/x;-><init>(Landroid/content/Context;)V

    .line 132
    .line 133
    .line 134
    new-instance p0, Landroid/content/Intent;

    .line 135
    .line 136
    invoke-direct {p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, p0}, Lk2/x;->d(Landroid/content/Intent;)V

    .line 140
    .line 141
    .line 142
    iget-object p0, v0, Lk2/x;->a:Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    :goto_2
    if-ge v6, v2, :cond_4

    .line 149
    .line 150
    invoke-virtual {p0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Landroid/content/Intent;

    .line 155
    .line 156
    if-eqz v3, :cond_3

    .line 157
    .line 158
    const-string v4, "android-support-nav:controller:deepLinkIntent"

    .line 159
    .line 160
    invoke-virtual {v3, v4, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 161
    .line 162
    .line 163
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_4
    return-object v0

    .line 167
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 168
    .line 169
    const-string v0, "You must call setDestination() or addDestination() before constructing the deep link"

    .line 170
    .line 171
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw p0

    .line 175
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 176
    .line 177
    const-string v0, "You must call setGraph() before constructing the deep link"

    .line 178
    .line 179
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw p0
.end method

.method public final b(I)LO4/G;
    .locals 3

    .line 1
    new-instance v0, Lbi/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lbi/l;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO4/F;->d:LO4/H;

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {v0}, Lbi/l;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, Lbi/l;->removeFirst()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, LO4/G;

    .line 25
    .line 26
    iget-object v1, p0, LO4/G;->b:LR4/o;

    .line 27
    .line 28
    iget v1, v1, LR4/o;->e:I

    .line 29
    .line 30
    if-ne v1, p1, :cond_1

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    instance-of v1, p0, LO4/H;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    check-cast p0, LO4/H;

    .line 38
    .line 39
    invoke-virtual {p0}, LO4/H;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :goto_0
    move-object v1, p0

    .line 44
    check-cast v1, LR4/p;

    .line 45
    .line 46
    invoke-virtual {v1}, LR4/p;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-virtual {v1}, LR4/p;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, LO4/G;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 p0, 0x0

    .line 63
    return-object p0
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, LO4/F;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LO4/F$a;

    .line 18
    .line 19
    iget v1, v1, LO4/F$a;->a:I

    .line 20
    .line 21
    invoke-virtual {p0, v1}, LO4/F;->b(I)LO4/G;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget v0, LO4/G;->f:I

    .line 29
    .line 30
    iget-object v0, p0, LO4/F;->b:LR4/e;

    .line 31
    .line 32
    invoke-static {v0, v1}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 37
    .line 38
    const-string v2, "Navigation destination "

    .line 39
    .line 40
    const-string v3, " cannot be found in the navigation graph "

    .line 41
    .line 42
    invoke-static {v2, v0, v3}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object p0, p0, LO4/F;->d:LO4/H;

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v1

    .line 59
    :cond_1
    return-void
.end method
