.class public final synthetic Lcom/apple/android/music/radio2/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/common/S0;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lcom/apple/android/music/radio2/d;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/radio2/d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/radio2/d;->c:Lcom/apple/android/music/common/S0;

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/radio2/d;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio2/d;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/radio2/d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/radio2/d;->c:Lcom/apple/android/music/common/S0;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/radio2/d;->d:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->d(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
