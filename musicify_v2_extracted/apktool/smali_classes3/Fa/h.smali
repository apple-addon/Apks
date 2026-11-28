.class public final synthetic LFa/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LFa/i;


# direct methods
.method public synthetic constructor <init>(LFa/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LFa/h;->a:LFa/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, LFa/h;->a:LFa/i;

    .line 2
    .line 3
    iget-object p0, p0, LFa/i;->k:LHa/b;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, LHa/b;->j0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
