.class public LP6/L1$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/L1;->h()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:LP6/L1;


# direct methods
.method public constructor <init>(LP6/L1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/L1$a;->i:LP6/L1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(LP6/L1$a;ILcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LP6/L1$a;->o(ILcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LP6/L1$a;->n(LL6/c;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a022f

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const v1, 0x7f0a0145

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v1, v0}, LL6/c;->j(IZ)LL6/c;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/widget/CheckBox;

    .line 38
    .line 39
    const v2, 0x7f0804c4

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 46
    .line 47
    new-instance v0, LP6/K1;

    .line 48
    .line 49
    invoke-direct {v0, p0, p3, p2}, LP6/K1;-><init>(LP6/L1$a;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final synthetic o(ILcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p3, p0, LP6/L1$a;->i:LP6/L1;

    .line 2
    .line 3
    invoke-static {p3}, LP6/L1;->e(LP6/L1;)LP6/L1$b;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    iget-object p3, p0, LP6/L1$a;->i:LP6/L1;

    .line 10
    .line 11
    invoke-static {p3}, LP6/L1;->e(LP6/L1;)LP6/L1$b;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-interface {p3, p1, p2}, LP6/L1$b;->a(ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
