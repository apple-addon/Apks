.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;
.super Lw5/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateSearchWidgetIcon(Landroid/widget/ImageView;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lw5/d;

.field public final synthetic c:Landroid/widget/ImageView;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Lw5/d;Landroid/widget/ImageView;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;->b:Lw5/d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;->c:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;->d:I

    .line 6
    .line 7
    invoke-direct {p0}, Lw5/c;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;->b:Lw5/d;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lw5/d;->c(Lw5/c;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;->c:Landroid/widget/ImageView;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;->d:I

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
