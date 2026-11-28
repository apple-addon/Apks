.class public final LTa/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH/N0;

.field public static final b:LH/P0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/16 v0, 0x7d0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x6

    .line 6
    invoke-static {v0, v1, v2, v3}, LI/m;->f(IILI/B;I)LI/R0;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    const/4 v5, 0x2

    .line 11
    invoke-static {v4, v5}, LH/p0;->e(LI/E;I)LH/N0;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    sput-object v4, LTa/i;->a:LH/N0;

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3}, LI/m;->f(IILI/B;I)LI/R0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, v5}, LH/p0;->f(LI/E;I)LH/P0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LTa/i;->b:LH/P0;

    .line 26
    .line 27
    return-void
.end method
