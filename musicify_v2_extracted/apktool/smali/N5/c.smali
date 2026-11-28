.class public final LN5/c;
.super Lh5/a;
.source "MusicApp"


# static fields
.field public static final c:LN5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LN5/c;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    const/16 v2, 0xc

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lh5/a;-><init>(II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LN5/c;->c:LN5/c;

    .line 11
    .line 12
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
    const-string p0, "ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0"

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lp5/b;->F(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
