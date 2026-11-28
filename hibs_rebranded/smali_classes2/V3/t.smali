.class public LV3/t;
.super LV3/A;
.source "SourceFile"


# static fields
.field public static final a:LV3/t;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LV3/t;

    .line 2
    .line 3
    invoke-direct {v0}, LV3/t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV3/t;->a:LV3/t;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LV3/A;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static t1()LV3/t;
    .locals 1

    .line 1
    sget-object v0, LV3/t;->a:LV3/t;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public H0()LV3/o;
    .locals 1

    .line 1
    sget-object v0, LV3/o;->e:LV3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public d0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "null"

    .line 2
    .line 3
    return-object v0
.end method

.method public e0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-eq p1, p0, :cond_1

    .line 2
    .line 3
    instance-of p1, p1, LV3/t;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 11
    :goto_1
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    sget-object v0, LV3/o;->e:LV3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i1()LG3/m;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "requireNonNull() called on `NullNode`"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, LG3/m;->S(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LG3/m;

    .line 11
    .line 12
    return-object v0
.end method

.method public final j(Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public l()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, LV3/t;->a:LV3/t;

    .line 2
    .line 3
    return-object v0
.end method
