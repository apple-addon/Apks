.class public interface abstract Lv5/p$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv5/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "e"
.end annotation


# static fields
.field public static final K:LJ3/y;

.field public static final N:LI8/a;

.field public static final O:LI/B0;

.field public static final P:LA3/f;

.field public static final R:LHd/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ3/y;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lv5/p$e;->K:LJ3/y;

    .line 7
    .line 8
    new-instance v0, LI8/a;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lv5/p$e;->N:LI8/a;

    .line 14
    .line 15
    new-instance v0, LI/B0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lv5/p$e;->O:LI/B0;

    .line 21
    .line 22
    new-instance v0, LA3/f;

    .line 23
    .line 24
    const/4 v1, 0x7

    .line 25
    invoke-direct {v0, v1}, LA3/f;-><init>(I)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lv5/p$e;->P:LA3/f;

    .line 29
    .line 30
    new-instance v0, LHd/a;

    .line 31
    .line 32
    const/16 v1, 0x9

    .line 33
    .line 34
    invoke-direct {v0, v1}, LHd/a;-><init>(I)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lv5/p$e;->R:LHd/a;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public abstract e(Lv5/p$d;Lv5/p;)V
.end method
