.class public final Lwa/I;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/I$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:Lja/J;


# direct methods
.method public constructor <init>(Lja/i;Lja/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/I;->a:Lja/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/I;->b:Lja/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    new-instance v0, Lwa/I$a;

    .line 2
    .line 3
    iget-object v1, p0, Lwa/I;->a:Lja/i;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lwa/I$a;-><init>(Lja/f;Lja/i;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lwa/I;->b:Lja/J;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lja/J;->e(Ljava/lang/Runnable;)Loa/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, v0, Lwa/I$a;->b:Lsa/g;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lsa/g;->a(Loa/c;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method
