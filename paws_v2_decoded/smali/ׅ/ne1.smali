.class public final Lׅ/ne1;
.super Lׅ/oe1;
.source "_"


# instance fields
.field public final H:Lׅ/zc1;

.field public final Р:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Lׅ/bf1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/zc1;

    .line 5
    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    invoke-direct {p1, p0, v0}, Lׅ/zc1;-><init>(Lׅ/he;I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/ne1;->H:Lׅ/zc1;

    .line 12
    .line 13
    new-instance p1, Lׅ/О;

    .line 14
    .line 15
    const/16 v0, 0x1d

    .line 16
    .line 17
    invoke-direct {p1, v0, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lׅ/ne1;->Р:Lkotlin/Lazy;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final F0(Ljava/lang/String;)Lׅ/ph1;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/ne1;->Р:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/pe1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/pe1;->C:Lׅ/dd1;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ne1;->H:Lׅ/zc1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final О()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ne1;->Р:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/pe1;

    .line 8
    .line 9
    return-object v0
.end method
