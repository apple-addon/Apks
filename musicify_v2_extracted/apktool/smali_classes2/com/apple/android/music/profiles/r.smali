.class public final synthetic Lcom/apple/android/music/profiles/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(IILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lcom/apple/android/music/profiles/r;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p5, p0, Lcom/apple/android/music/profiles/r;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p1, p0, Lcom/apple/android/music/profiles/r;->c:I

    .line 9
    .line 10
    iput-object p6, p0, Lcom/apple/android/music/profiles/r;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p3, p0, Lcom/apple/android/music/profiles/r;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iput p2, p0, Lcom/apple/android/music/profiles/r;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/r;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 2
    .line 3
    iget v2, p0, Lcom/apple/android/music/profiles/r;->c:I

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/profiles/r;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/profiles/r;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/profiles/r;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget v5, p0, Lcom/apple/android/music/profiles/r;->f:I

    .line 12
    .line 13
    move-object v6, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->o(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
