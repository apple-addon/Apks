.class public final synthetic LP6/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LP6/A;


# direct methods
.method public synthetic constructor <init>(LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/x;->a:LP6/A;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/x;->a:LP6/A;

    .line 2
    .line 3
    invoke-static {v0}, LP6/A;->b(LP6/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
