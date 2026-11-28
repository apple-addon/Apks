.class public final LN5/j;
.super Lh5/a;
.source "MusicApp"


# static fields
.field public static final c:LN5/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LN5/j;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x7

    .line 5
    invoke-direct {v0, v1, v2}, Lh5/a;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LN5/j;->c:LN5/j;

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
    const-string p0, "\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    "

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lp5/b;->F(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
