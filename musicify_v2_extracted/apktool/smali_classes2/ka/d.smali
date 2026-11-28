.class public final Lka/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lka/d$a;
    }
.end annotation


# static fields
.field public static final a:Lai/t;

.field public static final b:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LSa/l;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, LSa/l;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lka/d;->a:Lai/t;

    .line 12
    .line 13
    new-instance v0, LSa/m;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-direct {v0, v1}, LSa/m;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lka/d;->b:Lai/t;

    .line 24
    .line 25
    return-void
.end method
