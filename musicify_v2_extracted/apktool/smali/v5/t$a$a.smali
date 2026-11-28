.class public final Lv5/t$a$a;
.super Lv5/s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv5/t$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF/a;

.field public final synthetic b:Lv5/t$a;


# direct methods
.method public constructor <init>(Lv5/t$a;LF/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv5/t$a$a;->b:Lv5/t$a;

    .line 5
    .line 6
    iput-object p2, p0, Lv5/t$a$a;->a:LF/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(Lv5/p;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv5/t$a$a;->b:Lv5/t$a;

    .line 2
    .line 3
    iget-object v0, v0, Lv5/t$a;->b:Landroid/view/ViewGroup;

    .line 4
    .line 5
    iget-object v1, p0, Lv5/t$a$a;->a:LF/a;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lv5/p;->y(Lv5/p$d;)Lv5/p;

    .line 17
    .line 18
    .line 19
    return-void
.end method
