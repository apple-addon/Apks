.class public final Lyd/m$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyd/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lyd/m$a;

.field public final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Lod/g;

.field public final e:Z


# direct methods
.method public constructor <init>(Lyd/m$a;LBd/u;Lod/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyd/m$a;",
            "LBd/u;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyd/m$a;->b:Lyd/m$a;

    .line 5
    .line 6
    iput-object p3, p0, Lyd/m$a;->a:Lod/l;

    .line 7
    .line 8
    iget-boolean p1, p2, LBd/u;->d:Z

    .line 9
    .line 10
    iput-boolean p1, p0, Lyd/m$a;->e:Z

    .line 11
    .line 12
    iget-object p1, p2, LBd/u;->b:Ljava/lang/Class;

    .line 13
    .line 14
    iput-object p1, p0, Lyd/m$a;->c:Ljava/lang/Class;

    .line 15
    .line 16
    iget-object p1, p2, LBd/u;->c:Lod/g;

    .line 17
    .line 18
    iput-object p1, p0, Lyd/m$a;->d:Lod/g;

    .line 19
    .line 20
    return-void
.end method
