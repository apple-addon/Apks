.class public final synthetic Lׅ/gp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/rj0;


# direct methods
.method public synthetic constructor <init>(Lׅ/rj0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/gp1;->B:Lׅ/rj0;

    .line 5
    .line 6
    iput p2, p0, Lׅ/gp1;->A:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lׅ/x61;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/gp1;->B:Lׅ/rj0;

    .line 4
    .line 5
    check-cast v0, Lׅ/h0;

    .line 6
    .line 7
    iget v1, p1, Lׅ/x61;->В:I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget v0, p0, Lׅ/gp1;->A:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Lׅ/sj0;->x(F)V

    .line 22
    .line 23
    .line 24
    const v0, 0x3a83126f    # 0.001f

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lׅ/sj0;->K(F)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lׅ/sj0;->Н(F)V

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p1
.end method
