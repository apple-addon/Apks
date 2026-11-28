.class public final Lxa/c0;
.super Lja/c;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/c0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/c;",
        "Lua/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:Z


# direct methods
.method public constructor <init>(Lja/l;Lra/o;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;ZI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/c0;->a:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/c0;->b:Lra/o;

    .line 7
    .line 8
    iput-boolean p3, p0, Lxa/c0;->d:Z

    .line 9
    .line 10
    iput p4, p0, Lxa/c0;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lxa/c0;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/c0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/c0;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, Lxa/c0;->d:Z

    .line 8
    .line 9
    iget v4, p0, Lxa/c0;->c:I

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3, v4}, Lxa/c0$a;-><init>(Lja/f;Lra/o;ZI)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public d()Lja/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/b0;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/c0;->a:Lja/l;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/c0;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, Lxa/c0;->d:Z

    .line 8
    .line 9
    iget v4, p0, Lxa/c0;->c:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lxa/b0;-><init>(Lja/l;Lra/o;ZI)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
