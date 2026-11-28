.class public final Lke/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lke/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final c:Lke/f$a;


# instance fields
.field public final a:LEi/k0;

.field public final b:Landroid/os/Looper;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LEi/k0;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, LEi/k0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lke/f$a;

    .line 13
    .line 14
    invoke-direct {v2, v0, v1}, Lke/f$a;-><init>(LEi/k0;Landroid/os/Looper;)V

    .line 15
    .line 16
    .line 17
    sput-object v2, Lke/f$a;->c:Lke/f$a;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(LEi/k0;Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lke/f$a;->a:LEi/k0;

    .line 5
    .line 6
    iput-object p2, p0, Lke/f$a;->b:Landroid/os/Looper;

    .line 7
    .line 8
    return-void
.end method
