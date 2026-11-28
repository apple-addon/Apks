.class public final LJi/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LWi/m;

.field public final b:LJi/g;

.field public final c:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ldj/b;",
            "Lnj/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJi/g;LWi/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LJi/a;->a:LWi/m;

    .line 5
    .line 6
    iput-object p1, p0, LJi/a;->b:LJi/g;

    .line 7
    .line 8
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LJi/a;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    return-void
.end method
