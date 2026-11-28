.class public final Lcom/apple/android/music/common/fragment/a$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Lcom/apple/android/music/common/fragment/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/a;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a$d;->b:Lcom/apple/android/music/common/fragment/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a$d;->a:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a$d;->a:Loi/a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a$d;->b:Lcom/apple/android/music/common/fragment/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->reload()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
