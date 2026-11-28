.class public final Lxa/a1$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/a1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Loa/c;",
        ">;",
        "Ljava/lang/Runnable;",
        "Lra/g<",
        "Loa/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x3f2c4fd6dc101621L


# instance fields
.field public final a:Lxa/a1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxa/a1<",
            "*>;"
        }
    .end annotation
.end field

.field public b:Loa/c;

.field public c:J

.field public d:Z


# direct methods
.method public constructor <init>(Lxa/a1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxa/a1<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/a1$a;->a:Lxa/a1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Loa/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lsa/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Loa/c;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Loa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lxa/a1$a;->a(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/a1$a;->a:Lxa/a1;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lxa/a1;->I8(Lxa/a1$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
