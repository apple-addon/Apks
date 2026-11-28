.class public Lcom/auraudio/music/onlinesource/sonyhires/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b;->j2(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/b$a$a;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$a$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b$a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->t(Landroid/app/Activity;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
