.class public final LI2/q$c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/q$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TA;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TA;>;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final synthetic d:LI2/q$c;


# direct methods
.method public constructor <init>(LI2/q$c;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TA;>;)V"
        }
    .end annotation

    .line 5
    iput-object p1, p0, LI2/q$c$a;->d:LI2/q$c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, LI2/q$c$a;->c:Z

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LI2/q$c$a;->a:Ljava/lang/Object;

    .line 8
    iput-object p2, p0, LI2/q$c$a;->b:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(LI2/q$c;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TA;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/q$c$a;->d:LI2/q$c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, LI2/q$c$a;->c:Z

    .line 3
    iput-object p2, p0, LI2/q$c$a;->a:Ljava/lang/Object;

    .line 4
    invoke-static {p2}, LI2/q;->a(Ljava/lang/Object;)Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, LI2/q$c$a;->b:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)LI2/i;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TZ;>;)",
            "LI2/i<",
            "TA;TT;TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 2
    .line 3
    iget-object v0, v0, LI2/q$c;->c:LI2/q;

    .line 4
    .line 5
    invoke-static {v0}, LI2/q;->f(LI2/q;)LI2/q$e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v11, LI2/i;

    .line 10
    .line 11
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 12
    .line 13
    iget-object v1, v1, LI2/q$c;->c:LI2/q;

    .line 14
    .line 15
    invoke-static {v1}, LI2/q;->b(LI2/q;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 20
    .line 21
    iget-object v1, v1, LI2/q$c;->c:LI2/q;

    .line 22
    .line 23
    invoke-static {v1}, LI2/q;->c(LI2/q;)LI2/l;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iget-object v4, p0, LI2/q$c$a;->b:Ljava/lang/Class;

    .line 28
    .line 29
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 30
    .line 31
    invoke-static {v1}, LI2/q$c;->a(LI2/q$c;)LT2/l;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 36
    .line 37
    invoke-static {v1}, LI2/q$c;->b(LI2/q$c;)Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 42
    .line 43
    iget-object v1, v1, LI2/q$c;->c:LI2/q;

    .line 44
    .line 45
    invoke-static {v1}, LI2/q;->d(LI2/q;)Le3/m;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 50
    .line 51
    iget-object v1, v1, LI2/q$c;->c:LI2/q;

    .line 52
    .line 53
    invoke-static {v1}, LI2/q;->e(LI2/q;)Le3/g;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    iget-object v1, p0, LI2/q$c$a;->d:LI2/q$c;

    .line 58
    .line 59
    iget-object v1, v1, LI2/q$c;->c:LI2/q;

    .line 60
    .line 61
    invoke-static {v1}, LI2/q;->f(LI2/q;)LI2/q$e;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    move-object v1, v11

    .line 66
    move-object v7, p1

    .line 67
    invoke-direct/range {v1 .. v10}, LI2/i;-><init>(Landroid/content/Context;LI2/l;Ljava/lang/Class;LT2/l;Ljava/lang/Class;Ljava/lang/Class;Le3/m;Le3/g;LI2/q$e;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v11}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, LI2/i;

    .line 75
    .line 76
    iget-boolean v0, p0, LI2/q$c$a;->c:Z

    .line 77
    .line 78
    if-eqz v0, :cond_0

    .line 79
    .line 80
    iget-object v0, p0, LI2/q$c$a;->a:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-virtual {p1, v0}, LI2/h;->I(Ljava/lang/Object;)LI2/h;

    .line 83
    .line 84
    .line 85
    :cond_0
    return-object p1
.end method
