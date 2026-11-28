.class public final Landroidx/work/impl/utils/u;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LV5/c;

.field public final b:LT5/a;

.field public final c:LU5/A;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WMFgUpdater"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;LT5/a;LV5/c;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Landroidx/work/impl/utils/u;->b:LT5/a;

    .line 5
    .line 6
    iput-object p3, p0, Landroidx/work/impl/utils/u;->a:LV5/c;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/work/impl/utils/u;->c:LU5/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/util/UUID;LM5/k;)LT1/c$d;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/u;->a:LV5/c;

    .line 2
    .line 3
    new-instance v1, Landroidx/work/impl/utils/t;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2, p3, p1}, Landroidx/work/impl/utils/t;-><init>(Landroidx/work/impl/utils/u;Ljava/util/UUID;LM5/k;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "setForegroundAsync"

    .line 9
    .line 10
    iget-object p1, v0, LV5/c;->a:Landroidx/work/impl/utils/m;

    .line 11
    .line 12
    invoke-static {p1, p0, v1}, LM5/q;->a(LV5/a;Ljava/lang/String;Loi/a;)LT1/c$d;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
