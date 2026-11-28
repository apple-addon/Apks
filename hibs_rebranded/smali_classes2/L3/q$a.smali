.class public final LL3/q$a;
.super LL3/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL3/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/d<",
        "LV3/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final f:LL3/q$a;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LL3/q$a;

    .line 2
    .line 3
    invoke-direct {v0}, LL3/q$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL3/q$a;->f:LL3/q$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    const-class v1, LV3/a;

    .line 4
    .line 5
    invoke-direct {p0, v1, v0}, LL3/d;-><init>(Ljava/lang/Class;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static A0()LL3/q$a;
    .locals 1

    .line 1
    sget-object v0, LL3/q$a;->f:LL3/q$a;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/q$a;->y0(Lcom/fasterxml/jackson/core/l;LG3/g;)LV3/a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    check-cast p3, LV3/a;

    invoke-virtual {p0, p1, p2, p3}, LL3/q$a;->z0(Lcom/fasterxml/jackson/core/l;LG3/g;LV3/a;)LV3/a;

    move-result-object p1

    return-object p1
.end method

.method public y0(Lcom/fasterxml/jackson/core/l;LG3/g;)LV3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, LG3/g;->Z()LV3/n;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1, p2, v0}, LL3/d;->s0(Lcom/fasterxml/jackson/core/l;LG3/g;LV3/n;)LV3/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const-class v0, LV3/a;

    .line 17
    .line 18
    invoke-virtual {p2, v0, p1}, LG3/g;->k0(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LV3/a;

    .line 23
    .line 24
    return-object p1
.end method

.method public z0(Lcom/fasterxml/jackson/core/l;LG3/g;LV3/a;)LV3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LL3/d;->w0(Lcom/fasterxml/jackson/core/l;LG3/g;LV3/a;)LG3/m;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LV3/a;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    const-class p3, LV3/a;

    .line 15
    .line 16
    invoke-virtual {p2, p3, p1}, LG3/g;->k0(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, LV3/a;

    .line 21
    .line 22
    return-object p1
.end method
