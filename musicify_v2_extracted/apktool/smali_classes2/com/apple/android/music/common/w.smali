.class public final Lcom/apple/android/music/common/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/BaseResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LXa/c$b;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/common/r;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/r;LXa/c$b;Lcom/apple/android/music/model/CollectionItemView;I)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/w;->d:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/w;->a:LXa/c$b;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/w;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/w;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    sget-object p1, LXa/c$b;->hide:LXa/c$b;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/w;->a:LXa/c$b;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/w;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-interface {v1, p1}, Lcom/apple/android/music/model/CollectionItemView;->setHiddenOnSocialProfile(Z)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    invoke-interface {v1, p1}, Lcom/apple/android/music/model/CollectionItemView;->setHiddenOnSocialProfile(Z)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/w;->d:Lcom/apple/android/music/common/r;

    .line 21
    .line 22
    iget p0, p0, Lcom/apple/android/music/common/w;->c:I

    .line 23
    .line 24
    invoke-virtual {p1, p0, v1}, Lcom/apple/android/music/common/r;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
