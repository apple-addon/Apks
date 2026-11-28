.class public final synthetic LI3/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LTf/e;
.implements LJ4/a3$g;
.implements LJ4/i4$f;
.implements LDh/e;
.implements Lcom/google/android/exoplayer2/util/EventDispatcher$Event;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/F;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LI3/F;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->n(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/lang/Boolean;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 18
    .line 19
    sget p1, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 20
    .line 21
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_1
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/AppleMusicApplication;

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 34
    .line 35
    iput-boolean v0, p0, Lcom/apple/android/music/AppleMusicApplication;->b:Z

    .line 36
    .line 37
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/AppleMusicApplication;->d()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/A1$a;

    .line 4
    .line 5
    check-cast p1, LJ4/q2$f;

    .line 6
    .line 7
    invoke-static {p0, p1}, LJ4/b2;->C(LJ4/A1$a;LJ4/q2$f;)LJ4/u;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/n4;->y()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LUf/l0;

    .line 4
    .line 5
    invoke-virtual {p1, p2, p0}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lz3/f;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lz3/F$c;->onAudioAttributesChanged(Lz3/f;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public sendTo(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/F;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/exoplayer2/drm/DefaultDrmSessionManager$MissingSchemeDataException;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/drm/DefaultDrmSessionEventListener;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/drm/DefaultDrmSessionManager;->b(Lcom/google/android/exoplayer2/drm/DefaultDrmSessionManager$MissingSchemeDataException;Lcom/google/android/exoplayer2/drm/DefaultDrmSessionEventListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
