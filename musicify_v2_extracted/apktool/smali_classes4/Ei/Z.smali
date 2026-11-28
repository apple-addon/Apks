.class public final LEi/Z;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEi/Z$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Lnj/l;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final e:LEi/Z$a;

.field public static final synthetic f:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LHi/d;

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lvj/g;",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lvj/g;

.field public final d:Ltj/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LEi/Z;

    .line 4
    .line 5
    const-string v2, "scopeForOwnerModule"

    .line 6
    .line 7
    const-string v3, "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"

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
    sput-object v1, LEi/Z;->f:[Lvi/l;

    .line 25
    .line 26
    new-instance v0, LEi/Z$a;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object v0, LEi/Z;->e:LEi/Z$a;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LHi/d;Ltj/c;Loi/l;Lvj/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LEi/Z;->a:LHi/d;

    .line 3
    iput-object p3, p0, LEi/Z;->b:Loi/l;

    .line 4
    iput-object p4, p0, LEi/Z;->c:Lvj/g;

    .line 5
    new-instance p1, LEi/Y;

    const/4 p3, 0x0

    invoke-direct {p1, p0, p3}, LEi/Y;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance p3, Ltj/c$h;

    .line 7
    invoke-direct {p3, p2, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 8
    iput-object p3, p0, LEi/Z;->d:Ltj/i;

    return-void
.end method


# virtual methods
.method public final a(Lvj/g;)Lnj/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvj/g;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LEi/Z;->a:LHi/d;

    .line 7
    .line 8
    invoke-static {v0}, Lkj/d;->j(LEi/k;)LEi/D;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Lvj/g;->e(LEi/D;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, LEi/Z;->f:[Lvi/l;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    aget-object p1, p1, v0

    .line 19
    .line 20
    iget-object p0, p0, LEi/Z;->d:Ltj/i;

    .line 21
    .line 22
    invoke-static {p0, p1}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lnj/l;

    .line 27
    .line 28
    return-object p0
.end method
