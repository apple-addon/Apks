.class public final Lud/m$a;
.super Lud/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lud/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final b:Lud/m$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lud/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lud/m$a;->b:Lud/m$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/annotation/Annotation;)Lud/m;
    .locals 1

    .line 1
    new-instance p0, Lud/m$e;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lud/m$e;->b:Ljava/lang/Class;

    .line 11
    .line 12
    iput-object p1, p0, Lud/m$e;->c:Ljava/lang/annotation/Annotation;

    .line 13
    .line 14
    return-object p0
.end method

.method public final b()LL4/h;
    .locals 0

    .line 1
    new-instance p0, LL4/h;

    .line 2
    .line 3
    invoke-direct {p0}, LL4/h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final c()LBd/a;
    .locals 0

    .line 1
    sget-object p0, Lud/m;->a:Lud/m$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(Ljava/lang/annotation/Annotation;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
