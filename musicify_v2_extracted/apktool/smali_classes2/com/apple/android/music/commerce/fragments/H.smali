.class public final synthetic Lcom/apple/android/music/commerce/fragments/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

.field public final synthetic b:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/H;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/H;->b:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/H;->b:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/H;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->J1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
