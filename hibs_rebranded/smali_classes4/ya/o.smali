.class public final Lya/o;
.super Lja/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/o$a;,
        Lya/o$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
        "TT;>;"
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

.field public final b:Lja/i;


# direct methods
.method public constructor <init>(Lja/y;Lja/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lja/i;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/o;->a:Lja/y;

    .line 5
    .line 6
    iput-object p2, p0, Lya/o;->b:Lja/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/o;->b:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lya/o$b;

    .line 4
    .line 5
    iget-object v2, p0, Lya/o;->a:Lja/y;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lya/o$b;-><init>(Lja/v;Lja/y;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
