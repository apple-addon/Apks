.class public final synthetic LB4/Q3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SmbActivity;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/SmbActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/Q3;->a:Lcom/auraudio/music/Activity/Activity3/SmbActivity;

    .line 5
    .line 6
    iput p2, p0, LB4/Q3;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LB4/Q3;->a:Lcom/auraudio/music/Activity/Activity3/SmbActivity;

    .line 2
    .line 3
    iget v1, p0, LB4/Q3;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/SmbActivity;->G3(Lcom/auraudio/music/Activity/Activity3/SmbActivity;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
