.class public final synthetic Lcom/auraudio/music/tools/a1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/A$g;


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/a1;->a:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final cancelDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/a1;->a:Ljava/lang/Runnable;

    invoke-static {v0}, Lcom/auraudio/music/tools/OptionMenuUtils;->K(Ljava/lang/Runnable;)V

    return-void
.end method
