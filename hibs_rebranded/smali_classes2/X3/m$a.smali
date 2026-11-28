.class public final LX3/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW3/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX3/m;->j(LW3/c;)LW3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:LW3/c;


# direct methods
.method public constructor <init>(LW3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/m$a;->a:LW3/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/m$a;->a:LW3/c;

    .line 2
    .line 3
    check-cast p4, LW3/d;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, LW3/c;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(LW3/o;LV3/v;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/m$a;->a:LW3/c;

    .line 2
    .line 3
    check-cast p1, LW3/d;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, LW3/c;->c(LW3/d;LV3/v;LG3/E;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public f(LW3/o;LQ3/l;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/m$a;->a:LW3/c;

    .line 2
    .line 3
    check-cast p1, LW3/d;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, LW3/c;->b(LW3/d;LQ3/l;LG3/E;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
