.class public final synthetic LP6/K1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LP6/L1$a;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public synthetic constructor <init>(LP6/L1$a;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/K1;->a:LP6/L1$a;

    .line 5
    .line 6
    iput p2, p0, LP6/K1;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LP6/K1;->c:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/K1;->a:LP6/L1$a;

    .line 2
    .line 3
    iget v1, p0, LP6/K1;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LP6/K1;->c:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, LP6/L1$a;->m(LP6/L1$a;ILcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
