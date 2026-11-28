.class public final LO/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/J;

.field public static final b:LO/v$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LO/u;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LO/u;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/J;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/J;-><init>(Loi/l;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, LO/v;->a:Lz0/J;

    .line 13
    .line 14
    new-instance v0, LO/v$a;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, LO/v;->b:LO/v$a;

    .line 20
    .line 21
    return-void
.end method
