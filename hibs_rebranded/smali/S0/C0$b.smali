.class public final LS0/C0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/C0;->c(Ljava/util/concurrent/Executor;LRc/M0;Ljc/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LRc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/p<",
            "Ljc/e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LRc/M0;


# direct methods
.method public constructor <init>(LRc/p;LRc/M0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/p<",
            "-",
            "Ljc/e;",
            ">;",
            "LRc/M0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS0/C0$b;->a:LRc/p;

    .line 2
    .line 3
    iput-object p2, p0, LS0/C0$b;->b:LRc/M0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    new-instance v0, LS0/C0$b$a;

    .line 2
    .line 3
    iget-object v1, p0, LS0/C0$b;->a:LRc/p;

    .line 4
    .line 5
    iget-object v2, p0, LS0/C0$b;->b:LRc/M0;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, LS0/C0$b$a;-><init>(LRc/p;LRc/M0;Ljc/d;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {v3, v0, v1, v3}, LRc/i;->g(Ljc/g;Lyc/p;ILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method
