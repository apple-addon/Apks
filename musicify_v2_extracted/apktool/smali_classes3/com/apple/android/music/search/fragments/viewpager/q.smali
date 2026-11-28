.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/q;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search/fragments/viewpager/q;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/q;->c:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/q;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 6
    .line 7
    invoke-static {v1, p0, v0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;ILandroid/widget/CompoundButton;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
