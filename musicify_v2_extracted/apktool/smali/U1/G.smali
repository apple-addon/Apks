.class public final LU1/G;
.super LZ1/f;
.source "MusicApp"


# instance fields
.field public final k:LO1/c;

.field public l:J


# direct methods
.method public constructor <init>(LO1/c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LZ1/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU1/G;->k:LO1/c;

    .line 5
    .line 6
    const/16 p1, 0xf

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0, v0, p1}, LO1/b;->b(III)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, LU1/G;->l:J

    .line 14
    .line 15
    sget-object p1, LO1/n;->Ltr:LO1/n;

    .line 16
    .line 17
    new-instance p1, LI3/W;

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-direct {p1, p0, v0}, LI3/W;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LZ1/f;->a:LI3/W;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Float;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, LZ1/f;->c(Ljava/lang/Float;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
