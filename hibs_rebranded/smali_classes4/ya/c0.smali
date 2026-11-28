.class public final Lya/c0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/c0$a;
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
.field public final b:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final d:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lra/a;

.field public final f:Lra/a;

.field public final g:Lra/a;


# direct methods
.method public constructor <init>(Lja/y;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/a;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/c0;->b:Lra/g;

    .line 5
    .line 6
    iput-object p3, p0, Lya/c0;->c:Lra/g;

    .line 7
    .line 8
    iput-object p4, p0, Lya/c0;->d:Lra/g;

    .line 9
    .line 10
    iput-object p5, p0, Lya/c0;->e:Lra/a;

    .line 11
    .line 12
    iput-object p6, p0, Lya/c0;->f:Lra/a;

    .line 13
    .line 14
    iput-object p7, p0, Lya/c0;->g:Lra/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 2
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
    new-instance v1, Lya/c0$a;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lya/c0$a;-><init>(Lja/v;Lya/c0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
