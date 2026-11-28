.class public final Lׅ/pe1;
.super Lׅ/le1;
.source "_"


# instance fields
.field public final C:Lׅ/dd1;

.field public final o:Lׅ/au0;

.field public final о:Lׅ/ne1;


# direct methods
.method public constructor <init>(Lׅ/ne1;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, v0, v1}, Lׅ/le1;-><init>(Lׅ/bf1;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/pe1;->о:Lׅ/ne1;

    .line 8
    .line 9
    new-instance p1, Lׅ/au0;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/pe1;->o:Lׅ/au0;

    .line 15
    .line 16
    new-instance p1, Lׅ/dd1;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/pe1;->C:Lׅ/dd1;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pe1;->o:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pe1;->о:Lׅ/ne1;

    .line 2
    .line 3
    return-object v0
.end method
