.class public final LLb/N$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLb/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:LLb/Q;


# direct methods
.method public constructor <init>(LLb/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLb/N$c;->a:LLb/Q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ldb/F;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LLb/P;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v0, p0, LLb/N$c;->a:LLb/Q;

    .line 8
    .line 9
    check-cast p1, LLb/P;

    .line 10
    .line 11
    invoke-interface {v0, p1}, LLb/Q;->a(LLb/P;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public b()LLb/Q;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/N$c;->a:LLb/Q;

    .line 2
    .line 3
    return-object v0
.end method
