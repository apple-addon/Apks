.class public final synthetic Lcom/auraudio/music/helpers/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/helpers/KeyboardWorkaround;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/KeyboardWorkaround;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/helpers/g;->a:Lcom/auraudio/music/helpers/KeyboardWorkaround;

    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/g;->a:Lcom/auraudio/music/helpers/KeyboardWorkaround;

    invoke-static {v0}, Lcom/auraudio/music/helpers/KeyboardWorkaround;->a(Lcom/auraudio/music/helpers/KeyboardWorkaround;)V

    return-void
.end method
