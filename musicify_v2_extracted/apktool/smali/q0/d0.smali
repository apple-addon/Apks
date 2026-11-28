.class public final Lq0/d0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/E1;

.field public static final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF7/a;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LF7/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/E1;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lq0/d0;->a:Lz0/E1;

    .line 13
    .line 14
    const/16 v0, 0x30

    .line 15
    .line 16
    int-to-float v0, v0

    .line 17
    invoke-static {v0, v0}, LEi/k0;->b(FF)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    sput-wide v0, Lq0/d0;->b:J

    .line 22
    .line 23
    return-void
.end method
