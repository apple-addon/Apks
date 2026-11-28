.class public final Lwa/u;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/u$a;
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
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/u;->a:Lja/Q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/u;->a:Lja/Q;

    .line 2
    .line 3
    new-instance v1, Lwa/u$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lwa/u$a;-><init>(Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/Q;->a(Lja/N;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
