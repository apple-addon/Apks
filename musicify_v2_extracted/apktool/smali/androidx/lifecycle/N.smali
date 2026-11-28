.class public final Landroidx/lifecycle/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/C;


# static fields
.field public static final h:Landroidx/lifecycle/N;


# instance fields
.field public a:I

.field public b:I

.field public c:Z

.field public d:Z

.field public e:Landroid/os/Handler;

.field public final f:Landroidx/lifecycle/D;

.field public final g:LQg/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/N;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/N;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/lifecycle/N;->c:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Landroidx/lifecycle/N;->d:Z

    .line 8
    .line 9
    new-instance v0, Landroidx/lifecycle/D;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 15
    .line 16
    new-instance v0, LQg/e;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, p0, v1}, LQg/e;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Landroidx/lifecycle/N;->g:LQg/e;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final getLifecycle()Landroidx/lifecycle/u;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 2
    .line 3
    return-object p0
.end method
