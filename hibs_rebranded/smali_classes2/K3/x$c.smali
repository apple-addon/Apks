.class public final LK3/x$c;
.super LK3/x;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final c:LJ3/v;


# direct methods
.method public constructor <init>(LK3/x;Ljava/lang/Object;LJ3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LK3/x;-><init>(LK3/x;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LK3/x$c;->c:LJ3/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/x$c;->c:LJ3/v;

    .line 2
    .line 3
    iget-object v1, p0, LK3/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
