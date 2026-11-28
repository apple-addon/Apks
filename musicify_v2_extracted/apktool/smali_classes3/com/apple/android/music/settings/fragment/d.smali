.class public final Lcom/apple/android/music/settings/fragment/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/d;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/d;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->dismiss()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
