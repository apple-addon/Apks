.class public abstract LN8/c$g;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "TResult;>;",
        "Ljava/lang/Comparable<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LN8/c;


# direct methods
.method public constructor <init>(LN8/c;LN8/c$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/c$g;->b:LN8/c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 4
    .line 5
    .line 6
    iget p1, p2, LN8/c$h;->b:I

    .line 7
    .line 8
    iput p1, p0, LN8/c$g;->a:I

    .line 9
    .line 10
    return-void
.end method
