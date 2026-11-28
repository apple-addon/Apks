.class public final Lya/A;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/A$a;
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
.field public final a:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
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


# direct methods
.method public constructor <init>(Lja/y;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/A;->a:Lja/y;

    .line 5
    .line 6
    iput-object p2, p0, Lya/A;->b:Lra/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    new-instance v0, Lya/A$a;

    .line 2
    .line 3
    iget-object v1, p0, Lya/A;->b:Lra/o;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lya/A$a;-><init>(Lja/f;Lra/o;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lya/A;->a:Lja/y;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lja/y;->a(Lja/v;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
