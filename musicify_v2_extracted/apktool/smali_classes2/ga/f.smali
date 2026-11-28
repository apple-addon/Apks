.class public final synthetic Lga/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/e1;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Lga/g;

.field public final synthetic d:Landroidx/lifecycle/C;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/e1;Lcom/apple/android/music/model/CollectionItemView;Lga/g;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lga/f;->a:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    iput-object p2, p0, Lga/f;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p3, p0, Lga/f;->c:Lga/g;

    .line 9
    .line 10
    iput-object p4, p0, Lga/f;->d:Landroidx/lifecycle/C;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lga/f;->c:Lga/g;

    .line 2
    .line 3
    iget-object v0, p0, Lga/f;->a:Lcom/apple/android/music/player/e1;

    .line 4
    .line 5
    invoke-interface {v0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, -0x1

    .line 10
    const-string v3, "context"

    .line 11
    .line 12
    const-string v4, "item"

    .line 13
    .line 14
    iget-object p1, p1, Lga/g;->u:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v5, p0, Lga/f;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v6, v0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 21
    .line 22
    iget-boolean v6, v6, Lcom/apple/android/music/player/Y0;->Y:Z

    .line 23
    .line 24
    const/4 v7, 0x1

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    iget-object v0, v0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 28
    .line 29
    new-instance v2, Lcom/apple/android/music/player/a1;

    .line 30
    .line 31
    iget-object p0, p0, Lga/f;->d:Landroidx/lifecycle/C;

    .line 32
    .line 33
    invoke-direct {v2, v5, v1, p0}, Lcom/apple/android/music/player/a1;-><init>(Lcom/apple/android/music/model/CollectionItemView;LJ4/x;Landroidx/lifecycle/C;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v5, p1, v0, v7, v2}, Lcom/apple/android/music/player/L0;->C(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;ILcom/apple/android/music/player/a1;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 41
    .line 42
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v7, v2, p1, v5}, Lcom/apple/android/music/player/L0;->s(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 53
    .line 54
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x6

    .line 61
    invoke-static {p0, v2, p1, v5}, Lcom/apple/android/music/player/L0;->s(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
