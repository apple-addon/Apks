.class public abstract LH3/g;
.super LH3/a;
.source "MusicApp"


# instance fields
.field public b:J

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public g()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LH3/a;->a:I

    .line 3
    .line 4
    const-wide/16 v1, 0x0

    .line 5
    .line 6
    iput-wide v1, p0, LH3/g;->b:J

    .line 7
    .line 8
    iput-boolean v0, p0, LH3/g;->c:Z

    .line 9
    .line 10
    return-void
.end method

.method public abstract n()V
.end method
