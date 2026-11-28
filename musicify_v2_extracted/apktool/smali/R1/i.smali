.class public final LR1/i;
.super LO0/i$c;
.source "MusicApp"


# instance fields
.field public L:LR1/b$k;

.field public final M:LR1/h;


# direct methods
.method public constructor <init>(LR1/b$k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR1/i;->L:LR1/b$k;

    .line 5
    .line 6
    new-instance p1, LR1/h;

    .line 7
    .line 8
    invoke-direct {p1, p0}, LR1/h;-><init>(LR1/i;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LR1/i;->M:LR1/h;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final j2()V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/i;->L:LR1/b$k;

    .line 2
    .line 3
    iget-object p0, p0, LR1/i;->M:LR1/h;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, LR1/b$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final k2()V
    .locals 1

    .line 1
    iget-object p0, p0, LR1/i;->L:LR1/b$k;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, LR1/b$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    return-void
.end method
