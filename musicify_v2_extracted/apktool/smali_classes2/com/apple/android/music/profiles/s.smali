.class public final synthetic Lcom/apple/android/music/profiles/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/s;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/s;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/profiles/s;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/s;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/profiles/s;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/s;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/profiles/s;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/profiles/s;->c:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/profiles/s;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget v4, p0, Lcom/apple/android/music/profiles/s;->e:I

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->B(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method
