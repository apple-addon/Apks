.class final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->fetchEmoji(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $hasTableBeenCleared:Lkotlin/jvm/internal/B;

.field final synthetic $insertedGroups:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/B;Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/B;",
            "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$hasTableBeenCleared:Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$insertedGroups:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final emit(Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    instance-of v2, v1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;

    iget v3, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;

    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->result:Ljava/lang/Object;

    .line 1
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    const/4 v5, 0x1

    packed-switch v4, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto/16 :goto_e

    :pswitch_1
    iget-wide v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->J$0:J

    iget v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$1:I

    iget v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$0:I

    iget-object v8, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$3:Ljava/lang/Object;

    check-cast v8, Ljava/util/Iterator;

    iget-object v9, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$2:Ljava/lang/Object;

    check-cast v9, Ljava/util/Iterator;

    iget-object v10, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v10, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v11, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v11, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    move-wide/from16 v21, v6

    move-object v7, v9

    move-object v1, v10

    move-object v9, v11

    goto/16 :goto_b

    :pswitch_2
    iget v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$1:I

    iget v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$0:I

    iget-object v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$3:Ljava/lang/Object;

    check-cast v6, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    iget-object v7, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$2:Ljava/lang/Object;

    check-cast v7, Ljava/util/Iterator;

    iget-object v8, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v8, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v9, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_3
    iget v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$0:I

    iget-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v4, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto/16 :goto_8

    :pswitch_4
    iget-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto/16 :goto_6

    :pswitch_5
    iget-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto/16 :goto_3

    :pswitch_6
    iget-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_2

    :pswitch_7
    iget-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    check-cast v0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    iget-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    move-object/from16 v26, v4

    move-object v4, v0

    move-object/from16 v0, v26

    goto :goto_1

    :pswitch_8
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    iget-object v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$hasTableBeenCleared:Lkotlin/jvm/internal/B;

    iget-boolean v1, v1, Lkotlin/jvm/internal/B;->a:Z

    if-nez v1, :cond_4

    .line 4
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v4, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v4}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v1, v4}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;

    move-result-object v1

    iput-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    move-object/from16 v4, p1

    iput-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    iput v5, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v1, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;->deleteAll(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_1

    goto/16 :goto_d

    .line 5
    :cond_1
    :goto_1
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v6, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v6}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v1, v6}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;

    move-result-object v1

    iput-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    const/4 v6, 0x2

    iput v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v1, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->deleteAll(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_2

    goto/16 :goto_d

    :cond_2
    move-object/from16 v26, v4

    move-object v4, v0

    move-object/from16 v0, v26

    .line 6
    :goto_2
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v6, v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v6}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v1, v6}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    move-result-object v1

    iput-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    const/4 v6, 0x3

    iput v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v1, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->deleteAll(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_3

    goto/16 :goto_d

    .line 7
    :cond_3
    :goto_3
    iget-object v1, v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$hasTableBeenCleared:Lkotlin/jvm/internal/B;

    iput-boolean v5, v1, Lkotlin/jvm/internal/B;->a:Z

    move-object/from16 v26, v4

    move-object v4, v0

    move-object/from16 v0, v26

    goto :goto_4

    :cond_4
    move-object/from16 v4, p1

    .line 8
    :goto_4
    iget-object v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebGroupName()Ljava/lang/String;

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebSubGroupName()Ljava/lang/String;

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebEmojiList()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    iget-object v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$insertedGroups:Ljava/util/HashMap;

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebGroupName()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v1, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 10
    iget-object v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$insertedGroups:Ljava/util/HashMap;

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebGroupName()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_5

    .line 11
    new-instance v1, Ljava/lang/Integer;

    const/4 v6, 0x0

    invoke-direct {v1, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 12
    :cond_5
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    move-object v6, v0

    :goto_5
    move v0, v1

    goto :goto_7

    .line 13
    :cond_6
    new-instance v6, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebGroupName()Ljava/lang/String;

    move-result-object v8

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x4

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;-><init>(ILjava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 14
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v7, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v1, v7}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;

    move-result-object v1

    iput-object v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    const/4 v7, 0x4

    iput v7, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v1, v6, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;->insert(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_7

    goto/16 :goto_d

    :cond_7
    move-object/from16 v26, v4

    move-object v4, v0

    move-object/from16 v0, v26

    :goto_6
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    long-to-int v1, v6

    .line 15
    new-instance v6, Ljava/lang/Integer;

    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 16
    iget-object v7, v4, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->$insertedGroups:Ljava/util/HashMap;

    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebGroupName()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v7, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v6, v4

    move-object v4, v0

    goto :goto_5

    .line 17
    :goto_7
    new-instance v7, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    int-to-long v9, v0

    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebSubGroupName()Ljava/lang/String;

    move-result-object v11

    const/4 v8, 0x0

    const/4 v12, 0x0

    const/16 v13, 0x8

    const/4 v14, 0x0

    invoke-direct/range {v7 .. v14}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;-><init>(IJLjava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 18
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v8, v6, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v8}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v8

    invoke-virtual {v1, v8}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;

    move-result-object v1

    iput-object v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    iput v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$0:I

    const/4 v8, 0x5

    iput v8, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v1, v7, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->insert(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_8

    goto/16 :goto_d

    :cond_8
    :goto_8
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    long-to-int v1, v7

    .line 19
    invoke-virtual {v4}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->getEmojiWebEmojiList()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move-object v8, v4

    move-object v9, v6

    move v4, v0

    move v0, v1

    :cond_9
    :goto_9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    .line 20
    new-instance v10, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 21
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getCodePoint()Ljava/lang/String;

    move-result-object v13

    int-to-long v14, v4

    int-to-long v11, v0

    .line 22
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getStatus()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v18

    .line 23
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getName()Ljava/lang/String;

    move-result-object v19

    .line 24
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getEmojiVariations()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v20, v1, 0x1

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    move-wide/from16 v16, v11

    const-wide/16 v11, 0x0

    const/16 v24, 0x100

    const/16 v25, 0x0

    .line 25
    invoke-direct/range {v10 .. v25}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;-><init>(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;ILkotlin/jvm/internal/g;)V

    .line 26
    sget-object v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v11, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v11}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v11

    invoke-virtual {v1, v11}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    move-result-object v1

    iput-object v9, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v8, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    iput-object v7, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$2:Ljava/lang/Object;

    iput-object v6, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$3:Ljava/lang/Object;

    iput v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$0:I

    iput v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$1:I

    const/4 v11, 0x6

    iput v11, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v1, v10, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->insert(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_a

    goto/16 :goto_d

    :cond_a
    :goto_a
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    .line 27
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getEmojiVariations()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_9

    .line 28
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getEmojiVariations()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object/from16 v21, v8

    move-object v8, v1

    move-object/from16 v1, v21

    :cond_b
    move-wide/from16 v21, v10

    :goto_b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    .line 29
    new-instance v10, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 30
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getCodePoint()Ljava/lang/String;

    move-result-object v13

    int-to-long v14, v4

    int-to-long v11, v0

    .line 31
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getStatus()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v18

    .line 32
    invoke-virtual {v6}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->getName()Ljava/lang/String;

    move-result-object v19

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-wide/from16 v16, v11

    const-wide/16 v11, 0x0

    const/16 v24, 0x100

    const/16 v25, 0x0

    .line 33
    invoke-direct/range {v10 .. v25}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;-><init>(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;ILkotlin/jvm/internal/g;)V

    move-object v6, v10

    move-wide/from16 v10, v21

    .line 34
    sget-object v12, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    iget-object v13, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v13}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;

    move-result-object v13

    invoke-virtual {v12, v13}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    move-result-object v12

    invoke-virtual {v12}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    move-result-object v12

    iput-object v9, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    iput-object v7, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$2:Ljava/lang/Object;

    iput-object v8, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$3:Ljava/lang/Object;

    iput v4, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$0:I

    iput v0, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->I$1:I

    iput-wide v10, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->J$0:J

    const/4 v13, 0x7

    iput v13, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-interface {v12, v6, v2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->insert(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v3, :cond_b

    goto :goto_d

    :cond_c
    move-object v8, v1

    goto/16 :goto_9

    .line 35
    :cond_d
    iget-object v0, v9, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->this$0:Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    invoke-static {v0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;

    invoke-virtual {v8}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->isEOF()Z

    .line 36
    invoke-virtual {v8}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;->isEOF()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 37
    sget-object v0, Lja/c;->a:Lja/c;

    const/4 v1, 0x0

    iput-object v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$0:Ljava/lang/Object;

    iput-object v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$1:Ljava/lang/Object;

    iput-object v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$2:Ljava/lang/Object;

    iput-object v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->L$3:Ljava/lang/Object;

    const/16 v1, 0x8

    iput v1, v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2$emit$1;->label:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Lja/c;->f()Lja/E0;

    move-result-object v0

    .line 39
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 40
    sget-object v4, Lja/c;->R:LO2/e$a;

    invoke-virtual {v0, v4, v1, v2}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    .line 41
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne v0, v1, :cond_e

    goto :goto_c

    .line 42
    :cond_e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :goto_c
    if-ne v0, v3, :cond_f

    :goto_d
    return-object v3

    .line 43
    :cond_f
    :goto_e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object v0

    :cond_10
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 44
    check-cast p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;->emit(Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
