.class public final Lcom/airbnb/epoxy/s$a;
.super Landroidx/recyclerview/widget/m$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/m$e<",
        "Lcom/airbnb/epoxy/w<",
        "*>;>;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    iget-wide p0, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 6
    .line 7
    iget-wide v0, p2, Lcom/airbnb/epoxy/w;->a:J

    .line 8
    .line 9
    cmp-long p0, p0, v0

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    new-instance p0, Lcom/airbnb/epoxy/n;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/airbnb/epoxy/n;-><init>(Lcom/airbnb/epoxy/w;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
