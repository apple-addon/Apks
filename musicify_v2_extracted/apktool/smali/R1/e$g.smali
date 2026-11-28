.class public final LR1/e$g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/content/Context;",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TT;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "LO0/i;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/e$g;->a:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, LR1/e$g;->b:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, LR1/e$g;->c:Loi/l;

    .line 6
    .line 7
    iput-object p4, p0, LR1/e$g;->d:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, LR1/e$g;->e:Loi/l;

    .line 10
    .line 11
    iput p6, p0, LR1/e$g;->f:I

    .line 12
    .line 13
    iput p7, p0, LR1/e$g;->g:I

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LR1/e$g;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v2, p0, LR1/e$g;->c:Loi/l;

    .line 18
    .line 19
    iget v7, p0, LR1/e$g;->g:I

    .line 20
    .line 21
    iget-object v0, p0, LR1/e$g;->a:Loi/l;

    .line 22
    .line 23
    iget-object v1, p0, LR1/e$g;->b:LO0/i;

    .line 24
    .line 25
    iget-object v3, p0, LR1/e$g;->d:Loi/l;

    .line 26
    .line 27
    iget-object v4, p0, LR1/e$g;->e:Loi/l;

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
