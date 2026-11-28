.class public final Lgc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgc/b;->a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lgc/b;->a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
