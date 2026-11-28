.class public final LN0/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN0/f;
.implements LA0/e;
.implements Lei/e$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/h$a;
    }
.end annotation


# static fields
.field public static final b:LN0/h$a;


# instance fields
.field public final a:Lz0/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LN0/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN0/h;->b:LN0/h$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lz0/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN0/h;->a:Lz0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Integer;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Ljava/util/List<",
            "LN0/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LN0/h;->a:Lz0/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/q;->l0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Ljava/lang/Throwable;)Z
    .locals 2

    .line 1
    new-instance v0, LN0/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p1}, LN0/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2, v0}, LG/b;->o(Ljava/lang/Throwable;Loi/a;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final fold(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Loi/p<",
            "-TR;-",
            "Lei/e$a;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge get(Lei/e$b;)Lei/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lei/e$a;",
            ">(",
            "Lei/e$b<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->a(Lei/e$a;Lei/e$b;)Lei/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getKey()Lei/e$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lei/e$b<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, LN0/h;->b:LN0/h$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge minusKey(Lei/e$b;)Lei/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e$b<",
            "*>;)",
            "Lei/e;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->b(Lei/e$a;Lei/e$b;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge plus(Lei/e;)Lei/e;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
