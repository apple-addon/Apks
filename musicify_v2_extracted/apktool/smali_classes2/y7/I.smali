.class public final synthetic Ly7/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Loi/p;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Loi/p;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/I;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/I;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/I;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "urls"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, p0, Ly7/I;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Ly7/I;->b:Loi/p;

    .line 21
    .line 22
    iget-object p0, p0, Ly7/I;->c:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, p1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-void
.end method
