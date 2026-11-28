.class public final synthetic Li1/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lt1/c;

.field public final synthetic b:Li1/T;

.field public final synthetic c:Lh1/L;


# direct methods
.method public synthetic constructor <init>(Lt1/c;Li1/T;Lh1/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/Y;->a:Lt1/c;

    .line 5
    .line 6
    iput-object p2, p0, Li1/Y;->b:Li1/T;

    .line 7
    .line 8
    iput-object p3, p0, Li1/Y;->c:Lh1/L;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Li1/Y;->a:Lt1/c;

    .line 2
    .line 3
    iget-object v1, p0, Li1/Y;->b:Li1/T;

    .line 4
    .line 5
    iget-object v2, p0, Li1/Y;->c:Lh1/L;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Li1/a0;->b(Lt1/c;Li1/T;Lh1/L;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
