.class public Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/content/Context;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$a;->b:I

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->b(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
