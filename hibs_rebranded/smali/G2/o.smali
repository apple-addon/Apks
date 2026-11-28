.class public LG2/o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG2/o$a;,
        LG2/o$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final b:LG2/c$a;

.field public final c:LG2/t;

.field public d:Z


# direct methods
.method public constructor <init>(LG2/t;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, LG2/o;->d:Z

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, LG2/o;->a:Ljava/lang/Object;

    .line 9
    iput-object v0, p0, LG2/o;->b:LG2/c$a;

    .line 10
    iput-object p1, p0, LG2/o;->c:LG2/t;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;LG2/c$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LG2/c$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LG2/o;->d:Z

    .line 3
    iput-object p1, p0, LG2/o;->a:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LG2/o;->b:LG2/c$a;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LG2/o;->c:LG2/t;

    return-void
.end method

.method public static a(LG2/t;)LG2/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG2/t;",
            ")",
            "LG2/o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LG2/o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LG2/o;-><init>(LG2/t;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c(Ljava/lang/Object;LG2/c$a;)LG2/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "LG2/c$a;",
            ")",
            "LG2/o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LG2/o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LG2/o;-><init>(Ljava/lang/Object;LG2/c$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LG2/o;->c:LG2/t;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method
