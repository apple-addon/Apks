.class public final Lz8/f$b;
.super Lz8/f$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final d:J

.field public final e:J

.field public final f:D


# direct methods
.method public constructor <init>(Ljava/lang/String;LH8/b;JJ)V
    .locals 4

    .line 1
    long-to-double v0, p3

    .line 2
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 3
    .line 4
    mul-double/2addr v0, v2

    .line 5
    long-to-double v2, p5

    .line 6
    div-double/2addr v0, v2

    .line 7
    sget-object v2, Lz8/f$a$a;->PROGRESS_EVENT:Lz8/f$a$a;

    .line 8
    .line 9
    invoke-direct {p0, v2, p2, p1}, Lz8/f$a;-><init>(Lz8/f$a$a;LH8/b;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-wide p3, p0, Lz8/f$b;->d:J

    .line 13
    .line 14
    iput-wide p5, p0, Lz8/f$b;->e:J

    .line 15
    .line 16
    iput-wide v0, p0, Lz8/f$b;->f:D

    .line 17
    .line 18
    return-void
.end method
