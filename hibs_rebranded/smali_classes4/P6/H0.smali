.class public final synthetic LP6/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LP6/K0;

.field public final synthetic b:Lcom/hiby/music/sdk/net/smb/SmbDevice;


# direct methods
.method public synthetic constructor <init>(LP6/K0;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/H0;->a:LP6/K0;

    .line 5
    .line 6
    iput-object p2, p0, LP6/H0;->b:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/H0;->a:LP6/K0;

    .line 2
    .line 3
    iget-object v1, p0, LP6/H0;->b:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LP6/K0;->g(LP6/K0;Lcom/hiby/music/sdk/net/smb/SmbDevice;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
