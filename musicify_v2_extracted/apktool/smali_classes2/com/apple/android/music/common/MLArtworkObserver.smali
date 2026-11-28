.class public final Lcom/apple/android/music/common/MLArtworkObserver;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/MLArtworkObserver$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "[",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u00192\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/common/MLArtworkObserver;",
        "Landroidx/lifecycle/K;",
        "",
        "",
        "Landroid/widget/ImageView;",
        "view",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "item",
        "Lj7/a;",
        "cropType",
        "<init>",
        "(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V",
        "value",
        "",
        "onChanged",
        "([Ljava/lang/String;)V",
        "Landroid/widget/ImageView;",
        "getView",
        "()Landroid/widget/ImageView;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "getItem",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "Lj7/a;",
        "getCropType",
        "()Lj7/a;",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/common/MLArtworkObserver$a;

.field private static final TAG:Ljava/lang/String; = "MLArtworkObserver"


# instance fields
.field private final cropType:Lj7/a;

.field private final item:Lcom/apple/android/music/model/CollectionItemView;

.field private final view:Landroid/widget/ImageView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/MLArtworkObserver$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/MLArtworkObserver;->Companion:Lcom/apple/android/music/common/MLArtworkObserver$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "cropType"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/common/MLArtworkObserver;->view:Landroid/widget/ImageView;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/common/MLArtworkObserver;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/common/MLArtworkObserver;->cropType:Lj7/a;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final getCropType()Lj7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MLArtworkObserver;->cropType:Lj7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItem()Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MLArtworkObserver;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getView()Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MLArtworkObserver;->view:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MLArtworkObserver;->onChanged([Ljava/lang/String;)V

    return-void
.end method

.method public onChanged([Ljava/lang/String;)V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, Lcom/apple/android/music/common/MLArtworkObserver;->item:Lcom/apple/android/music/model/CollectionItemView;

    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    if-eqz p1, :cond_0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v2, ", "

    const/4 v3, 0x0

    const/16 v6, 0x3e

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v6}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v1, :cond_1

    .line 3
    array-length v5, v1

    if-ne v5, v2, :cond_1

    aget-object v5, v1, v4

    move-object v8, v5

    goto :goto_1

    :cond_1
    move-object v8, v3

    :goto_1
    if-eqz v1, :cond_4

    .line 4
    array-length v5, v1

    move v6, v4

    move v7, v6

    :goto_2
    if-ge v6, v5, :cond_3

    aget-object v9, v1, v6

    if-eqz v9, :cond_2

    add-int/lit8 v7, v7, 0x1

    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    .line 5
    :cond_3
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_3

    :cond_4
    move-object v5, v3

    :goto_3
    if-eqz v5, :cond_5

    .line 6
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    if-le v5, v2, :cond_5

    move-object v12, v1

    goto :goto_4

    :cond_5
    move-object v12, v3

    .line 7
    :goto_4
    new-instance v6, Le9/a;

    .line 8
    invoke-direct {v6}, Lq8/W2;-><init>()V

    .line 9
    iget-object v7, v0, Lcom/apple/android/music/common/MLArtworkObserver;->view:Landroid/widget/ImageView;

    .line 10
    iget-object v9, v0, Lcom/apple/android/music/common/MLArtworkObserver;->item:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    iget-object v10, v0, Lcom/apple/android/music/common/MLArtworkObserver;->cropType:Lj7/a;

    .line 12
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    .line 13
    sget-object v16, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    .line 14
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    return-void
.end method
