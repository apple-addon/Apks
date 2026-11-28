.class public final LN2/j;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/LinkedHashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN2/j;->a:Ljava/util/LinkedHashSet;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;)LM2/b;
    .locals 9

    .line 1
    sget-object v0, LN2/j;->a:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    const-string v1, "context"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "keysToMigrate"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v2, LM2/b;

    .line 14
    .line 15
    new-instance v5, LN2/i;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v5, v0, v1}, LN2/i;-><init>(Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    new-instance v6, LN2/h;

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    invoke-direct {v6, v0, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    sget-object v4, LM2/c;->a:Ljava/util/LinkedHashSet;

    .line 28
    .line 29
    const-string v0, "context"

    .line 30
    .line 31
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "keysToMigrate"

    .line 35
    .line 36
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v3, LM2/a;

    .line 40
    .line 41
    invoke-direct {v3, p0, p1}, LM2/a;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    move-object v7, p0

    .line 45
    move-object v8, p1

    .line 46
    invoke-direct/range {v2 .. v8}, LM2/b;-><init>(Loi/a;Ljava/util/Set;LN2/i;LN2/h;Landroid/content/Context;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object v2
.end method
