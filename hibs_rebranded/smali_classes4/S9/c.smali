.class public final synthetic LS9/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/objectbox/BoxStore;

.field public final synthetic b:Ljava/util/concurrent/Callable;

.field public final synthetic c:LS9/n;


# direct methods
.method public synthetic constructor <init>(Lio/objectbox/BoxStore;Ljava/util/concurrent/Callable;LS9/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS9/c;->a:Lio/objectbox/BoxStore;

    .line 5
    .line 6
    iput-object p2, p0, LS9/c;->b:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    iput-object p3, p0, LS9/c;->c:LS9/n;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LS9/c;->a:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    iget-object v1, p0, LS9/c;->b:Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    iget-object v2, p0, LS9/c;->c:LS9/n;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lio/objectbox/BoxStore;->e(Lio/objectbox/BoxStore;Ljava/util/concurrent/Callable;LS9/n;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
