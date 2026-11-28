.class public final LAk/v$b$a;
.super Lwk/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAk/v$b;-><init>(Ljk/F;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:LAk/v$b;


# direct methods
.method public constructor <init>(LAk/v$b;Lwk/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAk/v$b$a;->b:LAk/v$b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lwk/n;-><init>(Lwk/I;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final m0(Lwk/f;J)J
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lwk/n;->m0(Lwk/f;J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide p0

    .line 6
    :catch_0
    move-exception p1

    .line 7
    iget-object p0, p0, LAk/v$b$a;->b:LAk/v$b;

    .line 8
    .line 9
    iput-object p1, p0, LAk/v$b;->c:Ljava/io/IOException;

    .line 10
    .line 11
    throw p1
.end method
