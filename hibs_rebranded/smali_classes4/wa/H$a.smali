.class public final Lwa/H$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwa/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/H$a$a;
    }
.end annotation


# instance fields
.field public final a:Lja/f;

.field public final b:Lsa/g;

.field public final synthetic c:Lwa/H;


# direct methods
.method public constructor <init>(Lwa/H;Lja/f;Lsa/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/H$a;->c:Lwa/H;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lwa/H$a;->a:Lja/f;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/H$a;->b:Lsa/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/H$a;->a:Lja/f;

    .line 2
    .line 3
    invoke-interface {v0}, Lja/f;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lwa/H$a;->c:Lwa/H;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/H;->b:Lra/o;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lja/i;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/NullPointerException;

    .line 14
    .line 15
    const-string v1, "The CompletableConsumable returned is null"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lwa/H$a;->a:Lja/f;

    .line 24
    .line 25
    invoke-interface {p1, v0}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p1, Lwa/H$a$a;

    .line 30
    .line 31
    invoke-direct {p1, p0}, Lwa/H$a$a;-><init>(Lwa/H$a;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, p1}, Lja/i;->a(Lja/f;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lwa/H$a;->a:Lja/f;

    .line 43
    .line 44
    new-instance v2, Lpa/a;

    .line 45
    .line 46
    const/4 v3, 0x2

    .line 47
    new-array v3, v3, [Ljava/lang/Throwable;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    aput-object v0, v3, v4

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    aput-object p1, v3, v0

    .line 54
    .line 55
    invoke-direct {v2, v3}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v1, v2}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/H$a;->b:Lsa/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lsa/g;->b(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
