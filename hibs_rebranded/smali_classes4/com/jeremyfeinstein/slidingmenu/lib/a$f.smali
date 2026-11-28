.class public Lcom/jeremyfeinstein/slidingmenu/lib/a$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/jeremyfeinstein/slidingmenu/lib/a;->b(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

.field public final synthetic b:Lcom/jeremyfeinstein/slidingmenu/lib/a;


# direct methods
.method public constructor <init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$f;->b:Lcom/jeremyfeinstein/slidingmenu/lib/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$f;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Canvas;F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$f;->b:Lcom/jeremyfeinstein/slidingmenu/lib/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a(Lcom/jeremyfeinstein/slidingmenu/lib/a;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;->a(Landroid/graphics/Canvas;F)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$f;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 11
    .line 12
    invoke-interface {v0, p1, p2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;->a(Landroid/graphics/Canvas;F)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
