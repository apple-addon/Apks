.class public final LCa/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/N;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCa/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/f$a$a;,
        LCa/f$a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/N<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lsa/g;

.field public final b:Lja/N;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/N<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LCa/f;


# direct methods
.method public constructor <init>(LCa/f;Lsa/g;Lja/N;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lsa/g;",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LCa/f$a;->c:LCa/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LCa/f$a;->a:Lsa/g;

    .line 7
    .line 8
    iput-object p3, p0, LCa/f$a;->b:Lja/N;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    iget-object v0, p0, LCa/f$a;->a:Lsa/g;

    .line 2
    .line 3
    iget-object v1, p0, LCa/f$a;->c:LCa/f;

    .line 4
    .line 5
    iget-object v1, v1, LCa/f;->d:Lja/J;

    .line 6
    .line 7
    new-instance v2, LCa/f$a$a;

    .line 8
    .line 9
    invoke-direct {v2, p0, p1}, LCa/f$a$a;-><init>(LCa/f$a;Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LCa/f$a;->c:LCa/f;

    .line 13
    .line 14
    iget-boolean v3, p1, LCa/f;->e:Z

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    iget-wide v3, p1, LCa/f;->b:J

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-wide/16 v3, 0x0

    .line 22
    .line 23
    :goto_0
    iget-object p1, p1, LCa/f;->c:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3, v4, p1}, Lja/J;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lsa/g;->a(Loa/c;)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCa/f$a;->a:Lsa/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lsa/g;->a(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCa/f$a;->a:Lsa/g;

    .line 2
    .line 3
    iget-object v1, p0, LCa/f$a;->c:LCa/f;

    .line 4
    .line 5
    iget-object v1, v1, LCa/f;->d:Lja/J;

    .line 6
    .line 7
    new-instance v2, LCa/f$a$b;

    .line 8
    .line 9
    invoke-direct {v2, p0, p1}, LCa/f$a$b;-><init>(LCa/f$a;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LCa/f$a;->c:LCa/f;

    .line 13
    .line 14
    iget-wide v3, p1, LCa/f;->b:J

    .line 15
    .line 16
    iget-object p1, p1, LCa/f;->c:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-virtual {v1, v2, v3, v4, p1}, Lja/J;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Lsa/g;->a(Loa/c;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method
