.class public Landroidx/fragment/app/t;
.super Le/i;
.source "MusicApp"

# interfaces
.implements Lk2/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/t$a;
    }
.end annotation


# static fields
.field public static final synthetic b0:I


# instance fields
.field public final W:Landroidx/fragment/app/w;

.field public final X:Landroidx/lifecycle/D;

.field public Y:Z

.field public Z:Z

.field public a0:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Le/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/fragment/app/t$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Landroidx/fragment/app/t$a;-><init>(Landroidx/fragment/app/t;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Landroidx/fragment/app/w;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Landroidx/fragment/app/w;-><init>(Landroidx/fragment/app/t$a;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 15
    .line 16
    new-instance v0, Landroidx/lifecycle/D;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Landroidx/fragment/app/t;->a0:Z

    .line 25
    .line 26
    iget-object v0, p0, Le/i;->d:Lk5/d;

    .line 27
    .line 28
    iget-object v0, v0, Lk5/d;->b:Lk5/c;

    .line 29
    .line 30
    new-instance v1, Landroidx/fragment/app/p;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Landroidx/fragment/app/p;-><init>(Landroidx/fragment/app/t;)V

    .line 33
    .line 34
    .line 35
    const-string v2, "android:support:lifecycle"

    .line 36
    .line 37
    invoke-virtual {v0, v2, v1}, Lk5/c;->c(Ljava/lang/String;Lk5/c$b;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Landroidx/fragment/app/q;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-direct {v0, p0, v1}, Landroidx/fragment/app/q;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Le/i;->F(Lw2/a;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Landroidx/fragment/app/r;

    .line 50
    .line 51
    invoke-direct {v0, p0, v1}, Landroidx/fragment/app/r;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Le/i;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    new-instance v0, Landroidx/fragment/app/s;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Landroidx/fragment/app/s;-><init>(Landroidx/fragment/app/t;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Le/i;->J(Lg/b;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static N(Landroidx/fragment/app/G;Landroidx/lifecycle/u$b;)Z
    .locals 5

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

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
    check-cast v1, Landroidx/fragment/app/o;

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getHost()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2, p1}, Landroidx/fragment/app/t;->N(Landroidx/fragment/app/G;Landroidx/lifecycle/u$b;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    or-int/2addr v0, v2

    .line 42
    :cond_2
    iget-object v2, v1, Landroidx/fragment/app/o;->mViewLifecycleOwner:Landroidx/fragment/app/Z;

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    invoke-virtual {v2}, Landroidx/fragment/app/Z;->b()V

    .line 48
    .line 49
    .line 50
    iget-object v2, v2, Landroidx/fragment/app/Z;->e:Landroidx/lifecycle/D;

    .line 51
    .line 52
    iget-object v2, v2, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 53
    .line 54
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 55
    .line 56
    invoke-virtual {v2, v4}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    iget-object v0, v1, Landroidx/fragment/app/o;->mViewLifecycleOwner:Landroidx/fragment/app/Z;

    .line 63
    .line 64
    iget-object v0, v0, Landroidx/fragment/app/Z;->e:Landroidx/lifecycle/D;

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 67
    .line 68
    .line 69
    move v0, v3

    .line 70
    :cond_3
    iget-object v2, v1, Landroidx/fragment/app/o;->mLifecycleRegistry:Landroidx/lifecycle/D;

    .line 71
    .line 72
    iget-object v2, v2, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 73
    .line 74
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 75
    .line 76
    invoke-virtual {v2, v4}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_0

    .line 81
    .line 82
    iget-object v0, v1, Landroidx/fragment/app/o;->mLifecycleRegistry:Landroidx/lifecycle/D;

    .line 83
    .line 84
    invoke-virtual {v0, p1}, Landroidx/lifecycle/D;->i(Landroidx/lifecycle/u$b;)V

    .line 85
    .line 86
    .line 87
    move v0, v3

    .line 88
    goto :goto_0

    .line 89
    :cond_4
    return v0
.end method


# virtual methods
.method public final M()Landroidx/fragment/app/H;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 6
    .line 7
    return-object p0
.end method

.method public final dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    if-eqz p4, :cond_4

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
    if-nez v0, :cond_3

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :sswitch_1
    const-string v1, "--contentcapture"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :sswitch_2
    const-string v1, "--list-dumpables"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :sswitch_3
    const-string v1, "--dump-dumpable"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 58
    .line 59
    const/16 v1, 0x21

    .line 60
    .line 61
    if-lt v0, v1, :cond_4

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :sswitch_4
    const-string v1, "--translation"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 74
    .line 75
    const/16 v1, 0x1f

    .line 76
    .line 77
    if-lt v0, v1, :cond_4

    .line 78
    .line 79
    :cond_3
    :goto_0
    return-void

    .line 80
    :cond_4
    :goto_1
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v0, "Local FragmentActivity "

    .line 84
    .line 85
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v0, " State:"

    .line 100
    .line 101
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v1, "  "

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const-string v1, "mCreated="

    .line 125
    .line 126
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-boolean v1, p0, Landroidx/fragment/app/t;->Y:Z

    .line 130
    .line 131
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 132
    .line 133
    .line 134
    const-string v1, " mResumed="

    .line 135
    .line 136
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-boolean v1, p0, Landroidx/fragment/app/t;->Z:Z

    .line 140
    .line 141
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 142
    .line 143
    .line 144
    const-string v1, " mStopped="

    .line 145
    .line 146
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-boolean v1, p0, Landroidx/fragment/app/t;->a0:Z

    .line 150
    .line 151
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    if-eqz v1, :cond_5

    .line 159
    .line 160
    invoke-static {p0}, Landroidx/loader/app/a;->a(Landroidx/lifecycle/C;)Landroidx/loader/app/LoaderManagerImpl;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v1, v0, p2, p3, p4}, Landroidx/loader/app/LoaderManagerImpl;->b(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_5
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 168
    .line 169
    iget-object p0, p0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 170
    .line 171
    iget-object p0, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 172
    .line 173
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/fragment/app/G;->v(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :sswitch_data_0
    .sparse-switch
        -0x2673d6ef -> :sswitch_4
        0x5fd0f67 -> :sswitch_3
        0x1c2b8816 -> :sswitch_2
        0x4519f64d -> :sswitch_1
        0x56b9c952 -> :sswitch_0
    .end sparse-switch
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Le/i;->onActivityResult(IILandroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Le/i;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 5
    .line 6
    sget-object v0, Landroidx/lifecycle/u$a;->ON_CREATE:Landroidx/lifecycle/u$a;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Landroidx/fragment/app/G;->G:Z

    .line 19
    .line 20
    iput-boolean p1, p0, Landroidx/fragment/app/G;->H:Z

    .line 21
    .line 22
    iget-object v0, p0, Landroidx/fragment/app/G;->N:Landroidx/fragment/app/J;

    .line 23
    .line 24
    iput-boolean p1, v0, Landroidx/fragment/app/J;->f:Z

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    invoke-virtual {p0, p1}, Landroidx/fragment/app/G;->u(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    iget-object v0, v0, Landroidx/fragment/app/G;->f:Landroidx/fragment/app/z;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/z;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 2

    .line 5
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 6
    iget-object v0, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    iget-object v0, v0, Landroidx/fragment/app/G;->f:Landroidx/fragment/app/z;

    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1, p1, p2, p3}, Landroidx/fragment/app/z;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    .line 8
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 5
    .line 6
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 7
    .line 8
    iget-object v0, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/G;->l()V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 14
    .line 15
    sget-object v0, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Le/i;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 v0, 0x6

    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 13
    .line 14
    iget-object p0, p0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 15
    .line 16
    iget-object p0, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroidx/fragment/app/G;->j(Landroid/view/MenuItem;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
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
    iput-boolean v0, p0, Landroidx/fragment/app/t;->Z:Z

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 8
    .line 9
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    iget-object v0, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->u(I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 18
    .line 19
    sget-object v0, Landroidx/lifecycle/u$a;->ON_PAUSE:Landroidx/lifecycle/u$a;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onPostResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/u$a;->ON_RESUME:Landroidx/lifecycle/u$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Landroidx/fragment/app/G;->G:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Landroidx/fragment/app/G;->H:Z

    .line 21
    .line 22
    iget-object v1, p0, Landroidx/fragment/app/G;->N:Landroidx/fragment/app/J;

    .line 23
    .line 24
    iput-boolean v0, v1, Landroidx/fragment/app/J;->f:Z

    .line 25
    .line 26
    const/4 v0, 0x7

    .line 27
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->u(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Le/i;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, Landroidx/fragment/app/t;->Z:Z

    .line 11
    .line 12
    iget-object p0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 13
    .line 14
    iget-object p0, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroidx/fragment/app/G;->y(Z)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onStart()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, p0, Landroidx/fragment/app/t;->a0:Z

    .line 11
    .line 12
    iget-boolean v2, p0, Landroidx/fragment/app/t;->Y:Z

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    iput-boolean v3, p0, Landroidx/fragment/app/t;->Y:Z

    .line 20
    .line 21
    iget-object v2, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 22
    .line 23
    iput-boolean v1, v2, Landroidx/fragment/app/G;->G:Z

    .line 24
    .line 25
    iput-boolean v1, v2, Landroidx/fragment/app/G;->H:Z

    .line 26
    .line 27
    iget-object v4, v2, Landroidx/fragment/app/G;->N:Landroidx/fragment/app/J;

    .line 28
    .line 29
    iput-boolean v1, v4, Landroidx/fragment/app/J;->f:Z

    .line 30
    .line 31
    const/4 v4, 0x4

    .line 32
    invoke-virtual {v2, v4}, Landroidx/fragment/app/G;->u(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v2, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Landroidx/fragment/app/G;->y(Z)Z

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 41
    .line 42
    sget-object v2, Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, v0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 48
    .line 49
    iput-boolean v1, p0, Landroidx/fragment/app/G;->G:Z

    .line 50
    .line 51
    iput-boolean v1, p0, Landroidx/fragment/app/G;->H:Z

    .line 52
    .line 53
    iget-object v0, p0, Landroidx/fragment/app/G;->N:Landroidx/fragment/app/J;

    .line 54
    .line 55
    iput-boolean v1, v0, Landroidx/fragment/app/J;->f:Z

    .line 56
    .line 57
    const/4 v0, 0x5

    .line 58
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->u(I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final onStateNotSaved()V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/w;->a()V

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
    iput-boolean v0, p0, Landroidx/fragment/app/t;->a0:Z

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    invoke-static {v1, v2}, Landroidx/fragment/app/t;->N(Landroidx/fragment/app/G;Landroidx/lifecycle/u$b;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 20
    .line 21
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/t$a;

    .line 22
    .line 23
    iget-object v1, v1, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 24
    .line 25
    iput-boolean v0, v1, Landroidx/fragment/app/G;->H:Z

    .line 26
    .line 27
    iget-object v2, v1, Landroidx/fragment/app/G;->N:Landroidx/fragment/app/J;

    .line 28
    .line 29
    iput-boolean v0, v2, Landroidx/fragment/app/J;->f:Z

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    invoke-virtual {v1, v0}, Landroidx/fragment/app/G;->u(I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 36
    .line 37
    sget-object v0, Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
