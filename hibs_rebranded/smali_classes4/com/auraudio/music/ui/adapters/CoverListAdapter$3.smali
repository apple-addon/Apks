.class Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/CoverListAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh3/f<",
        "Ljava/lang/String;",
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->lambda$onResourceReady$2(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)Z

    move-result p0

    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->lambda$onResourceReady$3(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V

    return-void
.end method

.method public static synthetic c(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->lambda$onException$0(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)Z

    move-result p0

    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->lambda$onException$1(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V

    return-void
.end method

.method private static synthetic lambda$onException$0(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private synthetic lambda$onException$1(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemRemoved(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method private static synthetic lambda$onResourceReady$2(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private synthetic lambda$onResourceReady$3(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemRemoved(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/String;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->onException(Ljava/lang/Exception;Ljava/lang/String;Lcom/bumptech/glide/request/target/m;Z)Z

    move-result p1

    return p1
.end method

.method public onException(Ljava/lang/Exception;Ljava/lang/String;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "Ljava/lang/String;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;Z)Z"
        }
    .end annotation

    .line 2
    const-string p1, "defaultImg"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    return p3

    .line 3
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    invoke-static {p4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    move-result-object p4

    invoke-direct {p1, p4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {p1}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p1

    new-instance p4, Lcom/auraudio/music/ui/adapters/h;

    invoke-direct {p4, p2}, Lcom/auraudio/music/ui/adapters/h;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1, p4}, Lja/B;->filter(Lra/r;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/ui/adapters/i;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/adapters/i;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;)V

    new-instance p4, LB4/Q;

    invoke-direct {p4}, LB4/Q;-><init>()V

    .line 5
    invoke-virtual {p1, p2, p4}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return p3
.end method

.method public onResourceReady(LZ2/b;Ljava/lang/String;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/b;",
            "Ljava/lang/String;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;ZZ)Z"
        }
    .end annotation

    .line 2
    const-string p3, "defaultImg"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    return p4

    .line 3
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getMinimumHeight()I

    move-result p1

    const/16 p3, 0xa

    if-gt p1, p3, :cond_1

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    move-result-object p3

    invoke-direct {p1, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {p1}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p1

    new-instance p3, Lcom/auraudio/music/ui/adapters/j;

    invoke-direct {p3, p2}, Lcom/auraudio/music/ui/adapters/j;-><init>(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1, p3}, Lja/B;->filter(Lra/r;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/ui/adapters/k;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/adapters/k;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;)V

    new-instance p3, LB4/Q;

    invoke-direct {p3}, LB4/Q;-><init>()V

    .line 6
    invoke-virtual {p1, p2, p3}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    :cond_1
    return p4
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 1
    check-cast p1, LZ2/b;

    check-cast p2, Ljava/lang/String;

    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->onResourceReady(LZ2/b;Ljava/lang/String;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
