.class public final synthetic Lcom/apple/android/music/common/fragment/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Luf/j$b;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic b:LO4/H;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/j;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/j;->b:LO4/H;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MenuItem;)Z
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/j;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "getChildFragmentManager(...)"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/j;->b:LO4/H;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->l1(Landroid/view/MenuItem;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, Landroidx/fragment/app/a;->h(Z)I

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/G;->B()V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    return p0
.end method
