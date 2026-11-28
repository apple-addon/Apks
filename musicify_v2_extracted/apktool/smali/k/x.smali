.class public final Lk/x;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk/x$a;
    }
.end annotation


# static fields
.field public static d:Lk/x;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/location/LocationManager;

.field public final c:Lk/x$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/location/LocationManager;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lk/x$a;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lk/x;->c:Lk/x$a;

    .line 10
    .line 11
    iput-object p1, p0, Lk/x;->a:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p2, p0, Lk/x;->b:Landroid/location/LocationManager;

    .line 14
    .line 15
    return-void
.end method
