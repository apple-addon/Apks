.class public final Le9/l;
.super Lb9/B;
.source "SourceFile"


# instance fields
.field public final b:Lb9/r;

.field public final c:Lokio/BufferedSource;


# direct methods
.method public constructor <init>(Lb9/r;Lokio/BufferedSource;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le9/l;->b:Lb9/r;

    .line 5
    .line 6
    iput-object p2, p0, Le9/l;->c:Lokio/BufferedSource;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public i()J
    .locals 2

    .line 1
    iget-object v0, p0, Le9/l;->b:Lb9/r;

    .line 2
    .line 3
    invoke-static {v0}, Le9/k;->c(Lb9/r;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public j()Lb9/u;
    .locals 2

    .line 1
    iget-object v0, p0, Le9/l;->b:Lb9/r;

    .line 2
    .line 3
    const-string v1, "Content-Type"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lb9/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {v0}, Lb9/u;->c(Ljava/lang/String;)Lb9/u;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return-object v0
.end method

.method public s()Lokio/BufferedSource;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/l;->c:Lokio/BufferedSource;

    .line 2
    .line 3
    return-object v0
.end method
