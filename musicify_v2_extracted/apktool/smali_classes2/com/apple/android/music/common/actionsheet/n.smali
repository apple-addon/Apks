.class public final Lcom/apple/android/music/common/actionsheet/n;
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/n;->b:Lcom/apple/android/music/common/actionsheet/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/n;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/n;->b:Lcom/apple/android/music/common/actionsheet/e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/e;->f0:LAh/a;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/n;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LXa/p;->a:LXa/p;

    .line 12
    .line 13
    const-string v1, "profileId"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, LXa/i;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, v0, v2}, LXa/i;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    sget-object v2, LXa/p;->a:LXa/p;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v2, LXa/k;

    .line 30
    .line 31
    const-string v3, "block"

    .line 32
    .line 33
    invoke-direct {v2, v1, v3, v0}, LXa/k;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, LMh/a;

    .line 37
    .line 38
    invoke-direct {v0, v2}, LMh/a;-><init>(Lzh/p;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, LJ4/Y;

    .line 50
    .line 51
    const/4 v2, 0x7

    .line 52
    invoke-direct {v1, p0, v2}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p1, p0}, LAh/a;->c(LAh/b;)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method
