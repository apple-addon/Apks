.class public final LR3/E;
.super LZ3/w;
.source "MusicApp"


# instance fields
.field public final synthetic b:LR3/F;


# direct methods
.method public constructor <init>(LR3/F;LZ3/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR3/E;->b:LR3/F;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LZ3/w;-><init>(LZ3/F;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getDurationUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/E;->b:LR3/F;

    .line 2
    .line 3
    iget-wide v0, p0, LR3/F;->f0:J

    .line 4
    .line 5
    return-wide v0
.end method
