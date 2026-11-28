.class public abstract LUf/v;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUf/v$b;
    }
.end annotation


# static fields
.field public static final a:LUf/v$a;

.field public static final b:LUf/v$b;

.field public static final c:LUf/v$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUf/v$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LUf/v;->a:LUf/v$a;

    .line 7
    .line 8
    new-instance v0, LUf/v$b;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-direct {v0, v1}, LUf/v$b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LUf/v;->b:LUf/v$b;

    .line 15
    .line 16
    new-instance v0, LUf/v$b;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, LUf/v$b;-><init>(I)V

    .line 20
    .line 21
    .line 22
    sput-object v0, LUf/v;->c:LUf/v$b;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public abstract a(II)LUf/v;
.end method

.method public abstract b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LUf/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;",
            "Ljava/util/Comparator<",
            "TT;>;)",
            "LUf/v;"
        }
    .end annotation
.end method

.method public abstract c(ZZ)LUf/v;
.end method

.method public abstract d(ZZ)LUf/v;
.end method

.method public abstract e()I
.end method
