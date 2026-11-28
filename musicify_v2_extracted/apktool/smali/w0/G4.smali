.class public final synthetic Lw0/G4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lm1/y0;

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/internal/D;


# direct methods
.method public synthetic constructor <init>(Lm1/y0;IILm1/y0;ILkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/G4;->a:Lm1/y0;

    .line 5
    .line 6
    iput p2, p0, Lw0/G4;->b:I

    .line 7
    .line 8
    iput p3, p0, Lw0/G4;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lw0/G4;->d:Lm1/y0;

    .line 11
    .line 12
    iput p5, p0, Lw0/G4;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lw0/G4;->f:Lkotlin/jvm/internal/D;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lw0/G4;->a:Lm1/y0;

    .line 4
    .line 5
    iget v1, p0, Lw0/G4;->b:I

    .line 6
    .line 7
    iget v2, p0, Lw0/G4;->c:I

    .line 8
    .line 9
    invoke-static {p1, v0, v1, v2}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lw0/G4;->f:Lkotlin/jvm/internal/D;

    .line 13
    .line 14
    iget v0, v0, Lkotlin/jvm/internal/D;->a:I

    .line 15
    .line 16
    iget-object v1, p0, Lw0/G4;->d:Lm1/y0;

    .line 17
    .line 18
    iget p0, p0, Lw0/G4;->e:I

    .line 19
    .line 20
    invoke-static {p1, v1, p0, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
