.class public final LPc/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPc/r;


# annotations
.annotation build LPc/l;
.end annotation


# instance fields
.field public final a:LPc/r;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:J


# direct methods
.method public constructor <init>(LPc/r;J)V
    .locals 1

    .line 1
    const-string v0, "mark"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LPc/c;->a:LPc/r;

    iput-wide p2, p0, LPc/c;->b:J

    return-void
.end method

.method public synthetic constructor <init>(LPc/r;JLzc/w;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3}, LPc/c;-><init>(LPc/r;J)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 4

    .line 1
    iget-object v0, p0, LPc/c;->a:LPc/r;

    .line 2
    .line 3
    invoke-interface {v0}, LPc/r;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, LPc/c;->b:J

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LPc/e;->e0(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public b()Z
    .locals 1

    .line 1
    invoke-static {p0}, LPc/r$a;->b(LPc/r;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public c()Z
    .locals 1

    .line 1
    invoke-static {p0}, LPc/r$a;->a(LPc/r;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, LPc/c;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e()LPc/r;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LPc/c;->a:LPc/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public s(J)LPc/r;
    .locals 4
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LPc/c;

    .line 2
    .line 3
    iget-object v1, p0, LPc/c;->a:LPc/r;

    .line 4
    .line 5
    iget-wide v2, p0, LPc/c;->b:J

    .line 6
    .line 7
    invoke-static {v2, v3, p1, p2}, LPc/e;->f0(JJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, v1, p1, p2, v2}, LPc/c;-><init>(LPc/r;JLzc/w;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public u(J)LPc/r;
    .locals 0
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, LPc/r$a;->c(LPc/r;J)LPc/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
