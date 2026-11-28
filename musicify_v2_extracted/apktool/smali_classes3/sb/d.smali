.class public final Lsb/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsb/d$a;,
        Lsb/d$b;
    }
.end annotation


# static fields
.field public static final a:Lsb/d$b;

.field public static final b:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lsb/d$b;->OkHttp:Lsb/d$b;

    .line 2
    .line 3
    sput-object v0, Lsb/d;->a:Lsb/d$b;

    .line 4
    .line 5
    new-instance v0, LR4/b;

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-direct {v0, v1}, LR4/b;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lsb/d;->b:Lai/t;

    .line 16
    .line 17
    return-void
.end method
