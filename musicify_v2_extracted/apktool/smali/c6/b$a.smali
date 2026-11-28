.class public final Lc6/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/h$a<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;Li6/k;)Lc6/h;
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    new-instance p0, Lc6/b;

    .line 4
    .line 5
    invoke-direct {p0, p1, p2}, Lc6/b;-><init>(Landroid/graphics/Bitmap;Li6/k;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
