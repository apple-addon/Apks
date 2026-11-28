.class public final LZ2/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX2/k;


# instance fields
.field public a:LX2/s;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LX2/s$a;->a:LX2/s$a;

    .line 5
    .line 6
    iput-object v0, p0, LZ2/O;->a:LX2/s;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LX2/s;
    .locals 0

    .line 1
    iget-object p0, p0, LZ2/O;->a:LX2/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LX2/k;
    .locals 1

    .line 1
    new-instance v0, LZ2/O;

    .line 2
    .line 3
    invoke-direct {v0}, LZ2/O;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LZ2/O;->a:LX2/s;

    .line 7
    .line 8
    iput-object p0, v0, LZ2/O;->a:LX2/s;

    .line 9
    .line 10
    return-object v0
.end method

.method public final c(LX2/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/O;->a:LX2/s;

    .line 2
    .line 3
    return-void
.end method
