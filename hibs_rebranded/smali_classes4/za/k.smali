.class public final Lza/k;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/c;"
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
            "Lja/i;",
            ">;"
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
            "Lja/i;",
            ">;",
            "LHa/j;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lza/k;->a:Lja/B;

    .line 5
    .line 6
    iput-object p2, p0, Lza/k;->b:Lra/o;

    .line 7
    .line 8
    iput-object p3, p0, Lza/k;->c:LHa/j;

    .line 9
    .line 10
    iput p4, p0, Lza/k;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lza/k;->a:Lja/B;

    .line 2
    .line 3
    iget-object v1, p0, Lza/k;->b:Lra/o;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lza/q;->a(Ljava/lang/Object;Lra/o;Lja/f;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lza/k;->a:Lja/B;

    .line 12
    .line 13
    new-instance v1, Lza/k$a;

    .line 14
    .line 15
    iget-object v2, p0, Lza/k;->b:Lra/o;

    .line 16
    .line 17
    iget-object v3, p0, Lza/k;->c:LHa/j;

    .line 18
    .line 19
    iget v4, p0, Lza/k;->d:I

    .line 20
    .line 21
    invoke-direct {v1, p1, v2, v3, v4}, Lza/k$a;-><init>(Lja/f;Lra/o;LHa/j;I)V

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
