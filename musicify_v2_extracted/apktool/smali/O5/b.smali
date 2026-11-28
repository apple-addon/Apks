.class public final LO5/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:LO5/c;

.field public final b:LJ4/n;

.field public final c:LC4/f;

.field public final d:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "DelayedWorkTracker"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(LO5/c;LJ4/n;LC4/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO5/b;->a:LO5/c;

    .line 5
    .line 6
    iput-object p2, p0, LO5/b;->b:LJ4/n;

    .line 7
    .line 8
    iput-object p3, p0, LO5/b;->c:LC4/f;

    .line 9
    .line 10
    new-instance p1, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LO5/b;->d:Ljava/util/HashMap;

    .line 16
    .line 17
    return-void
.end method
