.class public final synthetic LR3/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LR3/D;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR3/D;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LR3/D;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LR3/D;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lcom/google/android/material/search/SearchView;

    .line 10
    .line 11
    iget-object p0, v1, Lcom/google/android/material/search/SearchView;->k:Landroid/widget/EditText;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/16 v2, 0x8

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-boolean v1, v1, Lcom/google/android/material/search/SearchView;->e0:Z

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    sget-object v1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 29
    .line 30
    invoke-static {p0}, Lx2/E$j;->c(Landroid/view/View;)Lx2/W;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object p0, v1, Lx2/W;->a:Lx2/W$a;

    .line 37
    .line 38
    iget-object v0, p0, Lx2/W$a;->b:Lx2/v;

    .line 39
    .line 40
    iget-object v0, v0, Lx2/v;->a:Lx2/v$b;

    .line 41
    .line 42
    invoke-virtual {v0}, Lx2/v$b;->b()V

    .line 43
    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    iget-object p0, p0, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 47
    .line 48
    invoke-interface {p0, v0}, Landroid/view/WindowInsetsController;->show(I)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-class v2, Landroid/view/inputmethod/InputMethodManager;

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 63
    .line 64
    invoke-virtual {v1, p0, v0}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void

    .line 68
    :pswitch_0
    check-cast v1, Le/m;

    .line 69
    .line 70
    invoke-static {v1}, Le/m;->a(Le/m;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :pswitch_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v2, "release() isReleased: "

    .line 77
    .line 78
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    check-cast v1, Landroidx/media3/exoplayer/drm/b$d;

    .line 82
    .line 83
    iget-boolean v2, v1, Landroidx/media3/exoplayer/drm/b$d;->c:Z

    .line 84
    .line 85
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-boolean p0, v1, Landroidx/media3/exoplayer/drm/b$d;->c:Z

    .line 96
    .line 97
    if-eqz p0, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    iget-object p0, v1, Landroidx/media3/exoplayer/drm/b$d;->b:Landroidx/media3/exoplayer/drm/f;

    .line 101
    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    const-string p0, "release() releasing session..."

    .line 105
    .line 106
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, v1, Landroidx/media3/exoplayer/drm/b$d;->b:Landroidx/media3/exoplayer/drm/f;

    .line 110
    .line 111
    iget-object v2, v1, Landroidx/media3/exoplayer/drm/b$d;->a:Landroidx/media3/exoplayer/drm/j$a;

    .line 112
    .line 113
    invoke-interface {p0, v2}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    iget-object p0, v1, Landroidx/media3/exoplayer/drm/b$d;->d:Landroidx/media3/exoplayer/drm/b;

    .line 117
    .line 118
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/b;->n:Ljava/util/Set;

    .line 119
    .line 120
    invoke-interface {p0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    iput-boolean v0, v1, Landroidx/media3/exoplayer/drm/b$d;->c:Z

    .line 124
    .line 125
    :goto_1
    return-void

    .line 126
    :pswitch_2
    check-cast v1, LR3/F;

    .line 127
    .line 128
    iget-boolean p0, v1, LR3/F;->t0:Z

    .line 129
    .line 130
    if-nez p0, :cond_4

    .line 131
    .line 132
    iget-object p0, v1, LR3/F;->U:LR3/u$a;

    .line 133
    .line 134
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    invoke-interface {p0, v1}, LR3/K$a;->c(LR3/K;)V

    .line 138
    .line 139
    .line 140
    :cond_4
    return-void

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
