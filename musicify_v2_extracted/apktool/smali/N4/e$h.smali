.class public final LN4/e$h;
.super Landroid/media/MediaRouter2$TransferCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:LN4/e;


# direct methods
.method public constructor <init>(LN4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/e$h;->a:LN4/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/MediaRouter2$TransferCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onStop(Landroid/media/MediaRouter2$RoutingController;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LN4/e$h;->a:LN4/e;

    .line 3
    .line 4
    iput-object v0, p0, LN4/e;->U:Ljava/lang/String;

    .line 5
    .line 6
    iget-object v0, p0, LN4/e;->l:Landroid/util/ArrayMap;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/util/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LN4/i$e;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object p0, p0, LN4/e;->k:LN4/a$d;

    .line 17
    .line 18
    iget-object p0, p0, LN4/a$d;->a:LN4/a;

    .line 19
    .line 20
    iget-object p1, p0, LN4/a;->e:LN4/i$e;

    .line 21
    .line 22
    if-ne v0, p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, LN4/a;->c()LN4/m$g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0}, LN4/a;->h()LN4/m$g;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eq v0, p1, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    const/4 v1, 0x2

    .line 36
    invoke-virtual {p0, p1, v1, v0}, LN4/a;->m(LN4/m$g;IZ)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void

    .line 40
    :cond_1
    sget p0, LN4/a;->G:I

    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onTransfer(Landroid/media/MediaRouter2$RoutingController;Landroid/media/MediaRouter2$RoutingController;)V
    .locals 8

    .line 1
    iget-object p0, p0, LN4/e$h;->a:LN4/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LN4/e;->U:Ljava/lang/String;

    .line 5
    .line 6
    iget-object v1, p0, LN4/e;->l:Landroid/util/ArrayMap;

    .line 7
    .line 8
    invoke-virtual {v1, p1}, Landroid/util/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LN4/e;->j:Landroid/media/MediaRouter2;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/media/MediaRouter2;->getSystemController()Landroid/media/MediaRouter2$RoutingController;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v2, 0x1

    .line 18
    iget-object v3, p0, LN4/e;->k:LN4/a$d;

    .line 19
    .line 20
    const/4 v4, 0x3

    .line 21
    if-ne p2, p1, :cond_0

    .line 22
    .line 23
    iget-object p0, v3, LN4/a$d;->a:LN4/a;

    .line 24
    .line 25
    invoke-virtual {p0}, LN4/a;->c()LN4/m$g;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0}, LN4/a;->h()LN4/m$g;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eq p2, p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, p1, v4, v2}, LN4/a;->m(LN4/m$g;IZ)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-virtual {p2}, Landroid/media/MediaRouter2$RoutingController;->getSelectedRoutes()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    :cond_1
    return-void

    .line 50
    :cond_2
    const/4 v5, 0x0

    .line 51
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroid/media/MediaRoute2Info;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/media/MediaRoute2Info;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v5, LN4/e$d;

    .line 62
    .line 63
    invoke-direct {v5, p0, p2, p1}, LN4/e$d;-><init>(LN4/e;Landroid/media/MediaRouter2$RoutingController;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p2, v5}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    iget-object v1, v3, LN4/a$d;->a:LN4/a;

    .line 70
    .line 71
    iget-object v3, v1, LN4/a;->j:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    :cond_3
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-eqz v5, :cond_5

    .line 82
    .line 83
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    check-cast v5, LN4/m$g;

    .line 88
    .line 89
    invoke-virtual {v5}, LN4/m$g;->c()LN4/i;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    iget-object v7, v1, LN4/a;->s:LN4/e;

    .line 94
    .line 95
    if-eq v6, v7, :cond_4

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_4
    iget-object v6, v5, LN4/m$g;->b:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {p1, v6}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_3

    .line 105
    .line 106
    move-object v0, v5

    .line 107
    :cond_5
    if-nez v0, :cond_6

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_6
    invoke-virtual {v1, v0, v4, v2}, LN4/a;->m(LN4/m$g;IZ)V

    .line 111
    .line 112
    .line 113
    :goto_1
    invoke-virtual {p0, p2}, LN4/e;->j(Landroid/media/MediaRouter2$RoutingController;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public final onTransferFailure(Landroid/media/MediaRoute2Info;)V
    .locals 1

    .line 1
    iget-object p0, p0, LN4/e$h;->a:LN4/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LN4/e;->U:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-void
.end method
