.class public final LN8/c$b;
.super LN8/c$h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN8/c;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN8/c$h<",
        "TParams;TResult;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:LN8/c;


# direct methods
.method public constructor <init>(LN8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/c$b;->c:LN8/c;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, LN8/c$h;-><init>(B)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TResult;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN8/c$b;->c:LN8/c;

    .line 2
    .line 3
    iget v0, v0, LN8/c;->e:I

    .line 4
    .line 5
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LN8/c$b;->c:LN8/c;

    .line 9
    .line 10
    invoke-virtual {v0}, LN8/c;->b()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
