.class public final Lfj/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfj/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfj/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lfj/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfj/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfj/b$a;->a:Lfj/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LEi/h;Lfj/q;)Ljava/lang/String;
    .locals 0

    .line 1
    instance-of p0, p1, LEi/g0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, LEi/g0;

    .line 6
    .line 7
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string p1, "getName(...)"

    .line 12
    .line 13
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p2, p0, p1}, Lfj/q;->P(Ldj/f;Z)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-static {p1}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "getFqName(...)"

    .line 27
    .line 28
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p0}, Lfj/q;->H(Ldj/d;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
