.class public final Lm7/d$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method public static a(Z)Lm7/d;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lm7/d;->m:Lai/t;

    .line 4
    .line 5
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm7/d;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lm7/d;->n:Lai/t;

    .line 13
    .line 14
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lm7/d;

    .line 19
    .line 20
    return-object p0
.end method
