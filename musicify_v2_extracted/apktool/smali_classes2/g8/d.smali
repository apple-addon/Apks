.class public final synthetic Lg8/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lg8/e;

.field public final synthetic b:Lg8/a;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lg8/e;Lg8/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg8/d;->a:Lg8/e;

    .line 5
    .line 6
    iput-object p2, p0, Lg8/d;->b:Lg8/a;

    .line 7
    .line 8
    iput-object p3, p0, Lg8/d;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lg8/d;->a:Lg8/e;

    .line 2
    .line 3
    iget-object v1, v0, Lg8/e;->a:Landroid/graphics/Typeface;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/graphics/Typeface;->getWeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-object v2, LD1/p;->f:LD1/p;

    .line 10
    .line 11
    iget v2, v2, LD1/p;->a:I

    .line 12
    .line 13
    if-ge v1, v2, :cond_0

    .line 14
    .line 15
    iget-object v3, p0, Lg8/d;->b:Lg8/a;

    .line 16
    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    const-wide/16 v6, 0x0

    .line 20
    .line 21
    const/16 v8, 0x1e

    .line 22
    .line 23
    invoke-static/range {v3 .. v8}, Lg8/a;->a(Lg8/a;JJI)Lg8/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object p0, p0, Lg8/d;->c:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lg8/a;->b(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_0
    iget-object p0, v0, Lg8/e;->a:Landroid/graphics/Typeface;

    .line 35
    .line 36
    return-object p0
.end method
