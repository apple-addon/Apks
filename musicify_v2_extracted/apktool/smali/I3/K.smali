.class public final synthetic LI3/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lcom/google/android/material/tabs/c$b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/K;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 2
    .line 3
    iget-object p0, p0, LI3/K;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {p2, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const p2, 0x7f140494

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p2, "getString(...)"

    .line 36
    .line 37
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string p2, "toUpperCase(...)"

    .line 47
    .line 48
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$g;->b(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/K;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LI3/s0;

    .line 6
    .line 7
    iget-object p0, p0, LI3/s0;->i:LU3/w;

    .line 8
    .line 9
    iget-object p0, p0, LU3/w;->d:Lz3/Q;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz3/F$c;->onTracksChanged(Lz3/Q;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
