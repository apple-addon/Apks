.class public final LS/e$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS/e$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final c(LO1/c;I[ILO1/n;[I)V
    .locals 0

    .line 1
    sget-object p0, LO1/n;->Ltr:LO1/n;

    .line 2
    .line 3
    if-ne p4, p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    invoke-static {p3, p5, p0}, LS/e;->b([I[IZ)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 p0, 0x1

    .line 11
    invoke-static {p2, p3, p5, p0}, LS/e;->c(I[I[IZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Arrangement#Start"

    .line 2
    .line 3
    return-object p0
.end method
