.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lai/u<",
        "+",
        "Ljava/lang/String;",
        "+",
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;",
        "+",
        "Ljava/util/Date;",
        ">;>;"
    }
.end annotation


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lai/u;

    .line 2
    .line 3
    check-cast p2, Lai/u;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    const/4 p0, -0x1

    .line 14
    return p0

    .line 15
    :cond_1
    if-nez p2, :cond_2

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_2
    iget-object p0, p1, Lai/u;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Ljava/util/Date;

    .line 22
    .line 23
    iget-object p1, p2, Lai/u;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Ljava/util/Date;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ljava/util/Date;->compareTo(Ljava/util/Date;)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method
