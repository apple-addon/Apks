.class public abstract LM0/y;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:J

.field public b:LM0/y;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 3
    invoke-static {}, LM0/n;->j()LM0/g;

    move-result-object v0

    invoke-virtual {v0}, LM0/g;->g()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, LM0/y;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, LM0/y;->a:J

    return-void
.end method


# virtual methods
.method public abstract a(LM0/y;)V
.end method

.method public abstract b()LM0/y;
.end method

.method public c(J)LM0/y;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/y;->b()LM0/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iput-wide p1, p0, LM0/y;->a:J

    .line 6
    .line 7
    return-object p0
.end method
