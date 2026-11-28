.class public final Lya/f;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/f$a;
    }
.end annotation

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
.field public final b:[Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lja/y<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lja/y<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/f;->b:[Lja/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/f$a;

    .line 2
    .line 3
    iget-object v1, p0, Lya/f;->b:[Lja/y;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lya/f$a;-><init>(Lorg/reactivestreams/Subscriber;[Lja/y;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lya/f$a;->a()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
