.class public abstract LO3/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO3/n$f;,
        LO3/n$d;,
        LO3/n$c;,
        LO3/n$b;,
        LO3/n$e;,
        LO3/n$a;
    }
.end annotation


# static fields
.field public static final b:La4/b;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO3/n$c;

    .line 2
    .line 3
    invoke-direct {v0}, LO3/n$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO3/n;->b:La4/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/n;->a:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public static d()La4/b;
    .locals 1

    .line 1
    sget-object v0, LO3/n;->b:La4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e()LO3/n;
    .locals 1

    .line 1
    sget-object v0, LO3/n$a;->c:LO3/n$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static f(Ljava/lang/Object;)LO3/n;
    .locals 1

    .line 1
    new-instance v0, LO3/n$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/n$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract a(Ljava/lang/annotation/Annotation;)LO3/n;
.end method

.method public abstract b()LO3/p;
.end method

.method public abstract c()La4/b;
.end method

.method public g()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract h(Ljava/lang/annotation/Annotation;)Z
.end method
