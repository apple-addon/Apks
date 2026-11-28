.class public final Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;-><init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/o;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getMDuplicateIds$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/Map;->clear()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
