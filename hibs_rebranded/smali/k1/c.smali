.class public final synthetic Lk1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lk1/d;

.field public final synthetic b:Li1/A;


# direct methods
.method public synthetic constructor <init>(Lk1/d;Li1/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk1/c;->a:Lk1/d;

    .line 5
    .line 6
    iput-object p2, p0, Lk1/c;->b:Li1/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lk1/c;->a:Lk1/d;

    .line 2
    .line 3
    iget-object v1, p0, Lk1/c;->b:Li1/A;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lk1/d;->a(Lk1/d;Li1/A;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
