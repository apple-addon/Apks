.class public final Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Landroidx/lifecycle/e0$c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$c;->a:Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$c;->a:Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "requireActivity().defaultViewModelProviderFactory"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
