.class public final La8/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:La8/a;

.field public final synthetic b:La8/d;


# direct methods
.method public constructor <init>(La8/d;La8/a;)V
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
    iput-object p1, p0, La8/c;->b:La8/d;

    .line 5
    .line 6
    iput-object p2, p0, La8/c;->a:La8/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, La8/c;->b:La8/d;

    .line 2
    .line 3
    iget-object v0, p1, La8/d;->e:La8/d$a;

    .line 4
    .line 5
    iget-object p1, p1, La8/d;->g:Landroid/widget/PopupWindow;

    .line 6
    .line 7
    iget-object p0, p0, La8/c;->a:La8/a;

    .line 8
    .line 9
    invoke-interface {v0, p0, p1}, La8/d$a;->a(La8/a;Landroid/widget/PopupWindow;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
