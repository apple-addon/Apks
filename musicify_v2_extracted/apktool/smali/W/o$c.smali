.class public final LW/o$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/g$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW/o;->X0(Loi/l;I)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LW/o;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LW/k$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I


# direct methods
.method public constructor <init>(LW/o;Lkotlin/jvm/internal/F;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW/o;",
            "Lkotlin/jvm/internal/F<",
            "LW/k$a;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/o$c;->a:LW/o;

    .line 5
    .line 6
    iput-object p2, p0, LW/o$c;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput p3, p0, LW/o$c;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, LW/o$c;->b:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LW/k$a;

    .line 6
    .line 7
    iget-object v1, p0, LW/o$c;->a:LW/o;

    .line 8
    .line 9
    iget p0, p0, LW/o$c;->c:I

    .line 10
    .line 11
    invoke-virtual {v1, v0, p0}, LW/o;->r2(LW/k$a;I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method
