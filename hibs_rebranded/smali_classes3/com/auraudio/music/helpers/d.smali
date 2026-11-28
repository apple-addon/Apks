.class public final synthetic Lcom/auraudio/music/helpers/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

.field public final synthetic b:LP6/A;

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;LP6/A;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/helpers/d;->a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/helpers/d;->b:LP6/A;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/helpers/d;->c:Landroid/app/Activity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/helpers/d;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/helpers/d;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/d;->a:Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    iget-object v1, p0, Lcom/auraudio/music/helpers/d;->b:LP6/A;

    iget-object v2, p0, Lcom/auraudio/music/helpers/d;->c:Landroid/app/Activity;

    iget-object v3, p0, Lcom/auraudio/music/helpers/d;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/helpers/d;->e:Ljava/lang/String;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->a(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;LP6/A;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method
