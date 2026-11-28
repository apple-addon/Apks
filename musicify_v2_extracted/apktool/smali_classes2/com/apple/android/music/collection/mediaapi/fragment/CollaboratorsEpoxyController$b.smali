.class public final Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;
.super Lo7/E;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic Z:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;->Z:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lo7/E;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;->Z:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 p1, 0x8

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
