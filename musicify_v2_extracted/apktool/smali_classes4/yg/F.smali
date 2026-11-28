.class public abstract Lyg/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation build Lcom/google/auto/value/AutoValue;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyg/F$e;,
        Lyg/F$d;,
        Lyg/F$b;,
        Lyg/F$a;,
        Lyg/F$c;
    }
.end annotation


# static fields
.field public static final a:Ljava/nio/charset/Charset;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UTF-8"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lyg/F;->a:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a()Lyg/F$a;
.end method

.method public abstract b()Ljava/lang/String;
.end method

.method public abstract c()Ljava/lang/String;
.end method

.method public abstract d()Ljava/lang/String;
.end method

.method public abstract e()Ljava/lang/String;
.end method

.method public abstract f()Ljava/lang/String;
.end method

.method public abstract g()Ljava/lang/String;
.end method

.method public abstract h()Ljava/lang/String;
.end method

.method public abstract i()Lyg/F$d;
.end method

.method public abstract j()I
.end method

.method public abstract k()Ljava/lang/String;
.end method

.method public abstract l()Lyg/F$e;
.end method

.method public abstract m()Lyg/b$a;
.end method

.method public final n(Ljava/lang/String;)Lyg/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lyg/F;->m()Lyg/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object p1, v0, Lyg/b$a;->g:Ljava/lang/String;

    .line 6
    .line 7
    check-cast p0, Lyg/b;

    .line 8
    .line 9
    iget-object p0, p0, Lyg/b;->k:Lyg/F$e;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lyg/F$e;->m()Lyg/h$a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    iput-object p1, p0, Lyg/h$a;->c:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0}, Lyg/h$a;->a()Lyg/h;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iput-object p0, v0, Lyg/b$a;->j:Lyg/F$e;

    .line 24
    .line 25
    :cond_0
    invoke-virtual {v0}, Lyg/b$a;->a()Lyg/b;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public final o(ZLjava/lang/String;J)Lyg/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lyg/F;->m()Lyg/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast p0, Lyg/b;

    .line 6
    .line 7
    iget-object p0, p0, Lyg/b;->k:Lyg/F$e;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lyg/F$e;->m()Lyg/h$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    iput-object p3, p0, Lyg/h$a;->e:Ljava/lang/Long;

    .line 20
    .line 21
    iput-boolean p1, p0, Lyg/h$a;->f:Z

    .line 22
    .line 23
    iget-byte p1, p0, Lyg/h$a;->m:B

    .line 24
    .line 25
    or-int/lit8 p1, p1, 0x2

    .line 26
    .line 27
    int-to-byte p1, p1

    .line 28
    iput-byte p1, p0, Lyg/h$a;->m:B

    .line 29
    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    new-instance p1, Lyg/A;

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lyg/A;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lyg/h$a;->h:Lyg/F$e$f;

    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0}, Lyg/h$a;->a()Lyg/h;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iput-object p0, v0, Lyg/b$a;->j:Lyg/F$e;

    .line 44
    .line 45
    :cond_1
    invoke-virtual {v0}, Lyg/b$a;->a()Lyg/b;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
