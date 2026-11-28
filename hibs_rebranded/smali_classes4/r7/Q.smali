.class public Lr7/Q;
.super Lr7/E;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lr7/L;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lr7/E;-><init>(Lr7/L;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Lr7/E;->q(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public k(Lr7/G;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lr7/Q;->s(Lr7/G;)Lr7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lr7/G;->j(Lr7/G;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public s(Lr7/G;)Lr7/G;
    .locals 0

    .line 1
    return-object p1
.end method
