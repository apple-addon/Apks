.class public final Lza/d;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/d$a;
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

.field public final d:LHa/j;

.field public final e:I


# direct methods
.method public constructor <init>(Lja/l;Lra/o;LHa/j;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;",
            "LHa/j;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lza/d;->b:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lza/d;->c:Lra/o;

    .line 7
    .line 8
    iput-object p3, p0, Lza/d;->d:LHa/j;

    .line 9
    .line 10
    iput p4, p0, Lza/d;->e:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lza/d;->b:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lza/d$a;

    .line 4
    .line 5
    iget-object v2, p0, Lza/d;->c:Lra/o;

    .line 6
    .line 7
    iget v3, p0, Lza/d;->e:I

    .line 8
    .line 9
    iget-object v4, p0, Lza/d;->d:LHa/j;

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3, v4}, Lza/d$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;ILHa/j;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
