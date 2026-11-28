.class public final LAk/C$a;
.super Ljk/C;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ljk/C;

.field public final b:Ljk/w;


# direct methods
.method public constructor <init>(Ljk/C;Ljk/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljk/C;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/C$a;->a:Ljk/C;

    .line 5
    .line 6
    iput-object p2, p0, LAk/C$a;->b:Ljk/w;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LAk/C$a;->a:Ljk/C;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljk/C;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final b()Ljk/w;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/C$a;->b:Ljk/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(Lwk/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LAk/C$a;->a:Ljk/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljk/C;->c(Lwk/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
