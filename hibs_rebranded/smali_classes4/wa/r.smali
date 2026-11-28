.class public final Lwa/r;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/r$a;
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
.field public final a:Lja/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/G<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/r;->a:Lja/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/r;->a:Lja/G;

    .line 2
    .line 3
    new-instance v1, Lwa/r$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lwa/r$a;-><init>(Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/G;->subscribe(Lja/I;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
