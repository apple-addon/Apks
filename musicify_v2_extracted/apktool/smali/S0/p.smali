.class public final LS0/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS0/b;


# static fields
.field public static final a:LS0/p;

.field public static final b:LO1/n;

.field public static final c:LO1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LS0/p;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS0/p;->a:LS0/p;

    .line 7
    .line 8
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 9
    .line 10
    sput-object v0, LS0/p;->b:LO1/n;

    .line 11
    .line 12
    new-instance v0, LO1/d;

    .line 13
    .line 14
    const/high16 v1, 0x3f800000    # 1.0f

    .line 15
    .line 16
    invoke-direct {v0, v1, v1}, LO1/d;-><init>(FF)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LS0/p;->c:LO1/d;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final c()J
    .locals 2

    .line 1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final getDensity()LO1/c;
    .locals 0

    .line 1
    sget-object p0, LS0/p;->c:LO1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    sget-object p0, LS0/p;->b:LO1/n;

    .line 2
    .line 3
    return-object p0
.end method
