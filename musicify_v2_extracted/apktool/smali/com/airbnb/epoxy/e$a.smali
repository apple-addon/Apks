.class public final Lcom/airbnb/epoxy/e$a;
.super Landroidx/recyclerview/widget/m$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Lcom/airbnb/epoxy/k;

.field public final c:Lcom/airbnb/epoxy/s$a;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lcom/airbnb/epoxy/k;Lcom/airbnb/epoxy/s$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/m$b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/e$a;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/airbnb/epoxy/e$a;->b:Lcom/airbnb/epoxy/k;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/airbnb/epoxy/e$a;->c:Lcom/airbnb/epoxy/s$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/e$a;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/airbnb/epoxy/e$a;->b:Lcom/airbnb/epoxy/k;

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/airbnb/epoxy/e$a;->c:Lcom/airbnb/epoxy/s$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public final b(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/e$a;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/airbnb/epoxy/e$a;->b:Lcom/airbnb/epoxy/k;

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/airbnb/epoxy/e$a;->c:Lcom/airbnb/epoxy/s$a;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/s$a;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final c(II)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/e$a;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/airbnb/epoxy/e$a;->b:Lcom/airbnb/epoxy/k;

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/airbnb/epoxy/e$a;->c:Lcom/airbnb/epoxy/s$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    new-instance p0, Lcom/airbnb/epoxy/n;

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/airbnb/epoxy/n;-><init>(Lcom/airbnb/epoxy/w;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/e$a;->b:Lcom/airbnb/epoxy/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/e$a;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
