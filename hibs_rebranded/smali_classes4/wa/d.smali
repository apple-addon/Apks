.class public final Lwa/d;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/d$a;
    }
.end annotation


# instance fields
.field public final a:[Lja/i;


# direct methods
.method public constructor <init>([Lja/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/d;->a:[Lja/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    new-instance v0, Lwa/d$a;

    .line 2
    .line 3
    iget-object v1, p0, Lwa/d;->a:[Lja/i;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lwa/d$a;-><init>(Lja/f;[Lja/i;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lwa/d$a;->d:Lsa/g;

    .line 9
    .line 10
    invoke-interface {p1, v1}, Lja/f;->onSubscribe(Loa/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lwa/d$a;->a()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
