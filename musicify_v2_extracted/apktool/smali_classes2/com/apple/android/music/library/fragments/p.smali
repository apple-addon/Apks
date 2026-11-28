.class public final synthetic Lcom/apple/android/music/library/fragments/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library/fragments/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/p;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/library/fragments/p;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Loi/a;

    .line 9
    .line 10
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 15
    .line 16
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    sget v1, Lcom/apple/android/music/utils/f1;->a:I

    .line 21
    .line 22
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const v2, 0x7f0703c6

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {p0, v1}, Lq8/s8;->s0(F)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 43
    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-virtual {p0, v0, v1, v1}, Lcom/google/android/material/appbar/AppBarLayout;->f(ZZZ)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
