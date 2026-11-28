.class public final LZ2/W0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lm3/c;

.field public static final b:Lm3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-wide v0, 0xff6200eeL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    new-instance v2, Lm3/c;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lm3/c;-><init>(J)V

    .line 13
    .line 14
    .line 15
    sput-object v2, LZ2/W0;->a:Lm3/c;

    .line 16
    .line 17
    const v2, 0x3e75c28f    # 0.24f

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    new-instance v2, Lm3/c;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lm3/c;-><init>(J)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LZ2/W0;->b:Lm3/c;

    .line 30
    .line 31
    return-void
.end method
