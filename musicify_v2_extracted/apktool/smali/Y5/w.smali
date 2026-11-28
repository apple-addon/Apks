.class public final LY5/w;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:J

.field public static final b:Lj6/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, v0, v0, v0}, LO1/b;->h(IIII)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    sput-wide v0, LY5/w;->a:J

    .line 7
    .line 8
    sget-object v0, Lj6/g;->c:Lj6/g;

    .line 9
    .line 10
    new-instance v1, Lj6/d;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Lj6/d;-><init>(Lj6/g;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, LY5/w;->b:Lj6/d;

    .line 16
    .line 17
    return-void
.end method
