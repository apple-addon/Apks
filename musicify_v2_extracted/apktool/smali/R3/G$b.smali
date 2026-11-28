.class public final LR3/G$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LF3/f$a;

.field public final b:LA6/k;

.field public final c:Landroidx/media3/exoplayer/drm/d;

.field public final d:LV3/h;

.field public final e:I


# direct methods
.method public constructor <init>(LF3/f$a;LZ3/k;)V
    .locals 3

    .line 1
    new-instance v0, LA6/k;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LA6/k;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Landroidx/media3/exoplayer/drm/d;

    .line 7
    .line 8
    invoke-direct {p2}, Landroidx/media3/exoplayer/drm/d;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, LV3/h;

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    invoke-direct {v1, v2}, LV3/h;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LR3/G$b;->a:LF3/f$a;

    .line 21
    .line 22
    iput-object v0, p0, LR3/G$b;->b:LA6/k;

    .line 23
    .line 24
    iput-object p2, p0, LR3/G$b;->c:Landroidx/media3/exoplayer/drm/d;

    .line 25
    .line 26
    iput-object v1, p0, LR3/G$b;->d:LV3/h;

    .line 27
    .line 28
    const/high16 p1, 0x100000

    .line 29
    .line 30
    iput p1, p0, LR3/G$b;->e:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final b(Lz3/w;)LR3/v;
    .locals 9

    .line 1
    iget-object v0, p1, Lz3/w;->b:Lz3/w$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LR3/G;

    .line 7
    .line 8
    iget-object v0, p0, LR3/G$b;->c:Landroidx/media3/exoplayer/drm/d;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/drm/l;->get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget-object v6, p0, LR3/G$b;->d:LV3/h;

    .line 15
    .line 16
    iget-object v4, p0, LR3/G$b;->b:LA6/k;

    .line 17
    .line 18
    iget v7, p0, LR3/G$b;->e:I

    .line 19
    .line 20
    iget-object v3, p0, LR3/G$b;->a:LF3/f$a;

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    move-object v2, p1

    .line 24
    invoke-direct/range {v1 .. v8}, LR3/G;-><init>(Lz3/w;LF3/f$a;LA6/k;Landroidx/media3/exoplayer/drm/k;LV3/i;ILz3/r;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method
