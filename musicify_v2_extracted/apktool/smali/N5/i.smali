.class public final LN5/i;
.super Lh5/a;
.source "MusicApp"


# static fields
.field public static final c:LN5/i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LN5/i;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x5

    .line 5
    invoke-direct {v0, v1, v2}, Lh5/a;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LN5/i;->c:LN5/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Lp5/b;)V
    .locals 0

    .line 1
    const-string p0, "db"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lp5/b;->F(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1"

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lp5/b;->F(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
