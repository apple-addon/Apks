.class public Lv4/i;
.super Lb9/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv4/i$b;
    }
.end annotation


# instance fields
.field public final b:Lb9/B;

.field public final c:Lv4/i$b;

.field public d:Lokio/BufferedSource;


# direct methods
.method public constructor <init>(Lb9/B;Lv4/i$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv4/i;->b:Lb9/B;

    .line 5
    .line 6
    iput-object p2, p0, Lv4/i;->c:Lv4/i$b;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic C(Lv4/i;)Lb9/B;
    .locals 0

    .line 1
    iget-object p0, p0, Lv4/i;->b:Lb9/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D(Lv4/i;)Lv4/i$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lv4/i;->c:Lv4/i$b;

    .line 2
    .line 3
    return-object p0
.end method

.method private H(Lokio/Source;)Lokio/Source;
    .locals 1

    .line 1
    new-instance v0, Lv4/i$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lv4/i$a;-><init>(Lv4/i;Lokio/Source;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public i()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lv4/i;->b:Lb9/B;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/B;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public j()Lb9/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lv4/i;->b:Lb9/B;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/B;->j()Lb9/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s()Lokio/BufferedSource;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lv4/i;->d:Lokio/BufferedSource;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lv4/i;->b:Lb9/B;

    .line 6
    .line 7
    invoke-virtual {v0}, Lb9/B;->s()Lokio/BufferedSource;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lv4/i;->H(Lokio/Source;)Lokio/Source;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lv4/i;->d:Lokio/BufferedSource;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lv4/i;->d:Lokio/BufferedSource;

    .line 22
    .line 23
    return-object v0
.end method
