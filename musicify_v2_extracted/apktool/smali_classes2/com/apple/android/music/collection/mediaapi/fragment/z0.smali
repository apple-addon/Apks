.class public final Lcom/apple/android/music/collection/mediaapi/fragment/z0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Landroidx/lifecycle/g0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LG5/d;


# direct methods
.method public constructor <init>(LG5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/z0;->a:LG5/d;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/z0;->a:LG5/d;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 4
    .line 5
    iget-object p0, p0, LG5/d;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LO4/s;

    .line 8
    .line 9
    return-object p0
.end method
