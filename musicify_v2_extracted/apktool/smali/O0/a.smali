.class public final LO0/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LO0/d;

.field public static final b:LO0/d;

.field public static final c:LO0/d$a;

.field public static final d:LO0/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LO0/d;

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    invoke-direct {v0, v1}, LO0/d;-><init>(F)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LO0/a;->a:LO0/d;

    .line 9
    .line 10
    new-instance v0, LO0/d;

    .line 11
    .line 12
    const/high16 v2, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-direct {v0, v2}, LO0/d;-><init>(F)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LO0/a;->b:LO0/d;

    .line 18
    .line 19
    new-instance v0, LO0/d$a;

    .line 20
    .line 21
    invoke-direct {v0, v1}, LO0/d$a;-><init>(F)V

    .line 22
    .line 23
    .line 24
    sput-object v0, LO0/a;->c:LO0/d$a;

    .line 25
    .line 26
    new-instance v0, LO0/d$a;

    .line 27
    .line 28
    invoke-direct {v0, v2}, LO0/d$a;-><init>(F)V

    .line 29
    .line 30
    .line 31
    sput-object v0, LO0/a;->d:LO0/d$a;

    .line 32
    .line 33
    return-void
.end method
