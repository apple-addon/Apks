.class public LP2/a$b;
.super LP2/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP2/b<",
        "LP2/a$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LP2/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a()LP2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/a$b;->d()LP2/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()LP2/a$a;
    .locals 1

    .line 1
    new-instance v0, LP2/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP2/a$a;-><init>(LP2/a$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public e(IILandroid/graphics/Bitmap$Config;)LP2/a$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/b;->b()LP2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LP2/a$a;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, LP2/a$a;->b(IILandroid/graphics/Bitmap$Config;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
