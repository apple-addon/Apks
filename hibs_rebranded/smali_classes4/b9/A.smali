.class public final Lb9/A;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb9/A$b;
    }
.end annotation


# instance fields
.field public final a:Lb9/y;

.field public final b:Lb9/x;

.field public final c:I

.field public final d:Ljava/lang/String;

.field public final e:Lb9/q;

.field public final f:Lb9/r;

.field public final g:Lb9/B;

.field public h:Lb9/A;

.field public i:Lb9/A;

.field public final j:Lb9/A;

.field public volatile k:Lb9/d;


# direct methods
.method public constructor <init>(Lb9/A$b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lb9/A$b;->a(Lb9/A$b;)Lb9/y;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->a:Lb9/y;

    .line 4
    invoke-static {p1}, Lb9/A$b;->b(Lb9/A$b;)Lb9/x;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->b:Lb9/x;

    .line 5
    invoke-static {p1}, Lb9/A$b;->c(Lb9/A$b;)I

    move-result v0

    iput v0, p0, Lb9/A;->c:I

    .line 6
    invoke-static {p1}, Lb9/A$b;->d(Lb9/A$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->d:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Lb9/A$b;->e(Lb9/A$b;)Lb9/q;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->e:Lb9/q;

    .line 8
    invoke-static {p1}, Lb9/A$b;->f(Lb9/A$b;)Lb9/r$b;

    move-result-object v0

    invoke-virtual {v0}, Lb9/r$b;->f()Lb9/r;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->f:Lb9/r;

    .line 9
    invoke-static {p1}, Lb9/A$b;->g(Lb9/A$b;)Lb9/B;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->g:Lb9/B;

    .line 10
    invoke-static {p1}, Lb9/A$b;->h(Lb9/A$b;)Lb9/A;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->h:Lb9/A;

    .line 11
    invoke-static {p1}, Lb9/A$b;->i(Lb9/A$b;)Lb9/A;

    move-result-object v0

    iput-object v0, p0, Lb9/A;->i:Lb9/A;

    .line 12
    invoke-static {p1}, Lb9/A$b;->j(Lb9/A$b;)Lb9/A;

    move-result-object p1

    iput-object p1, p0, Lb9/A;->j:Lb9/A;

    return-void
.end method

.method public synthetic constructor <init>(Lb9/A$b;Lb9/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lb9/A;-><init>(Lb9/A$b;)V

    return-void
.end method

.method public static synthetic a(Lb9/A;)Lb9/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->a:Lb9/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lb9/A;)Lb9/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->b:Lb9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lb9/A;)I
    .locals 0

    .line 1
    iget p0, p0, Lb9/A;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lb9/A;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lb9/A;)Lb9/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->e:Lb9/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lb9/A;)Lb9/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->f:Lb9/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lb9/A;)Lb9/B;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->g:Lb9/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lb9/A;)Lb9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->h:Lb9/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lb9/A;)Lb9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->i:Lb9/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lb9/A;)Lb9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/A;->j:Lb9/A;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A()Lb9/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->b:Lb9/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()Lb9/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->a:Lb9/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lb9/B;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->g:Lb9/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lb9/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->k:Lb9/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lb9/A;->f:Lb9/r;

    .line 7
    .line 8
    invoke-static {v0}, Lb9/d;->l(Lb9/r;)Lb9/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lb9/A;->k:Lb9/d;

    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public m()Lb9/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->i:Lb9/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lb9/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lb9/A;->c:I

    .line 2
    .line 3
    const/16 v1, 0x191

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const-string v0, "WWW-Authenticate"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v1, 0x197

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    const-string v0, "Proxy-Authenticate"

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0}, Lb9/A;->s()Lb9/r;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1, v0}, Le9/k;->i(Lb9/r;Ljava/lang/String;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public o()I
    .locals 1

    .line 1
    iget v0, p0, Lb9/A;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public p()Lb9/q;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->e:Lb9/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public q(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lb9/A;->r(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->f:Lb9/r;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lb9/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    move-object p2, p1

    .line 10
    :cond_0
    return-object p2
.end method

.method public s()Lb9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->f:Lb9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public t(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/A;->f:Lb9/r;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lb9/r;->l(Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Response{protocol="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lb9/A;->b:Lb9/x;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", code="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lb9/A;->c:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", message="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lb9/A;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", url="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lb9/A;->a:Lb9/y;

    .line 42
    .line 43
    invoke-virtual {v1}, Lb9/y;->r()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 v1, 0x7d

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method

.method public u()Z
    .locals 2

    .line 1
    iget v0, p0, Lb9/A;->c:I

    .line 2
    .line 3
    const/16 v1, 0x133

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x134

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    :pswitch_0
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public v()Z
    .locals 2

    .line 1
    iget v0, p0, Lb9/A;->c:I

    .line 2
    .line 3
    const/16 v1, 0xc8

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x12c

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public w()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Lb9/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->h:Lb9/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()Lb9/A$b;
    .locals 2

    .line 1
    new-instance v0, Lb9/A$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lb9/A$b;-><init>(Lb9/A;Lb9/A$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public z()Lb9/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/A;->j:Lb9/A;

    .line 2
    .line 3
    return-object v0
.end method
