.class public final LK3/x$a;
.super LK3/x;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final c:LJ3/u;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LK3/x;Ljava/lang/Object;LJ3/u;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LK3/x;-><init>(LK3/x;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LK3/x$a;->c:LJ3/u;

    .line 5
    .line 6
    iput-object p4, p0, LK3/x$a;->d:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/x$a;->c:LJ3/u;

    .line 2
    .line 3
    iget-object v1, p0, LK3/x$a;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LK3/x;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, v2}, LJ3/u;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
