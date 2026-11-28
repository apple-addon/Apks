.class public final Lyi/U$a;
.super Lyi/E$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyi/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# static fields
.field public static final synthetic g:[Lvi/l;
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
.field public final c:Lyi/j0$a;

.field public final d:Lyi/j0$a;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, Lyi/U$a;

    .line 4
    .line 5
    const-string v2, "kotlinClass"

    .line 6
    .line 7
    const-string v3, "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "scope"

    .line 20
    .line 21
    const-string v5, "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v5, "members"

    .line 28
    .line 29
    const-string v6, "getMembers()Ljava/util/Collection;"

    .line 30
    .line 31
    invoke-static {v1, v5, v6, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x3

    .line 36
    new-array v2, v2, [Lvi/l;

    .line 37
    .line 38
    aput-object v0, v2, v4

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    aput-object v3, v2, v0

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    sput-object v2, Lyi/U$a;->g:[Lvi/l;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Lyi/U;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lyi/E$a;-><init>(Lyi/E;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LE7/m;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p1, v1}, LE7/m;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1, v0}, Lyi/j0;->a(LEi/b;Loi/a;)Lyi/j0$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lyi/U$a;->c:Lyi/j0$a;

    .line 16
    .line 17
    new-instance v0, Lyi/P;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lyi/P;-><init>(Lyi/U$a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v0}, Lyi/j0;->a(LEi/b;Loi/a;)Lyi/j0$a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lyi/U$a;->d:Lyi/j0$a;

    .line 27
    .line 28
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 29
    .line 30
    new-instance v2, Lyi/Q;

    .line 31
    .line 32
    invoke-direct {v2, p0, p1}, Lyi/Q;-><init>(Lyi/U$a;Lyi/U;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iput-object v2, p0, Lyi/U$a;->e:Ljava/lang/Object;

    .line 40
    .line 41
    new-instance v2, Lyi/S;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lyi/S;-><init>(Lyi/U$a;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lyi/U$a;->f:Ljava/lang/Object;

    .line 51
    .line 52
    new-instance v0, Lyi/T;

    .line 53
    .line 54
    invoke-direct {v0, p0, p1}, Lyi/T;-><init>(Lyi/U$a;Lyi/U;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v1, v0}, Lyi/j0;->a(LEi/b;Loi/a;)Lyi/j0$a;

    .line 58
    .line 59
    .line 60
    return-void
.end method
