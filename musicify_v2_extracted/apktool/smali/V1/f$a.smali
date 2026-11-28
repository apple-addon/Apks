.class public final LV1/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV1/f;->j(LV1/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "LV1/g;",
        ">;"
    }
.end annotation


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LV1/g;

    .line 2
    .line 3
    check-cast p2, LV1/g;

    .line 4
    .line 5
    iget p0, p1, LV1/g;->b:I

    .line 6
    .line 7
    iget p1, p2, LV1/g;->b:I

    .line 8
    .line 9
    sub-int/2addr p0, p1

    .line 10
    return p0
.end method
