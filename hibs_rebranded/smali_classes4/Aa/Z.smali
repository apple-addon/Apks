.class public final LAa/Z;
.super Lja/c;
.source "SourceFile"

# interfaces
.implements Lua/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/Z$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/c;",
        "Lua/d<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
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

.field public final c:Z


# direct methods
.method public constructor <init>(Lja/G;Lra/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/Z;->a:Lja/G;

    .line 5
    .line 6
    iput-object p2, p0, LAa/Z;->b:Lra/o;

    .line 7
    .line 8
    iput-boolean p3, p0, LAa/Z;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, LAa/Z;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, LAa/Z$a;

    .line 4
    .line 5
    iget-object v2, p0, LAa/Z;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, LAa/Z;->c:Z

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, LAa/Z$a;-><init>(Lja/f;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public b()Lja/B;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LAa/Y;

    .line 2
    .line 3
    iget-object v1, p0, LAa/Z;->a:Lja/G;

    .line 4
    .line 5
    iget-object v2, p0, LAa/Z;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, LAa/Z;->c:Z

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LAa/Y;-><init>(Lja/G;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
