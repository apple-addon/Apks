.class public Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/UserInfoItem3;->g(Landroid/content/Context;ILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/content/Context;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;->b:Ljava/lang/String;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/UserInfoItem3$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->b(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
