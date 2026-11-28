.class public final Lza/c;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/c$a;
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

.field public final c:LHa/j;

.field public final d:I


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
    iput-object p1, p0, Lza/c;->a:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lza/c;->b:Lra/o;

    .line 7
    .line 8
    iput-object p3, p0, Lza/c;->c:LHa/j;

    .line 9
    .line 10
    iput p4, p0, Lza/c;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lza/c;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lza/c$a;

    .line 4
    .line 5
    iget-object v2, p0, Lza/c;->b:Lra/o;

    .line 6
    .line 7
    iget-object v3, p0, Lza/c;->c:LHa/j;

    .line 8
    .line 9
    iget v4, p0, Lza/c;->d:I

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3, v4}, Lza/c$a;-><init>(Lja/f;Lra/o;LHa/j;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
