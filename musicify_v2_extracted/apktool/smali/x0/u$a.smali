.class public final Lx0/u$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/X;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx0/u;-><init>(Lx0/v;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lx0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/v<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lx0/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/v<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/u$a;->a:Lx0/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 1

    .line 1
    iget-object p0, p0, Lx0/u$a;->a:Lx0/v;

    .line 2
    .line 3
    iget-object v0, p0, Lx0/v;->n:Lx0/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lx0/v;->f(F)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {v0, p0}, Lx0/i;->b(Lx0/s;F)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
