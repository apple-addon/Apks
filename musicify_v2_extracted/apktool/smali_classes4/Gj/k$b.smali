.class public final LGj/k$b;
.super Lbi/a;
.source "MusicApp"

# interfaces
.implements LGj/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LGj/k;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbi/a<",
        "LGj/h;",
        ">;",
        "LGj/i;"
    }
.end annotation


# instance fields
.field public final synthetic a:LGj/k;


# direct methods
.method public constructor <init>(LGj/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LGj/k$b;->a:LGj/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    instance-of v0, p1, LGj/h;

    .line 6
    .line 7
    :goto_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, LGj/h;

    .line 12
    .line 13
    invoke-super {p0, p1}, Lbi/a;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LGj/k$b;->a:LGj/k;

    .line 2
    .line 3
    iget-object p0, p0, LGj/k;->a:Ljava/util/regex/Matcher;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->groupCount()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    add-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    return p0
.end method

.method public final e(I)LGj/h;
    .locals 2

    .line 1
    iget-object p0, p0, LGj/k$b;->a:LGj/k;

    .line 2
    .line 3
    iget-object v0, p0, LGj/k;->a:Ljava/util/regex/Matcher;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->start(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->end(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v1, v0}, Lui/j;->n(II)Lui/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v1, v0, Lui/d;->a:I

    .line 18
    .line 19
    if-ltz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, LGj/h;

    .line 22
    .line 23
    iget-object p0, p0, LGj/k;->a:Ljava/util/regex/Matcher;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string p1, "group(...)"

    .line 30
    .line 31
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v1, p0, v0}, LGj/h;-><init>(Ljava/lang/String;Lui/f;)V

    .line 35
    .line 36
    .line 37
    return-object v1

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LGj/h;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lbi/o;->r(Ljava/util/Collection;)Lui/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LGj/l;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance v0, LFj/x$a;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LFj/x$a;-><init>(LFj/x;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final v(Ljava/lang/String;)LGj/h;
    .locals 4

    .line 1
    sget-object v0, Lii/b;->a:Lki/a;

    .line 2
    .line 3
    iget-object p0, p0, LGj/k$b;->a:LGj/k;

    .line 4
    .line 5
    iget-object p0, p0, LGj/k;->a:Ljava/util/regex/Matcher;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v0, Lui/f;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->start(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->end(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    sub-int/2addr v2, v3

    .line 22
    invoke-direct {v0, v1, v2, v3}, Lui/d;-><init>(III)V

    .line 23
    .line 24
    .line 25
    if-ltz v1, :cond_0

    .line 26
    .line 27
    new-instance v1, LGj/h;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string p1, "group(...)"

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {v1, p0, v0}, LGj/h;-><init>(Ljava/lang/String;Lui/f;)V

    .line 39
    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return-object p0
.end method
