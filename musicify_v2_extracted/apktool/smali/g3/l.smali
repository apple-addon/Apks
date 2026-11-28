.class public final Lg3/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lg3/k;


# static fields
.field public static final a:Lg3/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lg3/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lg3/l;->a:Lg3/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LX2/s;)LX2/s;
    .locals 1

    .line 1
    new-instance p0, Lg3/r;

    .line 2
    .line 3
    sget-object v0, Lm3/b$b;->a:Lm3/b$b;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lg3/r;-><init>(Lm3/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, p0}, LX2/s;->d(LX2/s;)LX2/s;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
