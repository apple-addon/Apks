.class public final LO/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/R0;

.field public static final b:LI/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x7

    .line 4
    invoke-static {v0, v0, v1, v2}, LI/m;->f(IILI/B;I)LI/R0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, LO/c;->a:LI/R0;

    .line 9
    .line 10
    new-instance v0, LI/H;

    .line 11
    .line 12
    invoke-direct {v0}, LI/H;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, LI/z;

    .line 16
    .line 17
    invoke-direct {v1, v0}, LI/z;-><init>(LI/G;)V

    .line 18
    .line 19
    .line 20
    sput-object v1, LO/c;->b:LI/z;

    .line 21
    .line 22
    return-void
.end method
