.class public Lc7/n$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc7/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lc7/n$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lc7/n$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lc7/n$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lc7/n$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lc7/n$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lc7/n$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lc7/n$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lc7/n$a;->d:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public e()Lc7/n;
    .locals 1

    .line 1
    new-instance v0, Lc7/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lc7/n;-><init>(Lc7/n$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public f(Ljava/lang/String;)Lc7/n$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lc7/n$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Z)Lc7/n$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lc7/n$a;->d:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/String;)Lc7/n$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lc7/n$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Ljava/lang/String;)Lc7/n$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lc7/n$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
