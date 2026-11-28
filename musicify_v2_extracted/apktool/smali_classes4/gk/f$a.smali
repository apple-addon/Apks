.class public final Lgk/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ldk/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lgk/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:Lgk/f$a;

.field public static final c:Ljava/lang/String;


# instance fields
.field public final synthetic a:Lfk/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgk/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/f$a;->b:Lgk/f$a;

    .line 7
    .line 8
    const-string v0, "kotlinx.serialization.json.JsonArray"

    .line 9
    .line 10
    sput-object v0, Lgk/f$a;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 5
    .line 6
    new-instance v1, Lfk/d;

    .line 7
    .line 8
    invoke-interface {v0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {v1, v0}, Lfk/d;-><init>(Ldk/e;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lgk/f$a;->a:Lfk/d;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lfk/O;->c(Ljava/lang/String;)I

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfk/O;->f(I)Ljava/util/List;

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfk/O;->g(I)Ldk/e;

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Ldk/j$b;->a:Ldk/j$b;

    .line 7
    .line 8
    return-object p0
.end method

.method public final h()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lgk/f$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfk/O;->i(I)Z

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
    iget-object p0, p0, Lgk/f$a;->a:Lfk/d;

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
