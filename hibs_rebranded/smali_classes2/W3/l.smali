.class public abstract LW3/l;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;)LW3/c;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public b(Ljava/lang/Object;Ljava/lang/Object;)LW3/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LW3/l;->a(Ljava/lang/Object;)LW3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-static {p1}, LX3/m;->j(LW3/c;)LW3/n;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
