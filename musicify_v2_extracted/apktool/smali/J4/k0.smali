.class public final synthetic LJ4/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LDh/e;
.implements Lu2/f;
.implements Lzh/e;
.implements Ly2/d;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/k0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/k0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LJ4/k0;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->y(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/common/a;->k:I

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/common/a;

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v1, v0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Lcom/apple/android/music/model/BaseContentItem;->uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, v0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-static {p1}, LF9/o;->q(I)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    iget-object p1, v0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v1, v0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-static {v1, p1, p0}, LF9/o;->p(ILjava/lang/Object;Z)Lzh/m;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance p1, LA6/e;

    .line 88
    .line 89
    const/4 v1, 0x2

    .line 90
    invoke-direct {p1, v0, v1}, LA6/e;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    sget-object v0, LFh/a;->e:LFh/a$j;

    .line 94
    .line 95
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_0
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 104
    .line 105
    .line 106
    :goto_0
    return-void

    .line 107
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public b()Z
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 2
    .line 3
    iget-object p0, p0, LJ4/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/MainActivity;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->isInitializationComplete()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean p0, p0, Lcom/apple/android/music/common/MainActivity;->b1:Z

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public d(LIh/e$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/k0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ls8/g;

    .line 4
    .line 5
    iput-object p1, p0, Ls8/g;->e:LIh/e$b;

    .line 6
    .line 7
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/k0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->G2(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onTouchExplorationStateChanged(Z)V
    .locals 1

    .line 1
    sget v0, Lcom/google/android/material/search/SearchBar;->O0:I

    .line 2
    .line 3
    iget-object p0, p0, LJ4/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/material/search/SearchBar;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
