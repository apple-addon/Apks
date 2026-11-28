.class public final Lvg/k;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Lvg/i;

.field public static final e:Lvg/j;


# instance fields
.field public final a:LBg/g;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lvg/i;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvg/k;->d:Lvg/i;

    .line 7
    .line 8
    new-instance v0, Lvg/j;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lvg/k;->e:Lvg/j;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(LBg/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lvg/k;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lvg/k;->c:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p1, p0, Lvg/k;->a:LBg/g;

    .line 10
    .line 11
    return-void
.end method
