.class public final synthetic Lcom/auraudio/music/tools/e1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Landroid/widget/CheckBox;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroid/widget/CheckBox;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/e1;->a:Landroid/widget/CheckBox;

    iput-object p2, p0, Lcom/auraudio/music/tools/e1;->b:Landroid/content/Context;

    iput-object p3, p0, Lcom/auraudio/music/tools/e1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput p4, p0, Lcom/auraudio/music/tools/e1;->d:I

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/e1;->a:Landroid/widget/CheckBox;

    iget-object v1, p0, Lcom/auraudio/music/tools/e1;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/tools/e1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v3, p0, Lcom/auraudio/music/tools/e1;->d:I

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/tools/OptionMenuUtils;->b(Landroid/widget/CheckBox;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/widget/CompoundButton;Z)V

    return-void
.end method
