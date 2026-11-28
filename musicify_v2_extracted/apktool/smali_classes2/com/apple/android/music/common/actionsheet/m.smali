.class public final Lcom/apple/android/music/common/actionsheet/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/music/model/BaseContentItem;)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/m;->b:Lcom/apple/android/music/common/actionsheet/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/m;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/m;->b:Lcom/apple/android/music/common/actionsheet/e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/e;->f0:LAh/a;

    .line 4
    .line 5
    new-instance v0, LXa/c;

    .line 6
    .line 7
    invoke-direct {v0}, LXa/c;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/m;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "removeFollower"

    .line 17
    .line 18
    invoke-static {v0, v1}, LXa/c;->f(Ljava/lang/String;Ljava/lang/String;)LMh/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lcom/apple/android/music/common/actionsheet/m$a;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/actionsheet/m$a;-><init>(Lcom/apple/android/music/common/actionsheet/m;)V

    .line 33
    .line 34
    .line 35
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p1, p0}, LAh/a;->c(LAh/b;)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method
