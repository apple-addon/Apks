.class public final Landroidx/mediarouter/app/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/q$h$c;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q$h$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/r;->a:Landroidx/mediarouter/app/q$h$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/r;->a:Landroidx/mediarouter/app/q$h$c;

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/mediarouter/app/q$h$c;->A:Landroidx/mediarouter/app/q$h;

    .line 4
    .line 5
    iget-object p1, p1, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/mediarouter/app/q$h$c;->z:LN4/m$g;

    .line 8
    .line 9
    iget-object p1, p1, Landroidx/mediarouter/app/q;->f:LN4/m;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    if-eqz v0, :cond_8

    .line 15
    .line 16
    invoke-static {}, LN4/m;->b()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, p1, LN4/a;->d:LN4/m$g;

    .line 24
    .line 25
    invoke-virtual {v1}, LN4/m$g;->a()LN4/m$d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v2, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, LN4/m$g;

    .line 56
    .line 57
    iget-object v4, v1, LN4/m$d;->x:LF/a;

    .line 58
    .line 59
    iget-object v5, v3, LN4/m$g;->c:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v4, v5}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, LN4/i$b$a;

    .line 66
    .line 67
    if-eqz v4, :cond_1

    .line 68
    .line 69
    iget-boolean v4, v4, LN4/i$b$a;->e:Z

    .line 70
    .line 71
    if-eqz v4, :cond_1

    .line 72
    .line 73
    iget-object v3, v3, LN4/m$g;->b:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {v3}, LN4/m$g;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    invoke-virtual {v1}, LN4/m$g;->g()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_5

    .line 95
    .line 96
    iget-object p1, p1, LN4/a;->e:LN4/i$e;

    .line 97
    .line 98
    instance-of v0, p1, LN4/i$b;

    .line 99
    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    check-cast p1, LN4/i$b;

    .line 103
    .line 104
    invoke-virtual {p1, v2}, LN4/i$b;->o(Ljava/util/ArrayList;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 109
    .line 110
    const-string p1, "There is no currently selected dynamic group route."

    .line 111
    .line 112
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p0

    .line 116
    :cond_5
    invoke-virtual {v1}, LN4/m$d;->n()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    invoke-virtual {p1, v1}, LN4/a;->f(LN4/m$d;)LN4/a$g;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-nez p1, :cond_6

    .line 127
    .line 128
    invoke-virtual {v1}, LN4/m$g;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    const/4 p0, 0x0

    .line 133
    throw p0

    .line 134
    :cond_7
    invoke-virtual {v1}, LN4/m$g;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    :goto_1
    iget-object p1, p0, Landroidx/mediarouter/app/q$h$c;->v:Landroid/widget/ImageView;

    .line 138
    .line 139
    const/4 v0, 0x4

    .line 140
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    iget-object p0, p0, Landroidx/mediarouter/app/q$h$c;->w:Landroid/widget/ProgressBar;

    .line 144
    .line 145
    const/4 p1, 0x0

    .line 146
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 151
    .line 152
    const-string p1, "route must not be null"

    .line 153
    .line 154
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p0
.end method
