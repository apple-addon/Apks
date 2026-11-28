.class public final synthetic LJ4/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lt/a;
.implements LW0/i;
.implements Lr2/d$a;
.implements Landroidx/fragment/app/M;
.implements LDh/h;
.implements LDh/e;
.implements Lpg/d;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/Y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/Y;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, LJ4/Y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->h(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 17
    .line 18
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 23
    .line 24
    sget-object v2, LW7/d$c;->PROFILE_BLOCK:LW7/d$c;

    .line 25
    .line 26
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 45
    .line 46
    if-eq p1, v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 56
    .line 57
    sget-object v0, Lja/T0;->m:LO2/e$a;

    .line 58
    .line 59
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    new-instance p0, LP9/a;

    .line 63
    .line 64
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->SOCIAL_PROFILE_BLOCK_STATUS_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 65
    .line 66
    invoke-direct {p0, p1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LU5/e;

    .line 6
    .line 7
    const-string v0, "it"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LU5/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/util/List;

    .line 17
    .line 18
    return-object p0
.end method

.method public b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    sget v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 2
    .line 3
    const-string v0, "<unused var>"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 20
    .line 21
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance p0, Lkotlin/Pair;

    .line 26
    .line 27
    invoke-direct {p0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    filled-new-array {p0}, [Lkotlin/Pair;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    const v1, 0x7f0a03ca

    .line 41
    .line 42
    .line 43
    const/16 v5, 0xc

    .line 44
    .line 45
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public c(Lpg/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(D)D
    .locals 6

    .line 1
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LW0/p;

    .line 4
    .line 5
    iget-wide v0, p0, LW0/p;->b:D

    .line 6
    .line 7
    iget-wide v2, p0, LW0/p;->e:D

    .line 8
    .line 9
    iget-wide v4, p0, LW0/p;->d:D

    .line 10
    .line 11
    mul-double/2addr v2, v4

    .line 12
    cmpl-double v2, p1, v2

    .line 13
    .line 14
    if-ltz v2, :cond_0

    .line 15
    .line 16
    iget-wide v2, p0, LW0/p;->f:D

    .line 17
    .line 18
    sub-double/2addr p1, v2

    .line 19
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 20
    .line 21
    iget-wide v4, p0, LW0/p;->a:D

    .line 22
    .line 23
    div-double/2addr v2, v4

    .line 24
    invoke-static {p1, p2, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    iget-wide v2, p0, LW0/p;->c:D

    .line 29
    .line 30
    sub-double/2addr p1, v2

    .line 31
    div-double/2addr p1, v0

    .line 32
    return-wide p1

    .line 33
    :cond_0
    iget-wide v0, p0, LW0/p;->g:D

    .line 34
    .line 35
    sub-double/2addr p1, v0

    .line 36
    div-double/2addr p1, v4

    .line 37
    return-wide p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/Y;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/m4;->G:Lz3/P;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onTrackSelectionParametersChanged(Lz3/P;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lz3/E;

    .line 21
    .line 22
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaybackParametersChanged(Lz3/E;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onCancel()V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Landroidx/fragment/app/d0$b;

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/d0$b;->a()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object p0, p1, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    iget-object p0, p1, Lcom/apple/android/music/common/O;->f:Ljava/util/TreeMap;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/util/TreeMap;->size()I

    .line 18
    .line 19
    .line 20
    iget-object p1, p1, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0}, Ljava/util/TreeMap;->size()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-le p1, p0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method
