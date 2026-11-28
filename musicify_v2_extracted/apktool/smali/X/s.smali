.class public final LX/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/r$a;


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "LX/K;",
            "Ljava/lang/Integer;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Loi/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/r<",
            "-",
            "LX/K;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/s;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LX/s;->b:Loi/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getKey()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LX/s;->a:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method
