.class public Lh6/a;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/a$a;,
        Lh6/a$c;,
        Lh6/a$b;
    }
.end annotation


# static fields
.field public static final e:Ljava/lang/String; = "ChannelListViewAdapter"


# instance fields
.field public a:Lh6/a$b;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;"
        }
    .end annotation
.end field

.field public c:Landroid/content/Context;

.field public d:Lh6/a$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lh6/a;->b:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lh6/a;->c:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lh6/a;)Lh6/a$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/a;->d:Lh6/a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lh6/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/a;->c:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f080492

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LI2/b;->y0(I)LI2/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final d(Lh6/a$c;Ljava/util/List;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh6/a$c;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;I)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lh6/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3}, Lh6/a$b;-><init>(Lh6/a;Ljava/util/List;I)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lh6/a;->a:Lh6/a$b;

    .line 7
    .line 8
    iget-object p2, p1, Lh6/a$c;->t:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p1, Lh6/a$c;->u:Landroid/widget/LinearLayout;

    .line 14
    .line 15
    iget-object p3, p0, Lh6/a;->a:Lh6/a$b;

    .line 16
    .line 17
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p1, Lh6/a$c;->v:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    iget-object p3, p0, Lh6/a;->a:Lh6/a$b;

    .line 23
    .line 24
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 25
    .line 26
    .line 27
    iget-object p2, p1, Lh6/a$c;->w:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    iget-object p3, p0, Lh6/a;->a:Lh6/a$b;

    .line 30
    .line 31
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p1, Lh6/a$c;->x:Landroid/widget/LinearLayout;

    .line 35
    .line 36
    iget-object p3, p0, Lh6/a;->a:Lh6/a$b;

    .line 37
    .line 38
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p1, Lh6/a$c;->y:Landroid/widget/LinearLayout;

    .line 42
    .line 43
    iget-object p3, p0, Lh6/a;->a:Lh6/a$b;

    .line 44
    .line 45
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p1, Lh6/a$c;->A:Landroid/widget/RelativeLayout;

    .line 49
    .line 50
    iget-object p2, p0, Lh6/a;->a:Lh6/a$b;

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public e(Lh6/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/a;->d:Lh6/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh6/a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lh6/a;->b:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/a;->b:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    move/from16 v1, p1

    if-nez p2, :cond_0

    .line 2
    iget-object v2, v0, Lh6/a;->c:Landroid/content/Context;

    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v2

    const v3, 0x7f0d02b2

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v2

    .line 3
    new-instance v3, Lh6/a$c;

    invoke-direct {v3, v0}, Lh6/a$c;-><init>(Lh6/a;)V

    const v4, 0x7f0a0622

    .line 4
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    const v5, 0x7f0a060e

    .line 5
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    const v6, 0x7f0a060f

    .line 6
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    const v7, 0x7f0a0610

    .line 7
    invoke-virtual {v2, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/TextView;

    const v8, 0x7f0a0611

    .line 8
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Landroid/widget/TextView;

    const v9, 0x7f0a0612

    .line 9
    invoke-virtual {v2, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/TextView;

    const v10, 0x7f0a0613

    .line 10
    invoke-virtual {v2, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v10

    check-cast v10, Landroid/widget/TextView;

    const v11, 0x7f0a0614

    .line 11
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/TextView;

    const v12, 0x7f0a0615

    .line 12
    invoke-virtual {v2, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v12

    check-cast v12, Landroid/widget/TextView;

    const v13, 0x7f0a0616

    .line 13
    invoke-virtual {v2, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Landroid/widget/TextView;

    const v14, 0x7f0a0617

    .line 14
    invoke-virtual {v2, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v14

    check-cast v14, Landroid/widget/TextView;

    const v15, 0x7f0a0618

    .line 15
    invoke-virtual {v2, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v15

    check-cast v15, Landroid/widget/TextView;

    const v1, 0x7f0a0619

    .line 16
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    const v0, 0x7f0a061a

    .line 17
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    move-object/from16 p2, v1

    const v1, 0x7f0a061b

    .line 18
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    move-object/from16 p3, v15

    const v15, 0x7f0a061c

    .line 19
    invoke-virtual {v2, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v15

    check-cast v15, Landroid/widget/ImageView;

    move-object/from16 v16, v14

    const v14, 0x7f0a061d

    .line 20
    invoke-virtual {v2, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v14

    check-cast v14, Landroid/widget/ImageView;

    move-object/from16 v17, v13

    const v13, 0x7f0a061e

    .line 21
    invoke-virtual {v2, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v13

    check-cast v13, Landroid/widget/ImageView;

    move-object/from16 v18, v12

    const v12, 0x7f0a061f

    .line 22
    invoke-virtual {v2, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v12

    check-cast v12, Landroid/widget/ImageView;

    move-object/from16 v19, v11

    const v11, 0x7f0a0608

    .line 23
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/LinearLayout;

    move-object/from16 v20, v11

    const v11, 0x7f0a0609

    .line 24
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/LinearLayout;

    move-object/from16 v21, v11

    const v11, 0x7f0a060a

    .line 25
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/LinearLayout;

    move-object/from16 v22, v11

    const v11, 0x7f0a060b

    .line 26
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/LinearLayout;

    move-object/from16 v23, v11

    const v11, 0x7f0a060c

    .line 27
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/LinearLayout;

    move-object/from16 v24, v11

    const v11, 0x7f0a060d

    .line 28
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/LinearLayout;

    move-object/from16 v25, v11

    const v11, 0x7f0a0620

    .line 29
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/RelativeLayout;

    .line 30
    iput-object v4, v3, Lh6/a$c;->a:Landroid/widget/TextView;

    .line 31
    iput-object v5, v3, Lh6/a$c;->b:Landroid/widget/TextView;

    .line 32
    iput-object v6, v3, Lh6/a$c;->c:Landroid/widget/TextView;

    .line 33
    iput-object v7, v3, Lh6/a$c;->d:Landroid/widget/TextView;

    .line 34
    iput-object v8, v3, Lh6/a$c;->e:Landroid/widget/TextView;

    .line 35
    iput-object v9, v3, Lh6/a$c;->f:Landroid/widget/TextView;

    .line 36
    iput-object v10, v3, Lh6/a$c;->g:Landroid/widget/TextView;

    .line 37
    iput-object v0, v3, Lh6/a$c;->n:Landroid/widget/ImageView;

    .line 38
    iput-object v1, v3, Lh6/a$c;->o:Landroid/widget/ImageView;

    .line 39
    iput-object v15, v3, Lh6/a$c;->p:Landroid/widget/ImageView;

    .line 40
    iput-object v14, v3, Lh6/a$c;->q:Landroid/widget/ImageView;

    .line 41
    iput-object v13, v3, Lh6/a$c;->r:Landroid/widget/ImageView;

    .line 42
    iput-object v12, v3, Lh6/a$c;->s:Landroid/widget/ImageView;

    move-object/from16 v0, v19

    .line 43
    iput-object v0, v3, Lh6/a$c;->h:Landroid/widget/TextView;

    move-object/from16 v12, v18

    .line 44
    iput-object v12, v3, Lh6/a$c;->i:Landroid/widget/TextView;

    move-object/from16 v13, v17

    .line 45
    iput-object v13, v3, Lh6/a$c;->j:Landroid/widget/TextView;

    move-object/from16 v14, v16

    .line 46
    iput-object v14, v3, Lh6/a$c;->k:Landroid/widget/TextView;

    move-object/from16 v15, p3

    .line 47
    iput-object v15, v3, Lh6/a$c;->l:Landroid/widget/TextView;

    move-object/from16 v1, p2

    .line 48
    iput-object v1, v3, Lh6/a$c;->m:Landroid/widget/TextView;

    move-object/from16 v0, v20

    .line 49
    iput-object v0, v3, Lh6/a$c;->t:Landroid/widget/LinearLayout;

    move-object/from16 v0, v21

    .line 50
    iput-object v0, v3, Lh6/a$c;->u:Landroid/widget/LinearLayout;

    move-object/from16 v0, v22

    .line 51
    iput-object v0, v3, Lh6/a$c;->v:Landroid/widget/LinearLayout;

    move-object/from16 v0, v23

    .line 52
    iput-object v0, v3, Lh6/a$c;->w:Landroid/widget/LinearLayout;

    move-object/from16 v0, v24

    .line 53
    iput-object v0, v3, Lh6/a$c;->x:Landroid/widget/LinearLayout;

    move-object/from16 v0, v25

    .line 54
    iput-object v0, v3, Lh6/a$c;->y:Landroid/widget/LinearLayout;

    .line 55
    iput-object v11, v3, Lh6/a$c;->A:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a0602

    .line 56
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    .line 57
    iput-object v0, v3, Lh6/a$c;->z:Landroid/widget/ImageView;

    .line 58
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    move-object/from16 v0, p0

    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lh6/a$c;

    move-object/from16 v0, p0

    move-object/from16 v2, p2

    .line 60
    :goto_0
    iget-object v1, v0, Lh6/a;->b:Ljava/util/List;

    if-eqz v1, :cond_a

    move/from16 v4, p1

    .line 61
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 62
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getChannelResourceList()Ljava/util/List;

    move-result-object v5

    .line 63
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    if-eqz v6, :cond_a

    .line 64
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "getView: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "--"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getResourceType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v6, "ChannelListViewAdapter"

    invoke-static {v6, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 65
    iget-object v1, v0, Lh6/a;->b:Ljava/util/List;

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v6, "null"

    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/16 v6, 0x8

    if-eqz v1, :cond_1

    .line 66
    iget-object v1, v3, Lh6/a$c;->A:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 67
    :cond_1
    iget-object v1, v3, Lh6/a$c;->a:Landroid/widget/TextView;

    iget-object v7, v0, Lh6/a;->b:Ljava/util/List;

    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    :goto_1
    iget-object v1, v3, Lh6/a$c;->b:Landroid/widget/TextView;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v8, 0x0

    const-string v9, ""

    if-lez v7, :cond_2

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_2

    :cond_2
    move-object v7, v9

    :goto_2
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 69
    iget-object v1, v3, Lh6/a$c;->c:Landroid/widget/TextView;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v10, 0x1

    if-le v7, v10, :cond_3

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_3

    :cond_3
    move-object v7, v9

    :goto_3
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    iget-object v1, v3, Lh6/a$c;->d:Landroid/widget/TextView;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v11, 0x2

    if-le v7, v11, :cond_4

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v12}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_4

    :cond_4
    move-object v7, v9

    :goto_4
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    iget-object v1, v3, Lh6/a$c;->e:Landroid/widget/TextView;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v12, 0x3

    if-le v7, v12, :cond_5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_5

    :cond_5
    move-object v7, v9

    :goto_5
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    iget-object v1, v3, Lh6/a$c;->f:Landroid/widget/TextView;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v13, 0x4

    if-le v7, v13, :cond_6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_6

    :cond_6
    move-object v7, v9

    :goto_6
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    iget-object v1, v3, Lh6/a$c;->g:Landroid/widget/TextView;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    const/4 v14, 0x5

    if-le v7, v14, :cond_7

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v5, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    :cond_7
    invoke-virtual {v1, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v1

    if-le v1, v11, :cond_8

    .line 75
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, Lh6/a$c;->n:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v7}, Lh6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 76
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, Lh6/a$c;->o:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v7}, Lh6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 77
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, Lh6/a$c;->p:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v7}, Lh6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 78
    :cond_8
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v1

    if-le v1, v14, :cond_9

    .line 79
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, Lh6/a$c;->q:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v7}, Lh6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 80
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, Lh6/a$c;->r:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v7}, Lh6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 81
    invoke-interface {v5, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, Lh6/a$c;->s:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, v7}, Lh6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 82
    iget-object v1, v3, Lh6/a$c;->w:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 83
    iget-object v1, v3, Lh6/a$c;->x:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 84
    iget-object v1, v3, Lh6/a$c;->y:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v8}, Landroid/view/View;->setVisibility(I)V

    goto :goto_7

    .line 85
    :cond_9
    iget-object v1, v3, Lh6/a$c;->w:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 86
    iget-object v1, v3, Lh6/a$c;->x:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 87
    iget-object v1, v3, Lh6/a$c;->y:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 88
    :goto_7
    iget-object v1, v3, Lh6/a$c;->h:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 89
    iget-object v1, v3, Lh6/a$c;->i:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 90
    iget-object v1, v3, Lh6/a$c;->j:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 91
    iget-object v1, v3, Lh6/a$c;->k:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 92
    iget-object v1, v3, Lh6/a$c;->l:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 93
    iget-object v1, v3, Lh6/a$c;->m:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 94
    invoke-virtual {v0, v3, v5, v4}, Lh6/a;->d(Lh6/a$c;Ljava/util/List;I)V

    :cond_a
    return-object v2
.end method
