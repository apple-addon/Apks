.class public interface abstract Lod/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lod/c$a;
    }
.end annotation


# static fields
.field public static final J:Lhd/i$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lhd/i$d;

    .line 2
    .line 3
    invoke-direct {v0}, Lhd/i$d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lod/c;->J:Lhd/i$d;

    .line 7
    .line 8
    sget-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract a()Lud/g;
.end method

.method public abstract b(Lqd/f;Ljava/lang/Class;)Lhd/i$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lhd/i$d;"
        }
    .end annotation
.end method

.method public abstract c(Lqd/f;Ljava/lang/Class;)Lhd/p$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lhd/p$b;"
        }
    .end annotation
.end method
