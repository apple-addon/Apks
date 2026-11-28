.class public final Lwa/M;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/i;


# direct methods
.method public constructor <init>(Lja/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/M;->b:Lja/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    new-instance v0, Lva/A;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lva/A;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lwa/M;->b:Lja/i;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/i;->a(Lja/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
