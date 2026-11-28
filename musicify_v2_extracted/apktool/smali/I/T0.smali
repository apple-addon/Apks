.class public final LI/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/S0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;",
        "LI/S0<",
        "TT;TV;>;"
    }
.end annotation


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TV;TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-TT;+TV;>;",
            "Loi/l<",
            "-TV;+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/T0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LI/T0;->b:Loi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "TT;TV;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/T0;->a:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "TV;TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/T0;->b:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method
