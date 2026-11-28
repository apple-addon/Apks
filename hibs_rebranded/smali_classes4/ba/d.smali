.class public Lba/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LV9/c;
.end annotation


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

.method public static a(Lio/objectbox/query/Query;J)V
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/objectbox/query/Query<",
            "TT;>;J)V"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/query/Query;->nativeFindFirst(JJ)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static b()V
    .locals 1
    .annotation build LV9/c;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lba/V;->j:Z

    .line 3
    .line 4
    return-void
.end method
