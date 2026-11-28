.class public LV3/e;
.super LV3/A;
.source "SourceFile"


# static fields
.field public static final b:LV3/e;

.field public static final c:LV3/e;

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV3/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LV3/e;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LV3/e;->b:LV3/e;

    .line 8
    .line 9
    new-instance v0, LV3/e;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, LV3/e;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LV3/e;->c:LV3/e;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV3/A;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LV3/e;->a:Z

    .line 5
    .line 6
    return-void
.end method

.method public static t1()LV3/e;
    .locals 1

    .line 1
    sget-object v0, LV3/e;->c:LV3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static u1()LV3/e;
    .locals 1

    .line 1
    sget-object v0, LV3/e;->b:LV3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static v1(Z)LV3/e;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, LV3/e;->b:LV3/e;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p0, LV3/e;->c:LV3/e;

    .line 7
    .line 8
    :goto_0
    return-object p0
.end method


# virtual methods
.method public H0()LV3/o;
    .locals 1

    .line 1
    sget-object v0, LV3/o;->c:LV3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public U()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/e;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public V(Z)Z
    .locals 0

    .line 1
    iget-boolean p1, p0, LV3/e;->a:Z

    .line 2
    .line 3
    return p1
.end method

.method public X(D)D
    .locals 0

    .line 1
    iget-boolean p1, p0, LV3/e;->a:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-wide/16 p1, 0x0

    .line 9
    .line 10
    :goto_0
    return-wide p1
.end method

.method public Z(I)I
    .locals 0

    .line 1
    iget-boolean p1, p0, LV3/e;->a:Z

    .line 2
    .line 3
    return p1
.end method

.method public c0(J)J
    .locals 0

    .line 1
    iget-boolean p1, p0, LV3/e;->a:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-wide/16 p1, 0x1

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-wide/16 p1, 0x0

    .line 9
    .line 10
    :goto_0
    return-wide p1
.end method

.method public d0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/e;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "true"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "false"

    .line 9
    .line 10
    :goto_0
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    instance-of v2, p1, LV3/e;

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    return v1

    .line 14
    :cond_2
    iget-boolean v2, p0, LV3/e;->a:Z

    .line 15
    .line 16
    check-cast p1, LV3/e;

    .line 17
    .line 18
    iget-boolean p1, p1, LV3/e;->a:Z

    .line 19
    .line 20
    if-ne v2, p1, :cond_3

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_3
    const/4 v0, 0x0

    .line 24
    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/e;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    :goto_0
    return v0
.end method

.method public final j(Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean p2, p0, LV3/e;->a:Z

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->P2(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public j0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/e;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public l()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/e;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 9
    .line 10
    :goto_0
    return-object v0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-boolean v0, p0, LV3/e;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LV3/e;->b:LV3/e;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, LV3/e;->c:LV3/e;

    .line 9
    .line 10
    :goto_0
    return-object v0
.end method
