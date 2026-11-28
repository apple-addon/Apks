.class public final Lc9/b$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "g"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:J

.field public final c:[Lokio/Source;

.field public final d:[J

.field public final synthetic e:Lc9/b;


# direct methods
.method public constructor <init>(Lc9/b;Ljava/lang/String;J[Lokio/Source;[J)V
    .locals 0

    .line 2
    iput-object p1, p0, Lc9/b$g;->e:Lc9/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lc9/b$g;->a:Ljava/lang/String;

    .line 4
    iput-wide p3, p0, Lc9/b$g;->b:J

    .line 5
    iput-object p5, p0, Lc9/b$g;->c:[Lokio/Source;

    .line 6
    iput-object p6, p0, Lc9/b$g;->d:[J

    return-void
.end method

.method public synthetic constructor <init>(Lc9/b;Ljava/lang/String;J[Lokio/Source;[JLc9/b$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lc9/b$g;-><init>(Lc9/b;Ljava/lang/String;J[Lokio/Source;[J)V

    return-void
.end method

.method public static synthetic c(Lc9/b$g;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/b$g;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public close()V
    .locals 4

    .line 1
    iget-object v0, p0, Lc9/b$g;->c:[Lokio/Source;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-static {v3}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public e()Lc9/b$e;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc9/b$g;->e:Lc9/b;

    .line 2
    .line 3
    iget-object v1, p0, Lc9/b$g;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lc9/b$g;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3}, Lc9/b;->i(Lc9/b;Ljava/lang/String;J)Lc9/b$e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f(I)J
    .locals 3

    .line 1
    iget-object v0, p0, Lc9/b$g;->d:[J

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method

.method public g(I)Lokio/Source;
    .locals 1

    .line 1
    iget-object v0, p0, Lc9/b$g;->c:[Lokio/Source;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lc9/b$g;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
