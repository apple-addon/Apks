.class public LV2/h;
.super LT2/p;
.source "SourceFile"

# interfaces
.implements LV2/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV2/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LT2/p<",
        "Ljava/io/InputStream;",
        ">;",
        "LV2/f<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(LT2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/l<",
            "Landroid/net/Uri;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, LT2/p;-><init>(LT2/l;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-class v0, Landroid/net/Uri;

    invoke-static {v0, p1}, LI2/l;->g(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    move-result-object p1

    invoke-direct {p0, p1}, LV2/h;-><init>(LT2/l;)V

    return-void
.end method
