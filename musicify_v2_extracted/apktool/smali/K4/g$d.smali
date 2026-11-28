.class public LK4/g$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/g$d$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:LK4/g$d$a;

.field public c:Landroid/os/Messenger;

.field public final synthetic d:LK4/g;


# direct methods
.method public constructor <init>(LK4/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/g$d;->d:LK4/g;

    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LK4/g$d;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    return-void
.end method
