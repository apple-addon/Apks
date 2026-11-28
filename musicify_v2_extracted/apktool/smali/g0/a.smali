.class public final synthetic Lg0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# instance fields
.field public final synthetic a:Le0/d;

.field public final synthetic b:Lg0/b$a;


# direct methods
.method public synthetic constructor <init>(Le0/d;Lg0/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/a;->a:Le0/d;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/a;->b:Lg0/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onMenuItemClick(Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lg0/a;->a:Le0/d;

    .line 2
    .line 3
    iget-object p1, p1, Le0/d;->d:Loi/l;

    .line 4
    .line 5
    iget-object p0, p0, Lg0/a;->b:Lg0/b$a;

    .line 6
    .line 7
    iget-object p0, p0, Lg0/b$a;->a:Lg0/b$b;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0
.end method
