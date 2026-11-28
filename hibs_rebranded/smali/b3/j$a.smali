.class public Lb3/j$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LK2/a$a;)LK2/a;
    .locals 1

    .line 1
    new-instance v0, LK2/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LK2/a;-><init>(LK2/a$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LL2/a;
    .locals 1

    .line 1
    new-instance v0, LL2/a;

    .line 2
    .line 3
    invoke-direct {v0}, LL2/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c(Landroid/graphics/Bitmap;LP2/c;)LO2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "LP2/c;",
            ")",
            "LO2/l<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LX2/d;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LX2/d;-><init>(Landroid/graphics/Bitmap;LP2/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public d()LK2/d;
    .locals 1

    .line 1
    new-instance v0, LK2/d;

    .line 2
    .line 3
    invoke-direct {v0}, LK2/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
