.class public final synthetic LN5/a0;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/t;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/t<",
        "Landroid/content/Context;",
        "Landroidx/work/a;",
        "LV5/b;",
        "Landroidx/work/impl/WorkDatabase;",
        "LS5/p;",
        "LN5/p;",
        "Ljava/util/List<",
        "+",
        "LN5/r;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final a:LN5/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LN5/a0;

    .line 2
    .line 3
    const-string v4, "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;"

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    const/4 v1, 0x6

    .line 7
    const-class v2, LN5/b0;

    .line 8
    .line 9
    const-string v3, "createSchedulers"

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LN5/a0;->a:LN5/a0;

    .line 15
    .line 16
    return-void
.end method
