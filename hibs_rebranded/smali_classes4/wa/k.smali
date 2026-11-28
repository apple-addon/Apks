.class public final Lwa/k;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/k$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:Lra/a;


# direct methods
.method public constructor <init>(Lja/i;Lra/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/k;->a:Lja/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/k;->b:Lra/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lwa/k;->a:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lwa/k$a;

    .line 4
    .line 5
    iget-object v2, p0, Lwa/k;->b:Lra/a;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lwa/k$a;-><init>(Lja/f;Lra/a;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
