.class public final synthetic Li1/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Li1/u;

.field public final synthetic b:Lr1/o;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Li1/u;Lr1/o;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/r;->a:Li1/u;

    .line 5
    .line 6
    iput-object p2, p0, Li1/r;->b:Lr1/o;

    .line 7
    .line 8
    iput-boolean p3, p0, Li1/r;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Li1/r;->a:Li1/u;

    .line 2
    .line 3
    iget-object v1, p0, Li1/r;->b:Lr1/o;

    .line 4
    .line 5
    iget-boolean v2, p0, Li1/r;->c:Z

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Li1/u;->c(Li1/u;Lr1/o;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
