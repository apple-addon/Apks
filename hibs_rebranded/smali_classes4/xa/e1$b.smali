.class public final Lxa/e1$b;
.super Lqa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lqa/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lqa/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqa/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lja/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/l<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lqa/a;Lja/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqa/a<",
            "TT;>;",
            "Lja/l<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lqa/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/e1$b;->b:Lqa/a;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/e1$b;->c:Lja/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public K8(Lra/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/e1$b;->b:Lqa/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lqa/a;->K8(Lra/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/e1$b;->c:Lja/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lja/l;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
