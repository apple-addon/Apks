.class public final LV/B;
.super LV/K;
.source "MusicApp"


# instance fields
.field public final synthetic f:LV/P;


# direct methods
.method public constructor <init>(LV/P;IILV/A;LV/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV/B;->f:LV/P;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p5}, LV/K;-><init>(LV/P;IILV/A;LV/S;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(I[LV/I;Ljava/util/List;I)LV/J;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "LV/I;",
            "Ljava/util/List<",
            "LV/c;",
            ">;I)",
            "LV/J;"
        }
    .end annotation

    .line 1
    new-instance v0, LV/J;

    .line 2
    .line 3
    iget-object v3, p0, LV/B;->f:LV/P;

    .line 4
    .line 5
    move v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v4, p3

    .line 8
    move v5, p4

    .line 9
    invoke-direct/range {v0 .. v5}, LV/J;-><init>(I[LV/I;LV/P;Ljava/util/List;I)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
