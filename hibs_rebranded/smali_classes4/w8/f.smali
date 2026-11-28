.class public abstract Lw8/f;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw8/f$f;,
        Lw8/f$e;,
        Lw8/f$d;,
        Lw8/f$c;,
        Lw8/f$b;,
        Lw8/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lx8/i;",
        ">",
        "Lg8/f<",
        "Lw8/g<",
        "TT;>;>;"
    }
.end annotation


# static fields
.field public static final c:S = 0x10s


# instance fields
.field public final b:LD8/d$b;


# direct methods
.method public constructor <init>(LD8/d$b;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iput-object p1, p0, Lw8/f;->b:LD8/d$b;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Despite what the documentation states, this is not a pointer"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lw8/f;->b:LD8/d$b;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 7
    .line 8
    .line 9
    sget-object v0, Le8/a;->d:Le8/a;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lw8/f;->h()Lx8/k;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lx8/k;->a()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public abstract h()Lx8/k;
.end method
