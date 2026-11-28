.class public final LFc/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LFc/a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LFc/a;

    .line 2
    .line 3
    invoke-direct {v0}, LFc/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LFc/a;->a:LFc/a;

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
.method public final a()LFc/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "LFc/f<",
            "Ljava/lang/Object;",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LFc/b;

    .line 2
    .line 3
    invoke-direct {v0}, LFc/b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b(Ljava/lang/Object;Lyc/q;)LFc/f;
    .locals 1
    .param p2    # Lyc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lyc/q<",
            "-",
            "LJc/o<",
            "*>;-TT;-TT;",
            "Lac/T0;",
            ">;)",
            "LFc/f<",
            "Ljava/lang/Object;",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "onChange"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LFc/a$a;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LFc/a$a;-><init>(Ljava/lang/Object;Lyc/q;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final c(Ljava/lang/Object;Lyc/q;)LFc/f;
    .locals 1
    .param p2    # Lyc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lyc/q<",
            "-",
            "LJc/o<",
            "*>;-TT;-TT;",
            "Ljava/lang/Boolean;",
            ">;)",
            "LFc/f<",
            "Ljava/lang/Object;",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "onChange"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LFc/a$b;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LFc/a$b;-><init>(Ljava/lang/Object;Lyc/q;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
