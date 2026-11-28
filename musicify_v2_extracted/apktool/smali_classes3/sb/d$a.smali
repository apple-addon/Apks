.class public final Lsb/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsb/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a()Lsb/c;
    .locals 1

    .line 1
    sget-object v0, Lsb/d;->b:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lsb/c;

    .line 8
    .line 9
    return-object v0
.end method
