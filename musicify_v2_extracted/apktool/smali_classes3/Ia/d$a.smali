.class public final LIa/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIa/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lcom/airbnb/epoxy/w;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    instance-of v0, p0, LFa/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LFa/l;

    .line 7
    .line 8
    iget-object v0, v0, LFa/k;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    instance-of v1, p0, LFa/g;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    move-object v0, p0

    .line 17
    check-cast v0, LFa/g;

    .line 18
    .line 19
    iget-object v0, v0, LFa/f;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    :cond_1
    instance-of v1, p0, LFa/n;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move-object v0, p0

    .line 26
    check-cast v0, LFa/n;

    .line 27
    .line 28
    iget-object v0, v0, LFa/m;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    :cond_2
    instance-of v1, p0, Lq7/c;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    check-cast v0, Lq7/c;

    .line 36
    .line 37
    iget-object v0, v0, Lq7/b;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    :cond_3
    instance-of v1, p0, Lq7/e;

    .line 40
    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    check-cast p0, Lq7/e;

    .line 44
    .line 45
    iget-object p0, p0, Lq7/d;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_4
    return-object v0
.end method

.method public static b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const-class v1, Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    new-instance v1, LIa/b$a;

    .line 13
    .line 14
    invoke-direct {v1, p0, v0}, LIa/b$a;-><init>(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/ArrayList;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, LIa/c;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LIa/c;-><init>(LHa/a;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Landroidx/recyclerview/widget/p;

    .line 23
    .line 24
    new-instance v2, LIa/a;

    .line 25
    .line 26
    invoke-direct {v2, v1, v0}, LIa/a;-><init>(LIa/b$a;LIa/c;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p1, v2}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
