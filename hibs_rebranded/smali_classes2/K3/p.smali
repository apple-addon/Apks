.class public LK3/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/s;
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LG3/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/p;->a:LG3/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getNullAccessPattern()La4/a;
    .locals 1

    .line 1
    sget-object v0, La4/a;->c:La4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNullValue(LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/p;->a:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->getEmptyValue(LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
