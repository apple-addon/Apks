.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->onLoading(JJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:D

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;D)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;->a:D

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 6
    .line 7
    iget-wide v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;->a:D

    .line 8
    .line 9
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/ArcView;->setProgress(Ljava/lang/Double;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->g:Landroid/widget/TextView;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-wide v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c$a;->a:D

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "%"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
