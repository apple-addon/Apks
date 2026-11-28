.class public final Lsg/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/d$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Lsg/d$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsg/d;->a:Landroid/content/Context;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lsg/d;->b:Lsg/d$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Lsg/d$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lsg/d;->b:Lsg/d$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lsg/d$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lsg/d$a;-><init>(Lsg/d;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lsg/d;->b:Lsg/d$a;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lsg/d;->b:Lsg/d$a;

    .line 13
    .line 14
    return-object p0
.end method
