.class public final Lza/m;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lja/B<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/B<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final c:LHa/j;

.field public final d:I


# direct methods
.method public constructor <init>(Lja/B;Lra/o;LHa/j;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;",
            "LHa/j;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lza/m;->a:Lja/B;

    .line 5
    .line 6
    iput-object p2, p0, Lza/m;->b:Lra/o;

    .line 7
    .line 8
    iput-object p3, p0, Lza/m;->c:LHa/j;

    .line 9
    .line 10
    iput p4, p0, Lza/m;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lza/m;->a:Lja/B;

    .line 2
    .line 3
    iget-object v1, p0, Lza/m;->b:Lra/o;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lza/q;->c(Ljava/lang/Object;Lra/o;Lja/I;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lza/m;->a:Lja/B;

    .line 12
    .line 13
    new-instance v1, Lza/m$a;

    .line 14
    .line 15
    iget-object v2, p0, Lza/m;->b:Lra/o;

    .line 16
    .line 17
    iget v3, p0, Lza/m;->d:I

    .line 18
    .line 19
    iget-object v4, p0, Lza/m;->c:LHa/j;

    .line 20
    .line 21
    invoke-direct {v1, p1, v2, v3, v4}, Lza/m$a;-><init>(Lja/I;Lra/o;ILHa/j;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
