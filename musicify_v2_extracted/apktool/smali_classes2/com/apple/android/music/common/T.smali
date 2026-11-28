.class public final Lcom/apple/android/music/common/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO4/w$b;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/MainActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/T;->a:Lcom/apple/android/music/common/MainActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LO4/w;LO4/G;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string p3, "controller"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "destination"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p3, p2, LO4/G;->b:LR4/o;

    .line 12
    .line 13
    iget p3, p3, LR4/o;->e:I

    .line 14
    .line 15
    const v0, 0x7f0a081e

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-ne p3, v0, :cond_0

    .line 21
    .line 22
    move p3, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move p3, v2

    .line 25
    :goto_0
    const-string v3, "dialog"

    .line 26
    .line 27
    iget-object p2, p2, LO4/G;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    iget-object p1, p1, LO4/w;->b:LR4/m;

    .line 34
    .line 35
    iget-object p1, p1, LR4/m;->f:Lbi/l;

    .line 36
    .line 37
    invoke-static {p1}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-static {p1}, LFj/p;->t(Ljava/util/Iterator;)LFj/i;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, LFj/a;

    .line 59
    .line 60
    invoke-virtual {p1}, LFj/a;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    const/4 v4, 0x0

    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    move-object v5, v3

    .line 76
    check-cast v5, LO4/s;

    .line 77
    .line 78
    iget-object v5, v5, LO4/s;->b:LO4/G;

    .line 79
    .line 80
    instance-of v5, v5, LO4/H;

    .line 81
    .line 82
    if-nez v5, :cond_2

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move-object v3, v4

    .line 86
    :goto_1
    check-cast v3, LO4/s;

    .line 87
    .line 88
    if-eqz v3, :cond_4

    .line 89
    .line 90
    iget-object p1, v3, LO4/s;->b:LO4/G;

    .line 91
    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    iget-object p1, p1, LO4/G;->b:LR4/o;

    .line 95
    .line 96
    iget p1, p1, LR4/o;->e:I

    .line 97
    .line 98
    if-ne p1, v0, :cond_4

    .line 99
    .line 100
    move p1, v1

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    move p1, v2

    .line 103
    :goto_2
    if-eqz p2, :cond_5

    .line 104
    .line 105
    if-eqz p1, :cond_5

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_5
    move v1, v2

    .line 109
    :goto_3
    sget p1, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 110
    .line 111
    iget-object p0, p0, Lcom/apple/android/music/common/T;->a:Lcom/apple/android/music/common/MainActivity;

    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 114
    .line 115
    if-eqz p0, :cond_7

    .line 116
    .line 117
    iget-object p0, p0, Lq8/S;->h0:Landroidx/compose/ui/platform/ComposeView;

    .line 118
    .line 119
    const-string p1, "topAndBottomGradients"

    .line 120
    .line 121
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    if-nez p3, :cond_6

    .line 125
    .line 126
    if-nez v1, :cond_6

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_6
    const/16 v2, 0x8

    .line 130
    .line 131
    :goto_4
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_7
    const-string p0, "binding"

    .line 136
    .line 137
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw v4
.end method
