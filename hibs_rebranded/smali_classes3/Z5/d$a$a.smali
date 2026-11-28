.class public LZ5/d$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ5/d$a;->write(Lokio/Buffer;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LZ5/d$a;


# direct methods
.method public constructor <init>(LZ5/d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ5/d$a$a;->a:LZ5/d$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Long;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LZ5/d$a$a;->a:LZ5/d$a;

    .line 2
    .line 3
    iget-object p1, p1, LZ5/d$a;->c:LZ5/d;

    .line 4
    .line 5
    invoke-static {p1}, LZ5/d;->c(LZ5/d;)LR5/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LZ5/d$a$a;->a:LZ5/d$a;

    .line 10
    .line 11
    iget-wide v1, v0, LZ5/d$a;->a:J

    .line 12
    .line 13
    iget-wide v3, v0, LZ5/d$a;->b:J

    .line 14
    .line 15
    invoke-interface {p1, v1, v2, v3, v4}, LR5/f;->onProgress(JJ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ5/d$a$a;->a(Ljava/lang/Long;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
