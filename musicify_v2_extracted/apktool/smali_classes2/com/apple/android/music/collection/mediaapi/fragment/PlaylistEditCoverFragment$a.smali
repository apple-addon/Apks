.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "LV0/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$a;->a:Lz0/t0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$a;->a:Lz0/t0;

    .line 4
    .line 5
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LV0/y;

    .line 10
    .line 11
    iget-wide v0, p0, LV0/y;->a:J

    .line 12
    .line 13
    new-instance p0, LV0/y;

    .line 14
    .line 15
    invoke-direct {p0, v0, v1}, LV0/y;-><init>(J)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method
