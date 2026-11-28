.class public final Lg8/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/graphics/Typeface;

.field public final b:Lai/t;


# direct methods
.method public constructor <init>(Lg8/a;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lg8/a;->b(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lg8/e;->a:Landroid/graphics/Typeface;

    .line 14
    .line 15
    new-instance v0, Lg8/d;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1, p2}, Lg8/d;-><init>(Lg8/e;Lg8/a;Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lg8/e;->b:Lai/t;

    .line 25
    .line 26
    return-void
.end method
