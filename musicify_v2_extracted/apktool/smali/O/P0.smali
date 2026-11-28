.class public final LO/P0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/L0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/P0$a;
    }
.end annotation


# static fields
.field public static final Q:LO/P0$a;


# instance fields
.field public final L:LO/P0$a;

.field public M:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO/P0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO/P0;->Q:LO/P0$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LO/P0;->Q:LO/P0$a;

    .line 5
    .line 6
    iput-object v0, p0, LO/P0;->L:LO/P0$a;

    .line 7
    .line 8
    iput-boolean p1, p0, LO/P0;->M:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LO/P0;->L:LO/P0$a;

    .line 2
    .line 3
    return-object p0
.end method
