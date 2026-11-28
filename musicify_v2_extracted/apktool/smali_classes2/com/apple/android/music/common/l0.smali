.class public final synthetic Lcom/apple/android/music/common/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/t0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:I

.field public final synthetic e:Lcom/apple/android/music/common/actionsheet/J;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/l0;->a:Lcom/apple/android/music/common/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/l0;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/l0;->c:Landroid/view/View;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/l0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/common/l0;->e:Lcom/apple/android/music/common/actionsheet/J;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v0, "pressExtras"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/common/l0;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/common/l0;->e:Lcom/apple/android/music/common/actionsheet/J;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/common/l0;->a:Lcom/apple/android/music/common/t0;

    .line 18
    .line 19
    iget p0, p0, Lcom/apple/android/music/common/l0;->d:I

    .line 20
    .line 21
    invoke-virtual {v1, p1, p0, v0}, Lcom/apple/android/music/common/r;->b0(Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
