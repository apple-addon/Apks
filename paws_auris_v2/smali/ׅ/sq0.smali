.class public final Lׅ/sq0;
.super Lׅ/jr0;
.source "_"


# instance fields
.field public final B:Lׅ/rq0;

.field public final В:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lׅ/rq0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/sq0;->В:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/sq0;->B:Lׅ/rq0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final y(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sq0;->В:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sq0;->B:Lׅ/rq0;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v1, p1, v0}, Lׅ/rq0;->Н(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    :goto_0
    return-void
.end method

.method public final Х(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sq0;->В:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sq0;->B:Lׅ/rq0;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v1, p1, v0}, Lׅ/rq0;->K(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    :goto_0
    return-void
.end method
