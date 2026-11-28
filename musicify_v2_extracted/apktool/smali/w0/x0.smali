.class public final synthetic Lw0/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lw0/E0;

.field public final synthetic b:Lx0/M;

.field public final synthetic c:Lx0/T;

.field public final synthetic d:Ljava/util/Locale;

.field public final synthetic e:I

.field public final synthetic f:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lw0/E0;Lx0/M;Lx0/T;Ljava/util/Locale;ILz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/x0;->a:Lw0/E0;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/x0;->b:Lx0/M;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/x0;->c:Lx0/T;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/x0;->d:Ljava/util/Locale;

    .line 11
    .line 12
    iput p5, p0, Lw0/x0;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lw0/x0;->f:Lz0/t0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lw0/x0;->f:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LE1/L;

    .line 8
    .line 9
    iget-object v1, v1, LE1/L;->a:Lz1/c;

    .line 10
    .line 11
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, LE1/L;

    .line 24
    .line 25
    iget-object v0, v0, LE1/L;->a:Lz1/c;

    .line 26
    .line 27
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v1, p0, Lw0/x0;->c:Lx0/T;

    .line 30
    .line 31
    iget-object v2, p0, Lw0/x0;->b:Lx0/M;

    .line 32
    .line 33
    iget-object v1, v1, Lx0/T;->c:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v3, p0, Lw0/x0;->d:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-virtual {v2, v0, v1, v3}, Lx0/M;->i(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Lx0/L;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lw0/x0;->a:Lw0/E0;

    .line 42
    .line 43
    iget p0, p0, Lw0/x0;->e:I

    .line 44
    .line 45
    invoke-virtual {v1, v0, p0, v3}, Lw0/E0;->a(Lx0/L;ILjava/util/Locale;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const-string p0, ""

    .line 51
    .line 52
    :goto_0
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method
