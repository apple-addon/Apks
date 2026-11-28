.class public final LPc/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPc/s$c;


# annotations
.annotation build LPc/l;
.end annotation

.annotation build Lac/h0;
    version = "1.3"
.end annotation


# static fields
.field public static final b:LPc/p;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LPc/p;

    .line 2
    .line 3
    invoke-direct {v0}, LPc/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LPc/p;->b:LPc/p;

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    sput-wide v0, LPc/p;->c:J

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final f()J
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, LPc/p;->c:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    return-wide v0
.end method


# virtual methods
.method public bridge synthetic a()LPc/d;
    .locals 2

    .line 1
    invoke-virtual {p0}, LPc/p;->e()J

    move-result-wide v0

    invoke-static {v0, v1}, LPc/s$b$a;->d(J)LPc/s$b$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LPc/r;
    .locals 2

    .line 2
    invoke-virtual {p0}, LPc/p;->e()J

    move-result-wide v0

    invoke-static {v0, v1}, LPc/s$b$a;->d(J)LPc/s$b$a;

    move-result-object v0

    return-object v0
.end method

.method public final b(JJ)J
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, LPc/m;->c(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p1, p2}, LPc/s$b$a;->g(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final c(JJ)J
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, LPc/m;->g(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public final d(J)J
    .locals 2

    .line 1
    invoke-direct {p0}, LPc/p;->f()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1, p1, p2}, LPc/m;->e(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public e()J
    .locals 2

    .line 1
    invoke-direct {p0}, LPc/p;->f()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, LPc/s$b$a;->g(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "TimeSource(System.nanoTime())"

    .line 2
    .line 3
    return-object v0
.end method
