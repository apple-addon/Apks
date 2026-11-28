.class public final Lo7/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/CallAdapter;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/CallAdapter<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/reflect/Type;

.field public final b:Lja/J;

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public final h:Z


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Type;Lja/J;ZZZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/f;->a:Ljava/lang/reflect/Type;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/f;->b:Lja/J;

    .line 7
    .line 8
    iput-boolean p3, p0, Lo7/f;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lo7/f;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lo7/f;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lo7/f;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lo7/f;->g:Z

    .line 17
    .line 18
    iput-boolean p8, p0, Lo7/f;->h:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public adapt(Lretrofit2/Call;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lretrofit2/Call<",
            "TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lo7/b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lo7/b;-><init>(Lretrofit2/Call;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lo7/f;->c:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Lo7/e;

    .line 11
    .line 12
    invoke-direct {p1, v0}, Lo7/e;-><init>(Lja/B;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    move-object v0, p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-boolean p1, p0, Lo7/f;->d:Z

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    new-instance p1, Lo7/a;

    .line 22
    .line 23
    invoke-direct {p1, v0}, Lo7/a;-><init>(Lja/B;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    iget-object p1, p0, Lo7/f;->b:Lja/J;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :cond_2
    iget-boolean p1, p0, Lo7/f;->e:Z

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    sget-object p1, Lja/b;->e:Lja/b;

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Lja/B;->toFlowable(Lja/b;)Lja/l;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_3
    iget-boolean p1, p0, Lo7/f;->f:Z

    .line 47
    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    invoke-virtual {v0}, Lja/B;->singleOrError()Lja/K;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :cond_4
    iget-boolean p1, p0, Lo7/f;->g:Z

    .line 56
    .line 57
    if-eqz p1, :cond_5

    .line 58
    .line 59
    invoke-virtual {v0}, Lja/B;->singleElement()Lja/s;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_5
    iget-boolean p1, p0, Lo7/f;->h:Z

    .line 65
    .line 66
    if-eqz p1, :cond_6

    .line 67
    .line 68
    invoke-virtual {v0}, Lja/B;->ignoreElements()Lja/c;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_6
    return-object v0
.end method

.method public responseType()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/f;->a:Ljava/lang/reflect/Type;

    .line 2
    .line 3
    return-object v0
.end method
