.class public final synthetic Lcom/auraudio/music/Activity/t4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity$g;

.field public final synthetic b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public final synthetic d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public final synthetic e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity$g;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/t4;->a:Lcom/auraudio/music/Activity/UsbHidActivity$g;

    iput-object p2, p0, Lcom/auraudio/music/Activity/t4;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p3, p0, Lcom/auraudio/music/Activity/t4;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p4, p0, Lcom/auraudio/music/Activity/t4;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p5, p0, Lcom/auraudio/music/Activity/t4;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-boolean p6, p0, Lcom/auraudio/music/Activity/t4;->f:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/t4;->a:Lcom/auraudio/music/Activity/UsbHidActivity$g;

    iget-object v1, p0, Lcom/auraudio/music/Activity/t4;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iget-object v2, p0, Lcom/auraudio/music/Activity/t4;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iget-object v3, p0, Lcom/auraudio/music/Activity/t4;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iget-object v4, p0, Lcom/auraudio/music/Activity/t4;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iget-boolean v5, p0, Lcom/auraudio/music/Activity/t4;->f:Z

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e(Lcom/auraudio/music/Activity/UsbHidActivity$g;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Z)V

    return-void
.end method
