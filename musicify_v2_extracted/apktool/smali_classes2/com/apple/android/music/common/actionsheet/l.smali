.class public final Lcom/apple/android/music/common/actionsheet/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/common/actionsheet/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/music/model/BaseContentItem;I)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/l;->c:Lcom/apple/android/music/common/actionsheet/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/l;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/actionsheet/l;->b:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/l;->c:Lcom/apple/android/music/common/actionsheet/e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/e;->f0:LAh/a;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/l;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, LXa/p;->a:LXa/p;

    .line 12
    .line 13
    const-string v2, "profileId"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, LXa/i;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, v1, v3}, LXa/i;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    sget-object v3, LXa/p;->a:LXa/p;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v3, LXa/k;

    .line 30
    .line 31
    const-string v4, "block"

    .line 32
    .line 33
    invoke-direct {v3, v2, v4, v1}, LXa/k;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, LMh/a;

    .line 37
    .line 38
    invoke-direct {v1, v3}, LMh/a;-><init>(Lzh/p;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v2, Lcom/apple/android/music/common/actionsheet/k;

    .line 50
    .line 51
    iget v3, p0, Lcom/apple/android/music/common/actionsheet/l;->b:I

    .line 52
    .line 53
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/android/music/common/actionsheet/k;-><init>(Lcom/apple/android/music/common/actionsheet/l;Lcom/apple/android/music/model/BaseContentItem;I)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 57
    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p1, p0}, LAh/a;->c(LAh/b;)Z

    .line 70
    .line 71
    .line 72
    return-void
.end method
