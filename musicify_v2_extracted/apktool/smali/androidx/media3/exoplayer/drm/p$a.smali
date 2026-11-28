.class public final Landroidx/media3/exoplayer/drm/p$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:[B

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/p$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/util/List;[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p4, p0, Landroidx/media3/exoplayer/drm/p$a;->a:[B

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/p$a;->b:Ljava/lang/String;

    .line 4
    iput p1, p0, Landroidx/media3/exoplayer/drm/p$a;->c:I

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/p$a;->d:Ljava/util/List;

    return-void
.end method
