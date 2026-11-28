.class public final Lwa/H;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/H$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/i;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/H;->a:Lja/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/H;->b:Lra/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 3

    .line 1
    new-instance v0, Lsa/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lsa/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lwa/H;->a:Lja/i;

    .line 10
    .line 11
    new-instance v2, Lwa/H$a;

    .line 12
    .line 13
    invoke-direct {v2, p0, p1, v0}, Lwa/H$a;-><init>(Lwa/H;Lja/f;Lsa/g;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v1, v2}, Lja/i;->a(Lja/f;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
