.class public final LAk/v$c;
.super Ljk/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:Ljk/w;

.field public final b:J


# direct methods
.method public constructor <init>(Ljk/w;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljk/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/v$c;->a:Ljk/w;

    .line 5
    .line 6
    iput-wide p2, p0, LAk/v$c;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, LAk/v$c;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c()Ljk/w;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/v$c;->a:Ljk/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Lwk/h;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "Cannot read raw response body of a converted body."

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
