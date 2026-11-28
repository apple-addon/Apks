.class public final LCa/f;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;

.field public final e:Z


# direct methods
.method public constructor <init>(Lja/Q;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/f;->a:Lja/Q;

    .line 5
    .line 6
    iput-wide p2, p0, LCa/f;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LCa/f;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LCa/f;->d:Lja/J;

    .line 11
    .line 12
    iput-boolean p6, p0, LCa/f;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lsa/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lsa/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LCa/f;->a:Lja/Q;

    .line 10
    .line 11
    new-instance v2, LCa/f$a;

    .line 12
    .line 13
    invoke-direct {v2, p0, v0, p1}, LCa/f$a;-><init>(LCa/f;Lsa/g;Lja/N;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v1, v2}, Lja/Q;->a(Lja/N;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
