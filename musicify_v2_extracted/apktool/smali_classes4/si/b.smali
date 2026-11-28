.class public final Lsi/b;
.super Lsi/a;
.source "MusicApp"


# instance fields
.field public final c:Lsi/b$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lsi/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lsi/b$a;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lsi/b;->c:Lsi/b$a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final d()Ljava/util/Random;
    .locals 1

    .line 1
    iget-object p0, p0, Lsi/b;->c:Lsi/b$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "get(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Ljava/util/Random;

    .line 13
    .line 14
    return-object p0
.end method
