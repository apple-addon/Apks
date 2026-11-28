.class public final Lgk/A$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ldk/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lgk/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:Lgk/A$a;

.field public static final c:Ljava/lang/String;


# instance fields
.field public final synthetic a:Lfk/K;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgk/A$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/A$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/A$a;->b:Lgk/A$a;

    .line 7
    .line 8
    const-string v0, "kotlinx.serialization.json.JsonObject"

    .line 9
    .line 10
    sput-object v0, Lgk/A$a;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 5
    .line 6
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 7
    .line 8
    invoke-static {v0}, Lck/a;->a(Lbk/c;)Lfk/L;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v0, v0, Lfk/L;->c:Lfk/K;

    .line 13
    .line 14
    iput-object v0, p0, Lgk/A$a;->a:Lfk/K;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final c(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lfk/T;->c(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x2

    .line 7
    return p0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final f(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfk/T;->f(I)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 7
    .line 8
    return-object p0
.end method

.method public final g(I)Ldk/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfk/T;->g(I)Ldk/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 7
    .line 8
    return-object p0
.end method

.method public final getKind()Ldk/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Ldk/j$c;->a:Ldk/j$c;

    .line 7
    .line 8
    return-object p0
.end method

.method public final h()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lgk/A$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfk/T;->i(I)Z

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final isInline()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/A$a;->a:Lfk/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method
