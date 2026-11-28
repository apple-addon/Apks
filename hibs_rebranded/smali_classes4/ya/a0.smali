.class public final Lya/a0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/a0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/y<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public final c:Z


# direct methods
.method public constructor <init>(Lja/y;Lra/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/y<",
            "+TT;>;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/a0;->b:Lra/o;

    .line 5
    .line 6
    iput-boolean p3, p0, Lya/a0;->c:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/a;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/a0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lya/a0;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, Lya/a0;->c:Z

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, Lya/a0$a;-><init>(Lja/v;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
