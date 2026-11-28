.class public Lv7/w$c;
.super Ls7/d$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/w;->u(Lr7/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/A;

.field public final synthetic b:Lv7/w;


# direct methods
.method public constructor <init>(Lv7/w;Lr7/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/w$c;->b:Lv7/w;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/w$c;->a:Lr7/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ls7/d$a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ls7/d$a;->w(Lr7/I;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lr7/G;->O()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lv7/w$c;->a:Lr7/A;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-interface {p1, p2}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lv7/w$c;->a:Lr7/A;

    .line 14
    .line 15
    invoke-interface {p1}, Lr7/I;->close()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
