.class public final Lxg/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxg/f$a;
    }
.end annotation


# static fields
.field public static final c:Lxg/f$a;


# instance fields
.field public final a:LBg/g;

.field public b:Lxg/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lxg/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lxg/f;->c:Lxg/f$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LBg/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxg/f;->a:LBg/g;

    .line 5
    .line 6
    sget-object p1, Lxg/f;->c:Lxg/f$a;

    .line 7
    .line 8
    iput-object p1, p0, Lxg/f;->b:Lxg/d;

    .line 9
    .line 10
    return-void
.end method
