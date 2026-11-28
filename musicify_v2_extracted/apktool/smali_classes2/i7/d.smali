.class public final synthetic Li7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbd/h;


# instance fields
.field public final synthetic a:Li7/e$c;


# direct methods
.method public synthetic constructor <init>(Li7/e$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li7/d;->a:Li7/e$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(II)V
    .locals 4

    .line 1
    iget-object p0, p0, Li7/d;->a:Li7/e$c;

    .line 2
    .line 3
    iget-object v0, p0, Li7/e$c;->d:Lad/h;

    .line 4
    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    iget-object v0, v0, Lad/a;->y:Led/b;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LF/a;->values()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, LF/a$e;

    .line 19
    .line 20
    invoke-virtual {v0}, LF/a$e;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    :goto_0
    move-object v2, v0

    .line 25
    check-cast v2, LF/e;

    .line 26
    .line 27
    invoke-virtual {v2}, LF/e;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_3

    .line 32
    .line 33
    invoke-virtual {v2}, LF/e;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, LIc/m;

    .line 38
    .line 39
    instance-of v3, v2, Lcom/apple/android/music/utils/k0;

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    new-instance v0, Lcom/apple/android/music/utils/k0;

    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/music/utils/f1;->f()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-direct {v0, v2}, Lcom/apple/android/music/utils/k0;-><init>(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    instance-of v3, v2, Lcom/apple/android/music/utils/s0;

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    new-instance v0, Lcom/apple/android/music/utils/s0;

    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/music/utils/f1;->f()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-direct {v0, v2}, Lcom/apple/android/music/utils/s0;-><init>(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    instance-of v2, v2, LRc/k;

    .line 74
    .line 75
    if-eqz v2, :cond_0

    .line 76
    .line 77
    new-instance v2, LRc/k;

    .line 78
    .line 79
    invoke-direct {v2}, LRc/f;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    :goto_1
    new-instance v0, Li7/c;

    .line 87
    .line 88
    iget-object v2, p0, Li7/e$c;->g:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    iput v2, v0, Li7/c;->c:I

    .line 102
    .line 103
    iput v3, v0, Li7/c;->b:I

    .line 104
    .line 105
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Li7/e$c;->d:Lad/h;

    .line 109
    .line 110
    new-instance v2, LIc/g;

    .line 111
    .line 112
    invoke-direct {v2, v1}, LIc/g;-><init>(Ljava/util/ArrayList;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v2}, Lad/a;->D(LIc/m;)Lad/a;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lad/h;

    .line 120
    .line 121
    :cond_4
    iput p1, p0, Li7/e$c;->b:I

    .line 122
    .line 123
    iput p2, p0, Li7/e$c;->c:I

    .line 124
    .line 125
    iput-object v0, p0, Li7/e$c;->d:Lad/h;

    .line 126
    .line 127
    invoke-static {p0}, Li7/e;->h(Li7/e$c;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method
