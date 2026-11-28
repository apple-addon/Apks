.class public Landroidx/mediarouter/app/m;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final sDefault:Landroidx/mediarouter/app/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/mediarouter/app/m;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/mediarouter/app/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/mediarouter/app/m;->sDefault:Landroidx/mediarouter/app/m;

    .line 7
    .line 8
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

.method public static getDefault()Landroidx/mediarouter/app/m;
    .locals 1

    .line 1
    sget-object v0, Landroidx/mediarouter/app/m;->sDefault:Landroidx/mediarouter/app/m;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public onCreateChooserDialogFragment()Landroidx/mediarouter/app/e;
    .locals 0

    .line 1
    new-instance p0, Landroidx/mediarouter/app/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/mediarouter/app/e;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public onCreateControllerDialogFragment()Landroidx/mediarouter/app/l;
    .locals 0

    .line 1
    new-instance p0, Landroidx/mediarouter/app/l;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/mediarouter/app/l;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
