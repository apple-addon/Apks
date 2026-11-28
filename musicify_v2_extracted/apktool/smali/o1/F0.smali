.class public final Lo1/F0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:I

.field public b:[Lm1/F0;

.field public c:[F

.field public d:[B

.field public final e:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Lo1/O0<",
            "Lo1/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public final f:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Lm1/F0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x20

    .line 5
    .line 6
    new-array v1, v0, [Lm1/F0;

    .line 7
    .line 8
    iput-object v1, p0, Lo1/F0;->b:[Lm1/F0;

    .line 9
    .line 10
    new-array v1, v0, [F

    .line 11
    .line 12
    iput-object v1, p0, Lo1/F0;->c:[F

    .line 13
    .line 14
    new-array v0, v0, [B

    .line 15
    .line 16
    iput-object v0, p0, Lo1/F0;->d:[B

    .line 17
    .line 18
    invoke-static {}, LF/Y;->a()LF/L;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lo1/F0;->e:LF/L;

    .line 23
    .line 24
    invoke-static {}, LF/Y;->a()LF/L;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lo1/F0;->f:LF/L;

    .line 29
    .line 30
    return-void
.end method
