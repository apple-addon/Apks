.class public final synthetic Lcom/apple/android/music/radio2/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/StationEvent;

.field public final synthetic b:Lcom/apple/android/music/common/S0;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/e;->a:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/e;->b:Lcom/apple/android/music/common/S0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/e;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/radio2/e;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio2/e;->a:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/radio2/e;->b:Lcom/apple/android/music/common/S0;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/radio2/e;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/radio2/e;->d:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->i(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
