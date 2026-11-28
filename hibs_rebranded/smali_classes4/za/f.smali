.class public final Lza/f;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/f$a;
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

.field public final c:Z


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
            "Lja/i;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lza/f;->a:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lza/f;->b:Lra/o;

    .line 7
    .line 8
    iput-boolean p3, p0, Lza/f;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lza/f;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lza/f$a;

    .line 4
    .line 5
    iget-object v2, p0, Lza/f;->b:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, Lza/f;->c:Z

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, Lza/f$a;-><init>(Lja/f;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
