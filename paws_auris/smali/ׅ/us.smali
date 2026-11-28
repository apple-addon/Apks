.class public abstract Lׅ/us;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final synthetic В:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final В(Lׅ/fn1;ILׅ/uh;)Lׅ/gn1;
    .locals 14

    .line 1
    new-instance v0, Lׅ/gn1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/fn1;->В:Lׅ/kn1;

    .line 4
    .line 5
    sget-object v2, Lׅ/kn1;->B:Lׅ/kn1;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    const/4 v13, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    const/4 v13, 0x1

    .line 14
    :goto_0
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v2

    .line 18
    move-wide v6, v4

    .line 19
    move-wide v8, v4

    .line 20
    move-wide v10, v4

    .line 21
    move-object v1, p0

    .line 22
    move v12, p1

    .line 23
    invoke-direct/range {v0 .. v13}, Lׅ/gn1;-><init>(Lׅ/fn1;IIJJJJII)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method
