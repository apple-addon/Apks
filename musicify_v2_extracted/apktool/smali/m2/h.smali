.class public final synthetic Lm2/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lm2/g$c;

.field public final synthetic b:Landroid/graphics/Typeface;


# direct methods
.method public synthetic constructor <init>(Lm2/g$c;Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm2/h;->a:Lm2/g$c;

    .line 5
    .line 6
    iput-object p2, p0, Lm2/h;->b:Landroid/graphics/Typeface;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lm2/h;->b:Landroid/graphics/Typeface;

    .line 2
    .line 3
    iget-object p0, p0, Lm2/h;->a:Lm2/g$c;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lm2/g$c;->c(Landroid/graphics/Typeface;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
