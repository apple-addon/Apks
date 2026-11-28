.class public final Lh9/d$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh9/d;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:Lh9/d;


# direct methods
.method public constructor <init>(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Lh9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lh9/d$c;->d:Lh9/d;

    .line 5
    .line 6
    iput-object p2, p0, Lh9/d$c;->a:Landroid/view/View;

    .line 7
    .line 8
    iput p1, p0, Lh9/d$c;->b:I

    .line 9
    .line 10
    iput-object p3, p0, Lh9/d$c;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lh9/d$c;->b:I

    .line 8
    .line 9
    iget-object v2, p0, Lh9/d$c;->a:Landroid/view/View;

    .line 10
    .line 11
    iget-object v3, p0, Lh9/d$c;->d:Lh9/d;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    invoke-static {v1, v2, p0, v3}, Lh9/d;->w0(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Lh9/d;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p0, p0, Lh9/d$c;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    invoke-static {v1, v2, p0, v3}, Lh9/d;->x0(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Lh9/d;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
