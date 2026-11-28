.class public final Lza/g;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final d:Z


# direct methods
.method public constructor <init>(Lja/l;Lra/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lza/g;->b:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lza/g;->c:Lra/o;

    .line 7
    .line 8
    iput-boolean p3, p0, Lza/g;->d:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lza/g;->b:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lza/g$a;

    .line 4
    .line 5
    iget-object v2, p0, Lza/g;->c:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, Lza/g;->d:Z

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, Lza/g$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
