.class public final synthetic Lcom/apple/android/music/common/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/d0;->a:Lcom/apple/android/music/common/MainContentActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "buttonView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lja/Y;->u(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v0, 0x35

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/common/d0;->a:Lcom/apple/android/music/common/MainContentActivity;

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/MainContentActivity;->k1(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
