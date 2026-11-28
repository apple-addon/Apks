.class public final synthetic Lcom/auraudio/music/tools/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/A$g;


# instance fields
.field public final synthetic a:Landroid/widget/EditText;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/L;->a:Landroid/widget/EditText;

    return-void
.end method


# virtual methods
.method public final cancelDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/L;->a:Landroid/widget/EditText;

    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->o(Landroid/widget/EditText;)V

    return-void
.end method
