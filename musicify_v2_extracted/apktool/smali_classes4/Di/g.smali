.class public final LDi/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LGi/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LDi/g$a;
    }
.end annotation


# static fields
.field public static final d:LDi/g$a;

.field public static final synthetic e:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Ldj/c;

.field public static final g:Ldj/f;

.field public static final h:Ldj/b;


# instance fields
.field public final a:LHi/N;

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LEi/D;",
            "LEi/k;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ltj/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LDi/g;

    .line 4
    .line 5
    const-string v2, "cloneable"

    .line 6
    .line 7
    const-string v3, "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    new-array v1, v1, [Lvi/l;

    .line 21
    .line 22
    aput-object v0, v1, v4

    .line 23
    .line 24
    sput-object v1, LDi/g;->e:[Lvi/l;

    .line 25
    .line 26
    new-instance v0, LDi/g$a;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object v0, LDi/g;->d:LDi/g$a;

    .line 32
    .line 33
    sget-object v0, LBi/s;->l:Ldj/c;

    .line 34
    .line 35
    sput-object v0, LDi/g;->f:Ldj/c;

    .line 36
    .line 37
    sget-object v0, LBi/s$a;->c:Ldj/d;

    .line 38
    .line 39
    invoke-virtual {v0}, Ldj/d;->f()Ldj/f;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sput-object v1, LDi/g;->g:Ldj/f;

    .line 44
    .line 45
    invoke-virtual {v0}, Ldj/d;->g()Ldj/c;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Ldj/b;

    .line 50
    .line 51
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 56
    .line 57
    invoke-virtual {v0}, Ldj/d;->f()Ldj/f;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {v1, v2, v0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 62
    .line 63
    .line 64
    sput-object v1, LDi/g;->h:Ldj/b;

    .line 65
    .line 66
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ltj/c;LHi/N;)V
    .locals 1

    .line 1
    sget-object v0, LDi/f;->a:LDi/f;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, LDi/g;->a:LHi/N;

    .line 4
    iput-object v0, p0, LDi/g;->b:Loi/l;

    .line 5
    new-instance p2, LDi/e;

    invoke-direct {p2, p0, p1}, LDi/e;-><init>(LDi/g;Ltj/c;)V

    .line 6
    new-instance v0, Ltj/c$h;

    .line 7
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 8
    iput-object v0, p0, LDi/g;->c:Ltj/i;

    return-void
.end method


# virtual methods
.method public final a(Ldj/c;Ldj/f;)Z
    .locals 0

    .line 1
    const-string p0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "name"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, LDi/g;->g:Ldj/f;

    .line 12
    .line 13
    invoke-virtual {p2, p0}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    sget-object p0, LDi/g;->f:Ldj/c;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final b(Ldj/c;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/c;",
            ")",
            "Ljava/util/Collection<",
            "LEi/e;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LDi/g;->f:Ldj/c;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    sget-object p1, LDi/g;->e:[Lvi/l;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    aget-object p1, p1, v0

    .line 18
    .line 19
    iget-object p0, p0, LDi/g;->c:Ltj/i;

    .line 20
    .line 21
    invoke-static {p0, p1}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LHi/q;

    .line 26
    .line 27
    invoke-static {p0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/util/Collection;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 35
    .line 36
    return-object p0
.end method

.method public final c(Ldj/b;)LEi/e;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LDi/g;->h:Ldj/b;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ldj/b;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    sget-object p1, LDi/g;->e:[Lvi/l;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    aget-object p1, p1, v0

    .line 18
    .line 19
    iget-object p0, p0, LDi/g;->c:Ltj/i;

    .line 20
    .line 21
    invoke-static {p0, p1}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LHi/q;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method
