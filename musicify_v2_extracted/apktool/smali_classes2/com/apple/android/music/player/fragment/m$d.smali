.class public final Lcom/apple/android/music/player/fragment/m$d;
.super Landroidx/databinding/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/m;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m$d;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/databinding/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/databinding/h;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m$d;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/m;->g:Landroidx/databinding/k;

    .line 4
    .line 5
    iget v0, v0, Landroidx/databinding/k;->a:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, p0}, Landroidx/databinding/h;->removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/o;->startPostponedEnterTransition()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
