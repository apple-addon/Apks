.class public abstract LRc/m;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRc/m$a;,
        LRc/m$b;,
        LRc/m$e;,
        LRc/m$c;,
        LRc/m$d;,
        LRc/m$f;,
        LRc/m$g;
    }
.end annotation


# static fields
.field public static final a:LRc/m$e;

.field public static final b:LRc/m$c;

.field public static final c:LRc/m$d;

.field public static final d:LRc/m$f;

.field public static final e:LRc/m$d;

.field public static final f:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "LRc/m;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LRc/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, LRc/m;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, LRc/m$b;

    .line 7
    .line 8
    invoke-direct {v0}, LRc/m;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, LRc/m$e;

    .line 12
    .line 13
    invoke-direct {v0}, LRc/m;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, LRc/m;->a:LRc/m$e;

    .line 17
    .line 18
    new-instance v0, LRc/m$c;

    .line 19
    .line 20
    invoke-direct {v0}, LRc/m;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, LRc/m;->b:LRc/m$c;

    .line 24
    .line 25
    new-instance v0, LRc/m$d;

    .line 26
    .line 27
    invoke-direct {v0}, LRc/m;-><init>()V

    .line 28
    .line 29
    .line 30
    sput-object v0, LRc/m;->c:LRc/m$d;

    .line 31
    .line 32
    new-instance v1, LRc/m$f;

    .line 33
    .line 34
    invoke-direct {v1}, LRc/m;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v1, LRc/m;->d:LRc/m$f;

    .line 38
    .line 39
    sput-object v0, LRc/m;->e:LRc/m$d;

    .line 40
    .line 41
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy"

    .line 42
    .line 43
    invoke-static {v0, v1}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, LRc/m;->f:LIc/h;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    sput-boolean v0, LRc/m;->g:Z

    .line 51
    .line 52
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(IIII)LRc/m$g;
.end method

.method public abstract b(IIII)F
.end method
