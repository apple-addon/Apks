.class public final synthetic Lcom/apple/android/music/search2/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lkotlin/jvm/internal/D;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lcom/apple/android/music/search2/SearchLandingEpoxyController;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lkotlin/jvm/internal/D;IILcom/apple/android/music/search2/SearchLandingEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search2/h;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search2/h;->b:Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search2/h;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/search2/h;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/search2/h;->e:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lcom/apple/android/music/Y0;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/search2/h;->a:Ljava/util/List;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/search2/h;->b:Lkotlin/jvm/internal/D;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/search2/h;->e:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 12
    .line 13
    iget v2, p0, Lcom/apple/android/music/search2/h;->c:I

    .line 14
    .line 15
    iget v3, p0, Lcom/apple/android/music/search2/h;->d:I

    .line 16
    .line 17
    move v7, p3

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->e(Ljava/util/List;Lkotlin/jvm/internal/D;IILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
