.class public final LO4/y;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ls3/b;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ls3/c;

    .line 2
    .line 3
    invoke-direct {v0}, Ls3/c;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LO4/x;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2}, LO4/x;-><init>(I)V

    .line 10
    .line 11
    .line 12
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 13
    .line 14
    const-class v3, Landroidx/navigation/NavControllerViewModel;

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v2, v1}, Ls3/c;->a(Lvi/d;Loi/l;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ls3/c;->b()Ls3/b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, LO4/y;->a:Ls3/b;

    .line 28
    .line 29
    return-void
.end method
