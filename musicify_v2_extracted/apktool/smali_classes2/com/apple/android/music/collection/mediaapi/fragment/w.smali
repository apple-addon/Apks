.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lq8/M8;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq8/M8;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w;->a:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w;->c:Lq8/M8;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w;->c:Lq8/M8;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w;->a:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/w;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->b(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq8/M8;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
