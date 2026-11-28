.class public final synthetic Lcom/auraudio/music/ui/adapters/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/e;->a:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

    iput p2, p0, Lcom/auraudio/music/ui/adapters/e;->b:I

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/e;->a:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

    iget v1, p0, Lcom/auraudio/music/ui/adapters/e;->b:I

    invoke-static {v0, v1, p1, p2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->c(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;ILandroid/widget/CompoundButton;Z)V

    return-void
.end method
