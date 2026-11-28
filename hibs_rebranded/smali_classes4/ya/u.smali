.class public final Lya/u;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/u$b;,
        Lya/u$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;Lja/y;Lra/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;",
            "Lja/y<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/u;->a:Lja/y;

    .line 5
    .line 6
    iput-object p2, p0, Lya/u;->b:Lja/y;

    .line 7
    .line 8
    iput-object p3, p0, Lya/u;->c:Lra/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/u$a;

    .line 2
    .line 3
    iget-object v1, p0, Lya/u;->c:Lra/d;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lya/u$a;-><init>(Lja/N;Lra/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lya/u;->a:Lja/y;

    .line 12
    .line 13
    iget-object v1, p0, Lya/u;->b:Lja/y;

    .line 14
    .line 15
    invoke-virtual {v0, p1, v1}, Lya/u$a;->c(Lja/y;Lja/y;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
