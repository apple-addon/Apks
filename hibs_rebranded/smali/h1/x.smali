.class public interface abstract Lh1/x;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/x$b;
    }
.end annotation


# static fields
.field public static final a:Lh1/x$b$c;
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation
.end field

.field public static final b:Lh1/x$b$b;
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh1/x$b$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh1/x$b$c;-><init>(Lh1/x$a;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh1/x;->a:Lh1/x$b$c;

    .line 8
    .line 9
    new-instance v0, Lh1/x$b$b;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lh1/x$b$b;-><init>(Lh1/x$a;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lh1/x;->b:Lh1/x$b$b;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public abstract getResult()Lcom/google/common/util/concurrent/ListenableFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Lh1/x$b$c;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract getState()Landroidx/lifecycle/LiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Lh1/x$b;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation
.end method
