.class public final Lcom/apple/android/music/utils/c1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/utils/d1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/d1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/utils/d1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/c1;->a:Lcom/apple/android/music/utils/d1;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    move-result-object v2

    .line 1
    const-string v3, "intent_destination_id"

    const/4 v4, 0x0

    if-eqz v2, :cond_4

    .line 2
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getFinanceAppBaseUrl()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 4
    new-instance v2, Lcom/apple/android/music/utils/d1;

    invoke-direct {v2}, Lcom/apple/android/music/utils/d1;-><init>()V

    .line 5
    iget-object v2, v2, Lcom/apple/android/music/utils/d1;->a:Landroid/content/UriMatcher;

    invoke-virtual {v2, v1}, Landroid/content/UriMatcher;->match(Landroid/net/Uri;)I

    move-result v2

    .line 6
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    const/16 v5, 0x15

    if-eq v2, v5, :cond_1

    const/16 v5, 0x48

    if-eq v2, v5, :cond_0

    move-object v2, v4

    goto :goto_0

    .line 7
    :cond_0
    const-string v2, "subscriptionoffers"

    goto :goto_0

    :cond_1
    const-string v2, "subscribe"

    .line 8
    :goto_0
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 9
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 10
    invoke-static {v2}, Lcom/apple/android/music/utils/J0;->b(Ljava/lang/String;)I

    move-result v0

    .line 11
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    const v1, 0x7f0a02f3

    if-eq v0, v1, :cond_2

    .line 13
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 14
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 15
    const-string v0, "pageType"

    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    new-instance v0, LM9/s$a;

    invoke-direct {v0, v1}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    return-object v0

    :cond_2
    return-object v4

    .line 17
    :cond_3
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lcom/apple/android/music/utils/J0;->f(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    const v1, 0x7f0a0a5b

    .line 18
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    new-instance v1, LM9/s$a;

    invoke-direct {v1, v0}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    return-object v1

    .line 20
    :cond_4
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 21
    sget-object v5, Lcom/apple/android/music/utils/c1;->a:Lcom/apple/android/music/utils/d1;

    invoke-virtual {v5, v1, v2}, Lcom/apple/android/music/utils/d1;->b(Landroid/net/Uri;Landroid/os/Bundle;)V

    const/4 v1, -0x1

    .line 22
    const-string v5, "page_code"

    invoke-virtual {v2, v5, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    .line 23
    new-instance v6, Landroid/content/Intent;

    const-class v7, Lcom/apple/android/music/common/MainContentActivity;

    invoke-direct {v6, v0, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v8, 0x7f0a0b02

    .line 24
    invoke-virtual {v6, v3, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/high16 v9, 0x20000

    .line 25
    invoke-virtual {v6, v9}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 26
    const-string v12, "key_profile_id"

    const-string v13, "KEY_SOCIAL_PROFILE_MODULE_TYPE"

    const-string v14, "seeAll"

    const-string v15, "moduleType"

    const-string v4, "actionType"

    const-string v9, "intent_key_parse_response_for_link"

    const-string v8, "intent_key_play_content_url"

    const-string v11, "item_id"

    const-string v10, "url"

    move-object/from16 v17, v5

    const-string v5, "intent_start_navigation_tab"

    move-object/from16 v18, v6

    const-string v6, "content_uri"

    const/16 v0, 0xf

    if-eq v1, v0, :cond_16

    const/16 v0, 0x21

    if-eq v1, v0, :cond_15

    const/16 v0, 0x2e

    move-object/from16 v16, v7

    const/16 v7, 0x30

    if-eq v1, v0, :cond_11

    if-eq v1, v7, :cond_11

    const/16 v0, 0x3c

    if-eq v1, v0, :cond_10

    const/16 v0, 0x3e

    if-eq v1, v0, :cond_f

    const/16 v0, 0x13

    if-eq v1, v0, :cond_e

    const/16 v0, 0x14

    if-eq v1, v0, :cond_d

    const/16 v0, 0x25

    if-eq v1, v0, :cond_c

    const/16 v0, 0x26

    if-eq v1, v0, :cond_b

    const/16 v0, 0x33

    if-eq v1, v0, :cond_f

    const/16 v0, 0x34

    if-eq v1, v0, :cond_a

    const/16 v0, 0x40

    if-eq v1, v0, :cond_9

    const/16 v0, 0x41

    if-eq v1, v0, :cond_6

    const/16 v0, 0x45

    if-eq v1, v0, :cond_8

    const/16 v0, 0x46

    if-eq v1, v0, :cond_7

    packed-switch v1, :pswitch_data_0

    :cond_5
    move-object/from16 v20, v9

    goto/16 :goto_5

    :pswitch_0
    const v0, 0x7f0a0b04

    .line 27
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const v7, 0x7f0a0089

    .line 28
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 29
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    move-object v0, v2

    move-object/from16 v20, v9

    goto/16 :goto_6

    :pswitch_1
    const v0, 0x7f0a0b04

    .line 30
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const v0, 0x7f0a006c

    .line 31
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v10, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    :pswitch_2
    const v0, 0x7f0a0b04

    goto :goto_2

    .line 33
    :cond_7
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 34
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 35
    const-string v7, "p"

    invoke-virtual {v0, v7}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 36
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_5

    const v7, 0x7f0a0b02

    .line 37
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 38
    const-string v7, "intent_key_open_share_play_dialog_path"

    invoke-virtual {v2, v7, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    const-string v0, "intent_key_open_share_entry_url"

    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v0, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 40
    :cond_8
    const-string v0, "fragment_requestcode"

    const/16 v7, 0x3e9

    invoke-virtual {v2, v0, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto :goto_1

    .line 41
    :goto_2
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const v7, 0x7f0a007e

    .line 42
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 43
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_9
    const v0, 0x7f0a0b04

    .line 44
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const v7, 0x7f0a02cc

    .line 45
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 46
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_a
    const v0, 0x7f0a0b04

    const v7, 0x7f0a09c2

    .line 47
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_1

    :cond_b
    const v0, 0x7f0a0b04

    .line 48
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_1

    :cond_c
    const v0, 0x7f0a0b04

    .line 49
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const v0, 0x7f0a009b

    .line 50
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 51
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v10, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_d
    const v0, 0x7f0a0b05

    .line 52
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/4 v7, 0x1

    .line 53
    invoke-virtual {v2, v9, v7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const v7, 0x7f0a006c

    .line 54
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_e
    const v0, 0x7f0a0b05

    .line 56
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_1

    :cond_f
    const v0, 0x7f0a0056

    .line 57
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_1

    :cond_10
    move-object/from16 v20, v9

    const/4 v0, 0x0

    goto/16 :goto_6

    :cond_11
    const v0, 0x7f0a0b02

    .line 58
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const v0, 0x7f0a0096

    .line 59
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 60
    invoke-static {}, Lja/T0;->b()Z

    move-result v0

    if-nez v0, :cond_13

    invoke-static {}, LXa/c;->e()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 61
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 62
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v20, v9

    .line 63
    invoke-virtual {v2, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 64
    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_12

    .line 65
    invoke-virtual {v2, v13, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 67
    :cond_12
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const v7, 0x7f0a0096

    .line 68
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    :goto_3
    invoke-virtual {v2, v12, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v0, 0x30

    goto :goto_4

    :cond_13
    move-object/from16 v20, v9

    move v0, v7

    :goto_4
    if-ne v1, v0, :cond_14

    const v0, 0x7f0a0a11

    .line 70
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_14
    :goto_5
    move-object v0, v2

    goto :goto_6

    :cond_15
    move-object/from16 v16, v7

    move-object/from16 v20, v9

    const v0, 0x7f0a0b05

    .line 71
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v8, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_16
    move-object/from16 v16, v7

    move-object/from16 v20, v9

    const v0, 0x7f0a0b02

    .line 73
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto :goto_5

    :goto_6
    if-eqz v0, :cond_19

    const/16 v7, 0x44

    if-eq v1, v7, :cond_19

    .line 74
    new-instance v1, LM9/s$a;

    if-eqz p2, :cond_17

    const/4 v4, 0x0

    goto :goto_7

    :cond_17
    move-object/from16 v4, v18

    .line 75
    :goto_7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 76
    iput-object v4, v1, LM9/s$a;->b:Landroid/content/Intent;

    .line 77
    iput-object v0, v1, LM9/s$a;->a:Landroid/os/Bundle;

    if-eqz v4, :cond_18

    .line 78
    invoke-virtual {v4, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    :cond_18
    return-object v1

    .line 79
    :cond_19
    const-class v0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    const-string v7, "highlightItemId"

    const-string v9, "cloudUId"

    move-object/from16 p2, v0

    const-string v0, "launchMode"

    move-object/from16 v19, v12

    const-string v12, "dialog_destination_id"

    move-object/from16 v21, v13

    const-string v13, "adamId"

    move-object/from16 v22, v14

    const-string v14, "intent_key_content_type"

    packed-switch v1, :pswitch_data_1

    :cond_1a
    :pswitch_3
    move-object/from16 v7, v18

    goto/16 :goto_9

    :pswitch_4
    const v0, 0x7f0a0a1d

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 80
    invoke-static {v4, v15, v12, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    .line 81
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v1, 0x2000000

    .line 82
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_1b
    :goto_8
    move-object v6, v0

    goto/16 :goto_11

    :pswitch_5
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 83
    invoke-static {}, Lj8/w;->c()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 84
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, v4, v15}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 85
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v13, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const v7, 0x7f0a0b02

    .line 86
    invoke-virtual {v0, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const v1, 0x7f0a0107

    .line 87
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 88
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_8

    :pswitch_6
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 89
    invoke-static {}, Lj8/w;->c()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 90
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, v4, v15}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 91
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1c

    .line 92
    invoke-virtual {v0, v13, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const v7, 0x7f0a0b02

    .line 93
    invoke-virtual {v0, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const v1, 0x7f0a0299

    .line 94
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 95
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_8

    :cond_1c
    const v7, 0x7f0a0b02

    .line 96
    invoke-virtual {v0, v5, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const v1, 0x7f0a029a

    .line 97
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 98
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_8

    :pswitch_7
    const v7, 0x7f0a0b02

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 99
    invoke-static {v4, v15, v5, v7}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0940

    .line 100
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 101
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_8
    const v0, 0x7f0a0b03

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 102
    invoke-static {v4, v15, v5, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    .line 103
    const-string v0, "intent_key_start_mli"

    const/4 v7, 0x1

    invoke-virtual {v6, v0, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_9
    move-object/from16 v4, p0

    .line 104
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    new-instance v0, Lcom/apple/android/music/utils/J0;

    invoke-direct {v0}, Lcom/apple/android/music/utils/J0;-><init>()V

    move-object v0, v4

    check-cast v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    .line 106
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/utils/J0;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    move-result-object v6

    goto/16 :goto_11

    :pswitch_a
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 107
    invoke-static {}, Lja/a1;->h()Lcom/apple/android/music/model/subscription/MusicReason;

    move-result-object v0

    .line 108
    invoke-static {}, Lja/a1;->e()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    move-result-object v1

    .line 109
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    const-string v0, "intent_close_offers_if_subscribed"

    if-nez v1, :cond_1e

    move-object/from16 v7, v18

    .line 111
    invoke-virtual {v7, v4, v15}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    const v1, 0x7f0a0b02

    .line 112
    invoke-virtual {v7, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 v2, 0x1

    .line 113
    invoke-virtual {v7, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/high16 v0, 0x20000

    .line 114
    invoke-virtual {v7, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    :cond_1d
    :goto_9
    move-object v6, v7

    goto/16 :goto_11

    :cond_1e
    move-object/from16 v7, v18

    const/4 v2, 0x1

    .line 115
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->toString()Ljava/lang/String;

    .line 116
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->getHasFamily()Z

    move-result v5

    if-nez v5, :cond_1f

    .line 117
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 118
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const v0, 0x7f0a03d1

    .line 119
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 120
    new-instance v0, LM9/s$a;

    invoke-direct {v0, v1}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    invoke-static {v4, v0}, LM9/s;->a(Landroid/content/Context;LM9/s$a;)Z

    goto :goto_9

    .line 121
    :cond_1f
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->getHasFamilyGreaterThanOneMember()Z

    move-result v1

    if-eqz v1, :cond_20

    .line 122
    invoke-virtual {v7, v4, v15}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    const v1, 0x7f0a0b02

    .line 123
    invoke-virtual {v7, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 v2, 0x1

    .line 124
    invoke-virtual {v7, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/high16 v0, 0x20000

    .line 125
    invoke-virtual {v7, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    goto :goto_9

    :cond_20
    const/4 v2, 0x1

    .line 126
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 127
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const v0, 0x7f0a03cc

    .line 128
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 129
    new-instance v0, LM9/s$a;

    invoke-direct {v0, v1}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    invoke-static {v4, v0}, LM9/s;->a(Landroid/content/Context;LM9/s$a;)Z

    goto :goto_9

    :pswitch_b
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    move-object/from16 v7, v18

    .line 130
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1d

    .line 131
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 132
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_21

    .line 133
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_21

    :goto_a
    const v1, 0x7f0a0b04

    goto :goto_b

    :cond_21
    const/4 v0, 0x0

    goto :goto_a

    .line 134
    :goto_b
    invoke-static {v4, v15, v5, v1}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    const v1, 0x7f0a006d

    .line 135
    invoke-virtual {v6, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 136
    invoke-virtual {v6, v11, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_c
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    move-object/from16 v7, v18

    .line 137
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1d

    .line 138
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    .line 139
    invoke-virtual {v1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_22

    .line 140
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_22

    goto :goto_c

    :cond_22
    const/4 v1, 0x0

    .line 141
    :goto_c
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v4, v15}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v2, 0x20000000

    .line 142
    invoke-virtual {v6, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const v2, 0x7f0a0b03

    .line 143
    invoke-virtual {v6, v5, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    if-eqz v1, :cond_28

    const v2, 0x7f0a0059

    .line 144
    invoke-virtual {v6, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 v2, 0x1

    .line 145
    invoke-virtual {v6, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 146
    invoke-virtual {v6, v9, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_d
    const v0, 0x7f0a0b04

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 147
    invoke-static {v4, v15, v5, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a02cc

    .line 148
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 149
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v13, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 150
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/16 v1, 0xc

    .line 151
    invoke-virtual {v0, v14, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_e
    const v0, 0x7f0a0b04

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 152
    invoke-static {v4, v15, v5, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    const v0, 0x7f0a0098

    .line 153
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 154
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v7, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_f
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 155
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v4, v15}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v0, 0x7f0a0b06

    .line 156
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/high16 v0, 0x20000

    .line 157
    invoke-virtual {v6, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_10
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    move-object/from16 v7, v18

    .line 158
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1d

    .line 159
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    .line 160
    invoke-virtual {v1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_23

    .line 161
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_23

    :goto_d
    const v2, 0x7f0a0b03

    goto :goto_e

    :cond_23
    const/4 v1, 0x0

    goto :goto_d

    .line 162
    :goto_e
    invoke-static {v4, v15, v5, v2}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    if-eqz v1, :cond_28

    const v2, 0x7f0a0085

    .line 163
    invoke-virtual {v6, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 164
    invoke-virtual {v6, v9, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/4 v2, 0x1

    .line 165
    invoke-virtual {v6, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_11
    const v0, 0x7f0a0b05

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 166
    invoke-static {v4, v15, v3, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    move-object/from16 v3, v17

    .line 167
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 168
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v8, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    const-string v1, "intent_key_is_url_from_user_tap"

    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_12
    const v0, 0x7f0a0b04

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 170
    invoke-static {v4, v15, v5, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a02cc

    .line 171
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 172
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/16 v1, 0x2d

    .line 173
    invoke-virtual {v0, v14, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_13
    const v7, 0x7f0a0b02

    move-object/from16 v4, p0

    move-object/from16 v15, v16

    .line 174
    invoke-static {v4, v15, v5, v7}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0085

    .line 175
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 176
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_14
    move-object/from16 v4, p0

    move-object/from16 v7, v18

    .line 177
    instance-of v0, v4, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    if-eqz v0, :cond_1d

    .line 178
    new-instance v0, Lcom/apple/android/music/utils/J0;

    invoke-direct {v0}, Lcom/apple/android/music/utils/J0;-><init>()V

    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    .line 179
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/utils/J0;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    move-result-object v6

    goto/16 :goto_11

    :pswitch_15
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    move-object/from16 v7, v18

    .line 180
    invoke-static {}, Lja/T0;->b()Z

    move-result v0

    if-nez v0, :cond_1d

    invoke-static {}, LXa/c;->e()Z

    move-result v0

    if-eqz v0, :cond_1d

    const v0, 0x7f0a0b02

    .line 181
    invoke-static {v4, v15, v5, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a0096

    .line 182
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 183
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_16
    move-object/from16 v4, p0

    move-object/from16 v15, v16

    move-object/from16 v7, v18

    .line 184
    invoke-static {}, Lja/T0;->b()Z

    move-result v0

    if-nez v0, :cond_1d

    sget-object v0, LQb/a;->a:LQb/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->h()Z

    move-result v0

    if-eqz v0, :cond_1d

    invoke-static {}, Lja/a1;->f()Z

    move-result v0

    if-nez v0, :cond_1d

    const v0, 0x7f0a0b02

    .line 185
    invoke-static {v4, v15, v5, v0}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    const v0, 0x7f0a0a11

    .line 186
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_17
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    move-object/from16 v7, v18

    .line 187
    invoke-static {}, Lja/T0;->b()Z

    move-result v8

    if-nez v8, :cond_1d

    invoke-static {}, LXa/c;->e()Z

    move-result v8

    if-eqz v8, :cond_1d

    .line 188
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 189
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 190
    invoke-virtual {v2, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    move-object/from16 v9, v22

    .line 191
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    const v4, 0x7f0a0b02

    .line 192
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0097

    .line 193
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-object/from16 v1, v21

    .line 194
    invoke-virtual {v0, v1, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 195
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :goto_f
    move-object v6, v0

    move-object/from16 v0, v19

    goto :goto_10

    :cond_24
    const v4, 0x7f0a0b02

    .line 196
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0096

    .line 197
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 198
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_f

    .line 199
    :goto_10
    invoke-virtual {v6, v0, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_18
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 200
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a09e4

    .line 201
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 202
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_19
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    const v4, 0x7f0a0b04

    .line 203
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 204
    invoke-virtual {v6, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/high16 v0, 0x20000

    .line 205
    invoke-virtual {v6, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_1a
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 206
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    const v0, 0x7f0a009b

    .line 207
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_1b
    move-object/from16 v3, v17

    move-object/from16 v7, v18

    const/16 v0, 0x24

    .line 208
    invoke-virtual {v7, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 209
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v10, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_9

    :pswitch_1c
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 210
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a02cc

    .line 211
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 212
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/16 v1, 0xa

    .line 213
    invoke-virtual {v0, v14, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_1d
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 214
    new-instance v4, Landroid/content/Intent;

    invoke-direct {v4, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v0, 0x20000

    .line 215
    invoke-virtual {v4, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const v0, 0x7f0a0b05

    .line 216
    invoke-virtual {v4, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 217
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v10, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 218
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v8, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-object v6, v4

    goto/16 :goto_11

    :pswitch_1e
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 219
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0b47

    .line 220
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 221
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_1f
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    move-object/from16 v7, v18

    .line 222
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    move-result v4

    .line 223
    invoke-static {}, Lcom/apple/android/music/utils/i;->u()Z

    move-result v5

    .line 224
    invoke-static {}, LD1/v;->e()Llb/b;

    move-result-object v8

    invoke-virtual {v8}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    move-result-object v8

    invoke-interface {v8}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 225
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v4, :cond_1d

    if-nez v5, :cond_25

    goto/16 :goto_9

    .line 226
    :cond_25
    invoke-static {}, LA/b;->g()Z

    move-result v4

    if-eqz v4, :cond_1d

    .line 227
    invoke-static {v8}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 228
    const-string v5, "code"

    invoke-virtual {v4, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 229
    const-string v8, "returnPath"

    invoke-virtual {v4, v8}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v7, :cond_26

    if-eqz v4, :cond_26

    .line 230
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 231
    invoke-virtual {v4, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 232
    :cond_26
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v0, 0x7f0a0b02

    .line 234
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    if-eqz v7, :cond_27

    .line 235
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_27

    .line 236
    const-string v0, "intent_fragment_redeem_code"

    invoke-virtual {v2, v0, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_27
    const v0, 0x7f0a00c9

    .line 237
    invoke-virtual {v2, v12, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    goto/16 :goto_11

    :pswitch_20
    move-object/from16 v0, p0

    .line 238
    new-instance v6, Landroid/content/Intent;

    move-object/from16 v1, p2

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto/16 :goto_11

    :pswitch_21
    const v4, 0x7f0a0b05

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 239
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a0089

    .line 240
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 241
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_22
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 242
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a006c

    .line 243
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 244
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 245
    const-string v1, "intent_key_view_grouping_id"

    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_23
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 246
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a007e

    .line 247
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 248
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_24
    const v4, 0x7f0a0b02

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 249
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    .line 250
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_25
    move-object/from16 v7, v18

    const v4, 0x7f0a0b02

    .line 251
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v10, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const v0, 0x7f0a03cd

    .line 252
    invoke-virtual {v7, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 253
    invoke-virtual {v7, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_9

    :pswitch_26
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 254
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v7, 0x7f0a02cc

    .line 255
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 256
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/16 v1, 0xb

    .line 257
    invoke-virtual {v0, v14, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_27
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    .line 258
    const-class v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;

    .line 259
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    .line 260
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_28
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v7, v18

    .line 261
    sget-object v2, LQb/a;->a:LQb/a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->h()Z

    move-result v2

    if-eqz v2, :cond_1d

    .line 262
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto/16 :goto_11

    :pswitch_29
    const v4, 0x7f0a0b05

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 263
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    move-object/from16 v0, v20

    const/4 v2, 0x1

    .line 264
    invoke-virtual {v6, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const v7, 0x7f0a006c

    .line 265
    invoke-virtual {v6, v3, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_2a
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    const v4, 0x7f0a0b05

    .line 266
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v2, 0x20000

    .line 267
    invoke-virtual {v6, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 268
    invoke-virtual {v6, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_2b
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    const/high16 v2, 0x20000

    .line 269
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v0, 0x7f0a0b03

    .line 270
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 271
    invoke-virtual {v6, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_2c
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    const/high16 v2, 0x20000

    .line 272
    new-instance v6, Landroid/content/Intent;

    invoke-direct {v6, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v0, 0x7f0a0b02

    .line 273
    invoke-virtual {v6, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 274
    invoke-virtual {v6, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    goto/16 :goto_11

    :pswitch_2d
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 275
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0085

    .line 276
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 277
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_2e
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 278
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0108

    .line 279
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 280
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/4 v1, 0x6

    .line 281
    invoke-virtual {v0, v14, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto/16 :goto_8

    :pswitch_2f
    const v4, 0x7f0a0b04

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    .line 282
    invoke-static {v0, v1, v5, v4}, LG8/m;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v0

    const v1, 0x7f0a0059

    .line 283
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 284
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v10, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 285
    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v7, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 286
    const-string v1, "page_type"

    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "*/lyrics/*"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    .line 287
    const-string v1, "metrics_content_uri"

    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "metrics_page_url"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 288
    const-string v1, "com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI"

    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_8

    .line 289
    :cond_28
    :goto_11
    new-instance v0, LM9/s$a;

    .line 290
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 291
    iput-object v6, v0, LM9/s$a;->b:Landroid/content/Intent;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1a
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xc
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_3
        :pswitch_3
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_3
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_3
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_3
        :pswitch_19
        :pswitch_3
        :pswitch_3
        :pswitch_18
        :pswitch_18
        :pswitch_18
        :pswitch_17
        :pswitch_3
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_11
        :pswitch_10
        :pswitch_14
        :pswitch_f
        :pswitch_3
        :pswitch_e
        :pswitch_d
        :pswitch_3
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_3
        :pswitch_8
        :pswitch_3
        :pswitch_7
        :pswitch_6
        :pswitch_3
        :pswitch_5
        :pswitch_4
    .end packed-switch
.end method
