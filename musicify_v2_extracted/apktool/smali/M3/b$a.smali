.class public final LM3/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LM3/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LM3/b;


# direct methods
.method public constructor <init>(LM3/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/b$a;->a:LM3/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Landroid/net/Uri;LV3/i$c;Z)Z
    .locals 9

    .line 1
    iget-object p0, p0, LM3/b$a;->a:LM3/b;

    .line 2
    .line 3
    iget-object p3, p0, LM3/b;->Q:LM3/d;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p3, :cond_4

    .line 7
    .line 8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-object p3, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, LM3/b$c;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object v3, v3, LM3/b$c;->a:LM3/m;

    .line 24
    .line 25
    iget-object v4, v3, LM3/m;->b:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/util/HashMap;->size()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    iget-object v3, v3, LM3/m;->b:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3}, LUf/L;->y(Ljava/util/Collection;)LUf/L;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, LUf/C;->r()LUf/z0;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    move v5, v0

    .line 46
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    check-cast v6, Landroid/net/Uri;

    .line 57
    .line 58
    invoke-virtual {p0, v6, v1, v2}, LM3/b;->m(Landroid/net/Uri;J)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_0

    .line 63
    .line 64
    add-int/lit8 v5, v5, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object v3, p0, LM3/b;->x:LUf/E;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    iget-object v6, p0, LM3/b;->x:LUf/E;

    .line 74
    .line 75
    invoke-virtual {v6, v0}, LUf/E;->B(I)LUf/E$b;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    move v7, v0

    .line 80
    :cond_2
    :goto_1
    invoke-virtual {v6}, LUf/a;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    if-eqz v8, :cond_3

    .line 85
    .line 86
    invoke-virtual {v6}, LUf/a;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    check-cast v8, LM3/m;

    .line 91
    .line 92
    invoke-virtual {p0, v8, v1, v2}, LM3/b;->l(LM3/m;J)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_2

    .line 97
    .line 98
    add-int/lit8 v7, v7, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    new-instance v1, LV3/i$a;

    .line 102
    .line 103
    invoke-direct {v1, v4, v5, v3, v7}, LV3/i$a;-><init>(IIII)V

    .line 104
    .line 105
    .line 106
    iget-object p0, p0, LM3/b;->c:LV3/h;

    .line 107
    .line 108
    invoke-virtual {p0, v1, p2}, LV3/h;->b(LV3/i$a;LV3/i$c;)LV3/i$b;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-eqz p0, :cond_4

    .line 113
    .line 114
    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    check-cast p2, LM3/b$c;

    .line 119
    .line 120
    if-eqz p2, :cond_4

    .line 121
    .line 122
    iget-wide v0, p0, LV3/i$b;->b:J

    .line 123
    .line 124
    invoke-static {p2, p1, v0, v1}, LM3/b$c;->c(LM3/b$c;Landroid/net/Uri;J)Z

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    return p0

    .line 129
    :cond_4
    return v0
.end method

.method public final onPlaylistChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, LM3/b$a;->a:LM3/b;

    .line 2
    .line 3
    iget-object v0, v0, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
