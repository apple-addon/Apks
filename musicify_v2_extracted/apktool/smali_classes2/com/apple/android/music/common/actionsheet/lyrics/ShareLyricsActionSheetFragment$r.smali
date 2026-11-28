.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

.field public final synthetic c:I

.field public final synthetic d:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->d:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    new-instance v7, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    invoke-direct {v7}, Lkotlin/jvm/internal/B;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x7

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v12, 0x0

    .line 9
    invoke-static {v1, v0, v12}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 10
    .line 11
    .line 12
    move-result-object v8

    .line 13
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 19
    .line 20
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lkotlin/jvm/internal/F;

    .line 24
    .line 25
    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v5, Lkotlin/jvm/internal/F;

    .line 29
    .line 30
    invoke-direct {v5}, Lkotlin/jvm/internal/F;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 36
    .line 37
    invoke-direct {v4, v3, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v9, "getViewLifecycleOwner(...)"

    .line 45
    .line 46
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 50
    .line 51
    .line 52
    move-result-object v13

    .line 53
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o;

    .line 54
    .line 55
    move-object v9, v7

    .line 56
    iget-object v7, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->d:Landroid/view/View;

    .line 57
    .line 58
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;->c:I

    .line 59
    .line 60
    const/4 v11, 0x0

    .line 61
    move-object v10, v5

    .line 62
    move-object v5, v2

    .line 63
    move-object v2, v3

    .line 64
    move-object v3, v10

    .line 65
    move-object v10, v4

    .line 66
    move v4, p0

    .line 67
    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;ILkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Landroid/view/View;LPj/c;Lkotlin/jvm/internal/B;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    move-object v4, v3

    .line 71
    move-object v3, v2

    .line 72
    move-object v2, v5

    .line 73
    move-object v5, v4

    .line 74
    move-object v4, v10

    .line 75
    const/4 p0, 0x3

    .line 76
    invoke-static {v13, v12, v12, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;

    .line 81
    .line 82
    move-object v8, v7

    .line 83
    move-object v7, v9

    .line 84
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/B;Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 88
    .line 89
    .line 90
    return-void
.end method
