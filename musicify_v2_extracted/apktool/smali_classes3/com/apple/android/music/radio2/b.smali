.class public final synthetic Lcom/apple/android/music/radio2/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:Lcom/apple/android/music/radio2/RadioEpoxyController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/b;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/radio2/b;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/radio2/b;->e:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/apple/android/music/radio2/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iget v2, p0, Lcom/apple/android/music/radio2/b;->c:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/radio2/b;->a:Lcom/apple/android/music/common/S0;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/radio2/b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/radio2/b;->e:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController;->h(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
