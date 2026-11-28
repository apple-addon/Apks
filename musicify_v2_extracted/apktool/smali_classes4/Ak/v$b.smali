.class public final LAk/v$b;
.super Ljk/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljk/F;

.field public final b:Lwk/C;

.field public c:Ljava/io/IOException;


# direct methods
.method public constructor <init>(Ljk/F;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljk/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/v$b;->a:Ljk/F;

    .line 5
    .line 6
    new-instance v0, LAk/v$b$a;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljk/F;->h()Lwk/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p0, p1}, LAk/v$b$a;-><init>(LAk/v$b;Lwk/h;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LAk/v$b;->b:Lwk/C;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget-object p0, p0, LAk/v$b;->a:Ljk/F;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljk/F;->b()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final c()Ljk/w;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/v$b;->a:Ljk/F;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljk/F;->c()Ljk/w;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final close()V
    .locals 0

    .line 1
    iget-object p0, p0, LAk/v$b;->a:Ljk/F;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljk/F;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h()Lwk/h;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/v$b;->b:Lwk/C;

    .line 2
    .line 3
    return-object p0
.end method
