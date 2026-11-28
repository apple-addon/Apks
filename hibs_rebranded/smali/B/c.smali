.class public LB/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LB/e;

.field public final b:LB/e$e;

.field public c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:LD/j;


# direct methods
.method public constructor <init>(LB/e;LB/e$e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LB/c;->c:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, LB/c;->a:LB/e;

    .line 12
    .line 13
    iput-object p2, p0, LB/c;->b:LB/e$e;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public varargs a([Ljava/lang/Object;)LB/c;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, LB/c;->c:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public c()LD/j;
    .locals 1

    .line 1
    iget-object v0, p0, LB/c;->d:LD/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LB/e$e;
    .locals 1

    .line 1
    iget-object v0, p0, LB/c;->b:LB/e$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(LD/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB/c;->d:LD/j;

    .line 2
    .line 3
    return-void
.end method
