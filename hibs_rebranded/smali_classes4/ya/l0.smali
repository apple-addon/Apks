.class public final Lya/l0;
.super Lja/l;
.source "SourceFile"

# interfaces
.implements Lua/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/l0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TT;>;",
        "Lua/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/l0;->b:Lja/y;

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
    iget-object v0, p0, Lya/l0;->b:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/l0$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lya/l0$a;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public source()Lja/y;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/y<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/l0;->b:Lja/y;

    .line 2
    .line 3
    return-object v0
.end method
