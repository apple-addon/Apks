.class public final Lcom/apple/android/music/common/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Landroidx/fragment/app/t;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/common/r;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Landroidx/fragment/app/t;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/v;->d:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/v;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/v;->b:Landroidx/fragment/app/t;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/v;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/v;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-interface {v0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setFollowing(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/v;->d:Lcom/apple/android/music/common/r;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/common/v;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    iget-object v2, p0, Lcom/apple/android/music/common/v;->b:Landroidx/fragment/app/t;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    iget v5, p0, Lcom/apple/android/music/common/v;->c:I

    .line 23
    .line 24
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
