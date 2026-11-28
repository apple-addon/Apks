.class public final synthetic Lcom/apple/android/music/commerce/fragments/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/d;->b:Landroidx/fragment/app/o;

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
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/d;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/d;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lkotlin/Unit;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 11
    .line 12
    const-string p0, "it"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const p1, 0x7f1406df

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$o;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->M:Lcom/apple/android/music/common/t0;

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {p0, v1, v0, p1}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 48
    .line 49
    check-cast v0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 50
    .line 51
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->M:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->r1()V

    .line 60
    .line 61
    .line 62
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->Q:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 63
    .line 64
    if-eqz p0, :cond_2

    .line 65
    .line 66
    const/4 p1, 0x1

    .line 67
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const/4 p0, 0x3

    .line 72
    invoke-static {v0, p0}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
