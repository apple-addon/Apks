.class public final Lp1/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# instance fields
.field public final synthetic a:Lu1/d;


# direct methods
.method public constructor <init>(Lu1/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/K;->a:Lu1/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/K;->a:Lu1/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lu1/d;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onLowMemory()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    iget-object p0, p0, Lp1/K;->a:Lu1/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lu1/d;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/K;->a:Lu1/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lu1/d;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
