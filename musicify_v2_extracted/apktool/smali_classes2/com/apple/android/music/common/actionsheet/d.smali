.class public final Lcom/apple/android/music/common/actionsheet/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Ljava/lang/String;JLcom/apple/android/music/mediaapi/models/MediaEntity;I)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/common/actionsheet/d;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/d;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput p5, p0, Lcom/apple/android/music/common/actionsheet/d;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/d;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 12
    .line 13
    invoke-static {p1}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    new-instance v0, LD9/i;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/d;->a:Ljava/lang/String;

    .line 23
    .line 24
    iget-wide v2, p0, Lcom/apple/android/music/common/actionsheet/d;->b:J

    .line 25
    .line 26
    invoke-direct {v0, v1, v2, v3, p1}, LD9/i;-><init>(Ljava/lang/String;JLcom/apple/android/music/model/BaseContentItem;)V

    .line 27
    .line 28
    .line 29
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/d;->d:I

    .line 30
    .line 31
    iput p0, v0, LD9/q;->f:I

    .line 32
    .line 33
    invoke-virtual {v0}, LD9/e;->d()V

    .line 34
    .line 35
    .line 36
    return-void
.end method
