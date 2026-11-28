.class public final Lc0/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/J0;

.field public static final b:Lc0/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI/J0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LI/J0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lc0/b;->a:LI/J0;

    .line 8
    .line 9
    new-instance v0, Lc0/a;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lc0/b;->b:Lc0/a;

    .line 15
    .line 16
    return-void
.end method
