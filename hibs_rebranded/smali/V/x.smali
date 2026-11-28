.class public final synthetic LV/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroid/location/LocationManager;

.field public final synthetic b:LV/y$j;


# direct methods
.method public synthetic constructor <init>(Landroid/location/LocationManager;LV/y$j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/x;->a:Landroid/location/LocationManager;

    .line 5
    .line 6
    iput-object p2, p0, LV/x;->b:LV/y$j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LV/x;->a:Landroid/location/LocationManager;

    .line 2
    .line 3
    iget-object v1, p0, LV/x;->b:LV/y$j;

    .line 4
    .line 5
    invoke-static {v0, v1}, LV/y;->b(Landroid/location/LocationManager;LV/y$j;)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
