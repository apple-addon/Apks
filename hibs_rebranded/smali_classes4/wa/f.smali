.class public final Lwa/f;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/f$a;
    }
.end annotation


# instance fields
.field public final a:Lja/g;


# direct methods
.method public constructor <init>(Lja/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/f;->a:Lja/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 1

    .line 1
    new-instance v0, Lwa/f$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lwa/f$a;-><init>(Lja/f;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object p1, p0, Lwa/f;->a:Lja/g;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lja/g;->a(Lja/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lwa/f$a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method
