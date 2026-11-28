.class public final synthetic Lcom/apple/android/music/library/fragments/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library/fragments/s;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/s;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/s;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/library/fragments/s;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/apple/android/music/listennow/ListenNowFragment;->x1(Lcom/apple/android/music/listennow/ListenNowFragment;Lcom/apple/android/music/common/T0;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->d0:Lcom/apple/android/music/common/views/Loader;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->d0:Lcom/apple/android/music/common/views/Loader;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->d0:Lcom/apple/android/music/common/views/Loader;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/16 p1, 0x8

    .line 54
    .line 55
    :goto_1
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
