.class public abstract Lׅ/f60;
.super Lׅ/jn;
.source "_"

# interfaces
.implements Lׅ/j2;
.implements Lׅ/k2;


# instance fields
.field public final d:Lׅ/z4;

.field public final e:Lׅ/bk0;

.field public f:Z

.field public g:Z

.field public h:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lׅ/jn;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/e60;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/e60;-><init>(Lׅ/f60;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lׅ/z4;

    .line 10
    .line 11
    const/16 v2, 0x19

    .line 12
    .line 13
    invoke-direct {v1, v2, v0}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 17
    .line 18
    new-instance v0, Lׅ/bk0;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lׅ/bk0;-><init>(Lׅ/zj0;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lׅ/f60;->h:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Lׅ/jn;->getSavedStateRegistry()Lׅ/dl1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lׅ/an;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-direct {v1, v2, p0}, Lׅ/an;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const-string v2, "android:support:lifecycle"

    .line 39
    .line 40
    invoke-virtual {v0, v2, v1}, Lׅ/dl1;->А(Ljava/lang/String;Lׅ/cl1;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Lׅ/d60;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, p0, v1}, Lׅ/d60;-><init>(Lׅ/f60;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lׅ/jn;->addOnConfigurationChangedListener(Lׅ/bo;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, Lׅ/d60;

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    invoke-direct {v0, p0, v1}, Lׅ/d60;-><init>(Lׅ/f60;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lׅ/jn;->addOnNewIntentListener(Lׅ/bo;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Lׅ/bn;

    .line 62
    .line 63
    invoke-direct {v0, p0, v1}, Lׅ/bn;-><init>(Lׅ/jn;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lׅ/jn;->addOnContextAvailableListener(Lׅ/ry0;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static B(Landroidx/fragment/app/A;)Z
    .locals 5

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/A;->А:Lׅ/p01;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/p01;->H()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroidx/fragment/app/B;

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/B;->getHost()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1}, Landroidx/fragment/app/B;->getChildFragmentManager()Landroidx/fragment/app/A;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2}, Lׅ/f60;->B(Landroidx/fragment/app/A;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    or-int/2addr v0, v2

    .line 42
    :cond_2
    iget-object v2, v1, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 43
    .line 44
    sget-object v3, Lׅ/sj0;->x:Lׅ/sj0;

    .line 45
    .line 46
    const/4 v4, 0x1

    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v2}, Lׅ/p70;->B()V

    .line 50
    .line 51
    .line 52
    iget-object v2, v2, Lׅ/p70;->x:Lׅ/bk0;

    .line 53
    .line 54
    iget-object v2, v2, Lׅ/bk0;->А:Lׅ/sj0;

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-ltz v2, :cond_3

    .line 61
    .line 62
    iget-object v0, v1, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 63
    .line 64
    iget-object v0, v0, Lׅ/p70;->x:Lׅ/bk0;

    .line 65
    .line 66
    invoke-virtual {v0}, Lׅ/bk0;->X()V

    .line 67
    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    :cond_3
    iget-object v2, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 71
    .line 72
    iget-object v2, v2, Lׅ/bk0;->А:Lׅ/sj0;

    .line 73
    .line 74
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-ltz v2, :cond_0

    .line 79
    .line 80
    iget-object v0, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 81
    .line 82
    invoke-virtual {v0}, Lׅ/bk0;->X()V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    return v0
.end method


# virtual methods
.method public dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    if-eqz p4, :cond_5

    .line 5
    .line 6
    array-length v0, p4

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    aget-object v0, p4, v0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    sparse-switch v1, :sswitch_data_0

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :sswitch_0
    const-string v1, "--autofill"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/16 v1, 0x1a

    .line 33
    .line 34
    if-lt v0, v1, :cond_5

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :sswitch_1
    const-string v1, "--contentcapture"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    const/16 v1, 0x1d

    .line 49
    .line 50
    if-lt v0, v1, :cond_5

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :sswitch_2
    const-string v1, "--list-dumpables"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :sswitch_3
    const-string v1, "--dump-dumpable"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 72
    .line 73
    const/16 v1, 0x21

    .line 74
    .line 75
    if-lt v0, v1, :cond_5

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :sswitch_4
    const-string v1, "--translation"

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 88
    .line 89
    const/16 v1, 0x1f

    .line 90
    .line 91
    if-lt v0, v1, :cond_5

    .line 92
    .line 93
    :goto_0
    return-void

    .line 94
    :cond_5
    :goto_1
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string v0, "Local FragmentActivity "

    .line 98
    .line 99
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string v0, " State:"

    .line 114
    .line 115
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v1, "  "

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    const-string v1, "mCreated="

    .line 139
    .line 140
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iget-boolean v1, p0, Lׅ/f60;->f:Z

    .line 144
    .line 145
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 146
    .line 147
    .line 148
    const-string v1, " mResumed="

    .line 149
    .line 150
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    iget-boolean v1, p0, Lׅ/f60;->g:Z

    .line 154
    .line 155
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 156
    .line 157
    .line 158
    const-string v1, " mStopped="

    .line 159
    .line 160
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget-boolean v1, p0, Lׅ/f60;->h:Z

    .line 164
    .line 165
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_6

    .line 173
    .line 174
    invoke-static {p0}, Lׅ/dm0;->В(Lׅ/zj0;)Lׅ/fm0;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v1, v0, p3}, Lׅ/fm0;->B(Ljava/lang/String;Ljava/io/PrintWriter;)V

    .line 179
    .line 180
    .line 181
    :cond_6
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 182
    .line 183
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v0, Lׅ/e60;

    .line 186
    .line 187
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 188
    .line 189
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/A;->o(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :sswitch_data_0
    .sparse-switch
        -0x2673d6ef -> :sswitch_4
        0x5fd0f67 -> :sswitch_3
        0x1c2b8816 -> :sswitch_2
        0x4519f64d -> :sswitch_1
        0x56b9c952 -> :sswitch_0
    .end sparse-switch
.end method

.method public getSupportFragmentManager()Landroidx/fragment/app/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/e60;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 8
    .line 9
    return-object v0
.end method

.method public getSupportLoaderManager()Lׅ/dm0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0}, Lׅ/dm0;->В(Lׅ/zj0;)Lׅ/fm0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/z4;->о()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lׅ/jn;->onActivityResult(IILandroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAttachFragment(Landroidx/fragment/app/B;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lׅ/jn;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 5
    .line 6
    sget-object v0, Lׅ/rj0;->ON_CREATE:Lׅ/rj0;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 12
    .line 13
    iget-object p1, p1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Lׅ/e60;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/e60;->f:Lׅ/s60;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p1, Landroidx/fragment/app/A;->i:Z

    .line 21
    .line 22
    iput-boolean v0, p1, Landroidx/fragment/app/A;->j:Z

    .line 23
    .line 24
    iget-object v1, p1, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 25
    .line 26
    iput-boolean v0, v1, Lׅ/u60;->X:Z

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-virtual {p1, v0}, Landroidx/fragment/app/A;->о(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    check-cast v0, Lׅ/e60;

    .line 3
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/A;->Х:Lׅ/i60;

    .line 5
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/i60;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 6
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 2

    .line 7
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 8
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    check-cast v0, Lׅ/e60;

    .line 9
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 10
    iget-object v0, v0, Landroidx/fragment/app/A;->Х:Lׅ/i60;

    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1, p1, p2, p3}, Lׅ/i60;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 12
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/e60;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/A;->K()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 16
    .line 17
    sget-object v1, Lׅ/rj0;->ON_DESTROY:Lׅ/rj0;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/jn;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p2, 0x6

    .line 10
    if-ne p1, p2, :cond_1

    .line 11
    .line 12
    iget-object p1, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 13
    .line 14
    iget-object p1, p1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lׅ/e60;

    .line 17
    .line 18
    iget-object p1, p1, Lׅ/e60;->f:Lׅ/s60;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroidx/fragment/app/A;->у()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lׅ/f60;->g:Z

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lׅ/e60;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    invoke-virtual {v0, v1}, Landroidx/fragment/app/A;->о(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 20
    .line 21
    sget-object v1, Lׅ/rj0;->ON_PAUSE:Lׅ/rj0;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onPostResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 5
    .line 6
    sget-object v1, Lׅ/rj0;->ON_RESUME:Lׅ/rj0;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/e60;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-boolean v1, v0, Landroidx/fragment/app/A;->i:Z

    .line 21
    .line 22
    iput-boolean v1, v0, Landroidx/fragment/app/A;->j:Z

    .line 23
    .line 24
    iget-object v2, v0, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 25
    .line 26
    iput-boolean v1, v2, Lׅ/u60;->X:Z

    .line 27
    .line 28
    const/4 v1, 0x7

    .line 29
    invoke-virtual {v0, v1}, Landroidx/fragment/app/A;->о(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/z4;->о()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lׅ/jn;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/z4;->о()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Lׅ/f60;->g:Z

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/e60;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroidx/fragment/app/A;->с(Z)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onStart()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/z4;->о()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/e60;

    .line 9
    .line 10
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, p0, Lׅ/f60;->h:Z

    .line 15
    .line 16
    iget-boolean v2, p0, Lׅ/f60;->f:Z

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iput-boolean v3, p0, Lׅ/f60;->f:Z

    .line 22
    .line 23
    iget-object v2, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 24
    .line 25
    iput-boolean v1, v2, Landroidx/fragment/app/A;->i:Z

    .line 26
    .line 27
    iput-boolean v1, v2, Landroidx/fragment/app/A;->j:Z

    .line 28
    .line 29
    iget-object v4, v2, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 30
    .line 31
    iput-boolean v1, v4, Lׅ/u60;->X:Z

    .line 32
    .line 33
    const/4 v4, 0x4

    .line 34
    invoke-virtual {v2, v4}, Landroidx/fragment/app/A;->о(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v2, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroidx/fragment/app/A;->с(Z)Z

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 43
    .line 44
    sget-object v3, Lׅ/rj0;->ON_START:Lׅ/rj0;

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, v0, Lׅ/e60;->f:Lׅ/s60;

    .line 50
    .line 51
    iput-boolean v1, v0, Landroidx/fragment/app/A;->i:Z

    .line 52
    .line 53
    iput-boolean v1, v0, Landroidx/fragment/app/A;->j:Z

    .line 54
    .line 55
    iget-object v2, v0, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 56
    .line 57
    iput-boolean v1, v2, Lׅ/u60;->X:Z

    .line 58
    .line 59
    const/4 v1, 0x5

    .line 60
    invoke-virtual {v0, v1}, Landroidx/fragment/app/A;->о(I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public onStateNotSaved()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/z4;->о()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lׅ/f60;->h:Z

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lׅ/f60;->B(Landroidx/fragment/app/A;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/f60;->d:Lׅ/z4;

    .line 18
    .line 19
    iget-object v1, v1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lׅ/e60;

    .line 22
    .line 23
    iget-object v1, v1, Lׅ/e60;->f:Lׅ/s60;

    .line 24
    .line 25
    iput-boolean v0, v1, Landroidx/fragment/app/A;->j:Z

    .line 26
    .line 27
    iget-object v2, v1, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 28
    .line 29
    iput-boolean v0, v2, Lׅ/u60;->X:Z

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    invoke-virtual {v1, v0}, Landroidx/fragment/app/A;->о(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lׅ/f60;->e:Lׅ/bk0;

    .line 36
    .line 37
    sget-object v1, Lׅ/rj0;->ON_STOP:Lׅ/rj0;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public setEnterSharedElementCallback(Lׅ/nt1;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public setExitSharedElementCallback(Lׅ/nt1;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public startActivityFromFragment(Landroidx/fragment/app/B;Landroid/content/Intent;I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lׅ/f60;->startActivityFromFragment(Landroidx/fragment/app/B;Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public startActivityFromFragment(Landroidx/fragment/app/B;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1

    const/4 v0, -0x1

    if-ne p3, v0, :cond_0

    .line 1
    invoke-virtual {p0, p2, v0, p4}, Lׅ/jn;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1, p2, p3, p4}, Landroidx/fragment/app/B;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public startIntentSenderFromFragment(Landroidx/fragment/app/B;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p2

    .line 6
    move v3, p3

    .line 7
    move-object v4, p4

    .line 8
    move v5, p5

    .line 9
    move v6, p6

    .line 10
    move/from16 v7, p7

    .line 11
    .line 12
    move-object/from16 v8, p8

    .line 13
    .line 14
    invoke-virtual/range {v1 .. v8}, Lׅ/jn;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual/range {p1 .. p8}, Landroidx/fragment/app/B;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public supportFinishAfterTransition()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finishAfterTransition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public supportInvalidateOptionsMenu()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lׅ/jn;->invalidateMenu()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public supportPostponeEnterTransition()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->postponeEnterTransition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public supportStartPostponedEnterTransition()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->startPostponedEnterTransition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final validateRequestPermissionsRequestCode(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method
