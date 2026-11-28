.class public final LJi/k;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJi/k$a;
    }
.end annotation


# static fields
.field public static final a:LJi/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJi/k;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJi/k;->a:LJi/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LUi/l;)LJi/k$a;
    .locals 0

    .line 1
    const-string p0, "javaElement"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LJi/k$a;

    .line 7
    .line 8
    check-cast p1, LKi/x;

    .line 9
    .line 10
    invoke-direct {p0, p1}, LJi/k$a;-><init>(LKi/x;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method
