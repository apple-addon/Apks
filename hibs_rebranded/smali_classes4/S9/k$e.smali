.class public LS9/k$e;
.super LS9/k$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS9/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:J

.field public final f:I

.field public final g:J

.field public h:I

.field public i:I


# direct methods
.method public constructor <init>(LX9/i;Ljava/lang/String;IJIJ)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LS9/k$c;-><init>(LX9/i;)V

    .line 3
    iput-object p2, p0, LS9/k$e;->c:Ljava/lang/String;

    .line 4
    iput p3, p0, LS9/k$e;->d:I

    .line 5
    iput-wide p4, p0, LS9/k$e;->e:J

    .line 6
    iput p6, p0, LS9/k$e;->f:I

    .line 7
    iput-wide p7, p0, LS9/k$e;->g:J

    return-void
.end method

.method public synthetic constructor <init>(LX9/i;Ljava/lang/String;IJIJLS9/k$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p8}, LS9/k$e;-><init>(LX9/i;Ljava/lang/String;IJIJ)V

    return-void
.end method


# virtual methods
.method public b(LX9/i;)I
    .locals 4

    .line 1
    iget-object v0, p0, LS9/k$e;->c:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p1}, Laa/j;->P(LX9/i;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1, v0}, Laa/j;->B(LX9/i;I)V

    .line 11
    .line 12
    .line 13
    iget v0, p0, LS9/k$e;->d:I

    .line 14
    .line 15
    int-to-long v0, v0

    .line 16
    iget-wide v2, p0, LS9/k$e;->e:J

    .line 17
    .line 18
    invoke-static {p1, v0, v1, v2, v3}, Laa/f;->e(LX9/i;JJ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p1, v0}, Laa/j;->A(LX9/i;I)V

    .line 23
    .line 24
    .line 25
    iget v0, p0, LS9/k$e;->f:I

    .line 26
    .line 27
    int-to-long v0, v0

    .line 28
    iget-wide v2, p0, LS9/k$e;->g:J

    .line 29
    .line 30
    invoke-static {p1, v0, v1, v2, v3}, Laa/f;->e(LX9/i;JJ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {p1, v0}, Laa/j;->C(LX9/i;I)V

    .line 35
    .line 36
    .line 37
    iget v0, p0, LS9/k$e;->h:I

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-static {p1, v0}, Laa/j;->y(LX9/i;I)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget v0, p0, LS9/k$e;->i:I

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-static {p1, v0}, Laa/j;->z(LX9/i;I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-static {p1}, Laa/j;->D(LX9/i;)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    return p1
.end method

.method public e(Ljava/lang/String;)LS9/k$e;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$c;->d()LX9/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, LS9/k$e;->h:I

    .line 13
    .line 14
    return-object p0
.end method

.method public f(I)LS9/k$e;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS9/k$e;->i:I

    .line 5
    .line 6
    return-object p0
.end method
