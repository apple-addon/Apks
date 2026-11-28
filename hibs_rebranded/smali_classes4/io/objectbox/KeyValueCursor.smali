.class public Lio/objectbox/KeyValueCursor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation build Ljavax/annotation/concurrent/NotThreadSafe;
.end annotation


# static fields
.field public static final b:I = 0x1

.field public static final c:I = 0x2

.field public static final d:I = 0x4


# instance fields
.field public final a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 5
    .line 6
    return-void
.end method

.method public static native nativeDestroy(J)V
.end method

.method public static native nativeGetCurrent(J)[B
.end method

.method public static native nativeGetEqualOrGreater(JJ)[B
.end method

.method public static native nativeGetFirst(J)[B
.end method

.method public static native nativeGetKey(J)J
.end method

.method public static native nativeGetKey(JJ)V
.end method

.method public static native nativeGetLast(J)[B
.end method

.method public static native nativeGetLongKey(JJ)[B
.end method

.method public static native nativeGetNext(J)[B
.end method

.method public static native nativeGetPrev(J)[B
.end method

.method public static native nativePutLongKey(JJ[B)V
.end method

.method public static native nativeRemoveAt(JJ)Z
.end method

.method public static native nativeSeek(JJ)Z
.end method


# virtual methods
.method public c(J)[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/KeyValueCursor;->nativeGetLongKey(JJ)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public close()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeDestroy(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeGetCurrent(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(J)[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/KeyValueCursor;->nativeGetEqualOrGreater(JJ)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public g()[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeGetFirst(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeGetKey(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public j()[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeGetLast(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeGetNext(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m()[B
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lio/objectbox/KeyValueCursor;->nativeGetPrev(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public p(J[B)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2, p3}, Lio/objectbox/KeyValueCursor;->nativePutLongKey(JJ[B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/KeyValueCursor;->nativeRemoveAt(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public u(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/KeyValueCursor;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, Lio/objectbox/KeyValueCursor;->nativeSeek(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
