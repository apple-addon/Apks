.class public final LH4/e$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:I

.field public final b:J


# direct methods
.method public constructor <init>(IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LH4/e$a;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, LH4/e$a;->b:J

    .line 7
    .line 8
    return-void
.end method

.method public static a(LZ3/j;LC3/K;)LH4/e$a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, LC3/K;->a:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    invoke-virtual {p0, v0, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v1}, LC3/K;->N(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, LC3/K;->m()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-virtual {p1}, LC3/K;->r()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    new-instance p1, LH4/e$a;

    .line 21
    .line 22
    invoke-direct {p1, p0, v0, v1}, LH4/e$a;-><init>(IJ)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method
