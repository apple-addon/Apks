.class public final synthetic LB1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LB1/i$c;

.field public final synthetic b:Ljava/lang/Exception;

.field public final synthetic c:LB1/i;


# direct methods
.method public synthetic constructor <init>(LB1/i$c;Ljava/lang/Exception;LB1/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB1/d;->a:LB1/i$c;

    .line 5
    .line 6
    iput-object p2, p0, LB1/d;->b:Ljava/lang/Exception;

    .line 7
    .line 8
    iput-object p3, p0, LB1/d;->c:LB1/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LB1/d;->a:LB1/i$c;

    .line 2
    .line 3
    iget-object v1, p0, LB1/d;->b:Ljava/lang/Exception;

    .line 4
    .line 5
    iget-object v2, p0, LB1/d;->c:LB1/i;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LB1/i;->a(LB1/i$c;Ljava/lang/Exception;LB1/i;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
