.class public final LO3/u$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO3/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final g:LO3/u$c;


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:LC3/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/T<",
            "Lz3/r;",
            ">;"
        }
    .end annotation
.end field

.field public e:Z

.field public f:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LO3/u$c;

    .line 2
    .line 3
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    invoke-direct/range {v0 .. v6}, LO3/u$c;-><init>(JJJ)V

    .line 19
    .line 20
    .line 21
    sput-object v0, LO3/u$c;->g:LO3/u$c;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(JJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LO3/u$c;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, LO3/u$c;->b:J

    .line 7
    .line 8
    iput-wide p5, p0, LO3/u$c;->c:J

    .line 9
    .line 10
    new-instance p1, LC3/T;

    .line 11
    .line 12
    invoke-direct {p1}, LC3/T;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LO3/u$c;->d:LC3/T;

    .line 16
    .line 17
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    iput-wide p1, p0, LO3/u$c;->f:J

    .line 23
    .line 24
    return-void
.end method
