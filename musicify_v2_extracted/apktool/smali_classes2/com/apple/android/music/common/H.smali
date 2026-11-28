.class public final Lcom/apple/android/music/common/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbd/h;


# instance fields
.field public final synthetic a:Lad/h;

.field public final synthetic b:[Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/common/CustomImageView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/CustomImageView;Lad/h;[Ljava/lang/String;)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/H;->c:Lcom/apple/android/music/common/CustomImageView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/H;->a:Lad/h;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/H;->b:[Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c(II)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/H;->a:Lad/h;

    .line 7
    .line 8
    iget-object v1, v1, Lad/a;->y:Led/b;

    .line 9
    .line 10
    invoke-virtual {v1}, LF/a;->values()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LF/a$e;

    .line 15
    .line 16
    invoke-virtual {v1}, LF/a$e;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, LIc/m;

    .line 31
    .line 32
    instance-of v3, v2, LRc/f;

    .line 33
    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    check-cast v2, LRc/f;

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    iget-object v2, p0, Lcom/apple/android/music/common/H;->c:Lcom/apple/android/music/common/CustomImageView;

    .line 47
    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    new-instance v1, Lcom/apple/android/music/common/H$a;

    .line 51
    .line 52
    invoke-direct {v1, p0, v0, p1, p2}, Lcom/apple/android/music/common/H$a;-><init>(Lcom/apple/android/music/common/H;Ljava/util/ArrayList;II)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v1}, Lcom/apple/android/music/common/CustomImageView;->setExtraImageLoadCallback(Lcom/apple/android/music/common/views/f0$a;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/common/CustomImageView;->getFourUpLayer()Lcom/apple/android/music/common/views/f0;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object p0, p0, Lcom/apple/android/music/common/H;->b:[Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {v0, v2, p1, p2, p0}, Lcom/apple/android/music/common/views/f0;->b(Landroid/widget/ImageView;II[Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
