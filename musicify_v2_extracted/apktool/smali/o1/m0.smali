.class public final Lo1/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/r0;


# static fields
.field public static final b:Lo1/m0$a;


# instance fields
.field public final a:Lo1/k0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lo1/m0$a;->a:Lo1/m0$a;

    .line 2
    .line 3
    sput-object v0, Lo1/m0;->b:Lo1/m0$a;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Lo1/k0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/m0;->a:Lo1/k0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final Z0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/m0;->a:Lo1/k0;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 8
    .line 9
    return p0
.end method
