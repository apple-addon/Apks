.class public LV2/g;
.super LT2/n;
.source "SourceFile"

# interfaces
.implements LV2/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV2/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LT2/n<",
        "Ljava/io/InputStream;",
        ">;",
        "LV2/f<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-class v0, Landroid/net/Uri;

    invoke-static {v0, p1}, LI2/l;->g(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LV2/g;-><init>(Landroid/content/Context;LT2/l;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LT2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LT2/l<",
            "Landroid/net/Uri;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, LT2/n;-><init>(Landroid/content/Context;LT2/l;)V

    return-void
.end method
