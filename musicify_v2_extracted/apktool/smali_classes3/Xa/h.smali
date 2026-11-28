.class public final LXa/h;
.super LXa/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXa/h$a;
    }
.end annotation


# static fields
.field public static final a:LXa/h$a;

.field public static final b:LUj/d;

.field public static c:LNj/J0;

.field public static d:LNj/J0;

.field public static e:LHh/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LXa/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LXa/h;->a:LXa/h$a;

    .line 7
    .line 8
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v1, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LXa/h;->b:LUj/d;

    .line 25
    .line 26
    return-void
.end method
