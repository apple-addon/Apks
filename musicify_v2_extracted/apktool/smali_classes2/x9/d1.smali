.class public final Lx9/d1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx9/d1$a;
    }
.end annotation


# static fields
.field public static final a:Lx9/d1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lx9/d1;

    .line 2
    .line 3
    invoke-direct {v0}, Lx9/d1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lx9/d1;->a:Lx9/d1;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lx9/d1;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
