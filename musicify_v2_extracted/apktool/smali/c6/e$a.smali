.class public final Lc6/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc6/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/h$a<",
        "Landroid/graphics/drawable/Drawable;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;Li6/k;)Lc6/h;
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    new-instance p0, Lc6/e;

    .line 4
    .line 5
    invoke-direct {p0, p1, p2}, Lc6/e;-><init>(Landroid/graphics/drawable/Drawable;Li6/k;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
