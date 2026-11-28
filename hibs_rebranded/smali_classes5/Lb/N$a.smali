.class public final LLb/N$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LLb/N;->g(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:LLb/V;


# direct methods
.method public constructor <init>(LLb/V;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/N$a;->a:LLb/V;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ldb/F;Ljava/lang/String;)Z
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
    iget-object v0, p0, LLb/N$a;->a:LLb/V;

    .line 8
    .line 9
    check-cast p1, LLb/P;

    .line 10
    .line 11
    invoke-interface {v0, p1, p2}, LLb/V;->a(LLb/P;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method
