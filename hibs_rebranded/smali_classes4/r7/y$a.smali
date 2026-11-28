.class public Lr7/y$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/y;->n0(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/W;

.field public final synthetic b:Ljava/util/concurrent/Semaphore;

.field public final synthetic c:Lr7/y;


# direct methods
.method public constructor <init>(Lr7/y;Lr7/W;Ljava/util/concurrent/Semaphore;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/y$a;->c:Lr7/y;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/y$a;->a:Lr7/W;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/y$a;->b:Ljava/util/concurrent/Semaphore;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/y$a;->a:Lr7/W;

    .line 2
    .line 3
    invoke-static {v0}, Lr7/y;->k(Lr7/W;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr7/y$a;->b:Ljava/util/concurrent/Semaphore;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
