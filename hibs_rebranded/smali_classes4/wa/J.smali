.class public final Lwa/J;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/J$a;
    }
.end annotation


# instance fields
.field public final a:Lja/c;

.field public final b:Lja/i;


# direct methods
.method public constructor <init>(Lja/c;Lja/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/J;->a:Lja/c;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/J;->b:Lja/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    new-instance v0, Lwa/J$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lwa/J$a;-><init>(Lja/f;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lwa/J;->b:Lja/i;

    .line 10
    .line 11
    iget-object v1, v0, Lwa/J$a;->b:Lwa/J$a$a;

    .line 12
    .line 13
    invoke-interface {p1, v1}, Lja/i;->a(Lja/f;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lwa/J;->a:Lja/c;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lja/c;->a(Lja/f;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
