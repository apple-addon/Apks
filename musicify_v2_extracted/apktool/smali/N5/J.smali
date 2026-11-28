.class public final LN5/J;
.super Lh5/a;
.source "MusicApp"


# virtual methods
.method public final a(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
