.class public final Lcom/apple/android/music/ui/modal/V$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ui/modal/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public final c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/a;I)V
    .locals 0

    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_0

    .line 5
    new-instance p2, LVb/O;

    const/4 p3, 0x4

    invoke-direct {p2, p3}, LVb/O;-><init>(I)V

    :cond_0
    const/4 p3, 0x0

    .line 6
    invoke-direct {p0, p1, p3, p2}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;ZLoi/a;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLoi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "onClick"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/V$b;->a:Ljava/lang/String;

    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/ui/modal/V$b;->b:Z

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/V$b;->c:Loi/a;

    return-void
.end method
