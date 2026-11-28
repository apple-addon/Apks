.class public final synthetic LJ4/S3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LJ4/S3;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget-wide v0, p0, LJ4/S3;->a:J

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, LJ4/n4;->seekTo(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
