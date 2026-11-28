.class public final Landroidx/media3/exoplayer/c$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI3/g0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LR3/s;

.field public c:Lz3/M;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LR3/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/c$d;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/c$d;->b:LR3/s;

    .line 7
    .line 8
    iget-object p1, p2, LR3/s;->o:LR3/s$a;

    .line 9
    .line 10
    iput-object p1, p0, Landroidx/media3/exoplayer/c$d;->c:Lz3/M;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lz3/M;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/c$d;->c:Lz3/M;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUid()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/c$d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method
