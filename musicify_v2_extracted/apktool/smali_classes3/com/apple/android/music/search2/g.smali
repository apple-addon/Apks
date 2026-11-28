.class public final synthetic Lcom/apple/android/music/search2/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic g:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/D;IIILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search2/g;->a:Lkotlin/jvm/internal/D;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/search2/g;->b:I

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search2/g;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/search2/g;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/search2/g;->e:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/search2/g;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/search2/g;->g:Landroid/view/View;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object v5, p0, Lcom/apple/android/music/search2/g;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/search2/g;->a:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/search2/g;->e:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/search2/g;->b:I

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/search2/g;->c:I

    .line 10
    .line 11
    iget v3, p0, Lcom/apple/android/music/search2/g;->d:I

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/search2/g;->g:Landroid/view/View;

    .line 14
    .line 15
    move-object v7, p1

    .line 16
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->f(Lkotlin/jvm/internal/D;IIILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
