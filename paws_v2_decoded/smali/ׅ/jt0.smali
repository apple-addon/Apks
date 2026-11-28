.class public final Lׅ/jt0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final A:Lokio/Buffer;

.field public final B:Z

.field public X:Ljava/util/zip/Inflater;

.field public x:Lokio/InflaterSource;


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/jt0;->B:Z

    .line 5
    .line 6
    new-instance p1, Lokio/Buffer;

    .line 7
    .line 8
    invoke-direct {p1}, Lokio/Buffer;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/jt0;->A:Lokio/Buffer;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jt0;->x:Lokio/InflaterSource;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lokio/InflaterSource;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/jt0;->x:Lokio/InflaterSource;

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/jt0;->X:Ljava/util/zip/Inflater;

    .line 12
    .line 13
    return-void
.end method
