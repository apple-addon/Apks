.class public final LZc/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZc/E;


# annotations
.annotation build LRc/H0;
.end annotation


# static fields
.field public static final a:LZc/I;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZc/I;

    .line 2
    .line 3
    invoke-direct {v0}, LZc/I;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZc/I;->a:LZc/I;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {p0}, LZc/E$a;->a(LZc/E;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b(Ljava/util/List;)LRc/Y0;
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LZc/E;",
            ">;)",
            "LRc/Y0;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance p1, LZc/H;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    invoke-direct {p1, v0, v0, v1, v0}, LZc/H;-><init>(Ljava/lang/Throwable;Ljava/lang/String;ILzc/w;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public c()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method
