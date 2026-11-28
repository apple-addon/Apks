.class public final synthetic Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/storeapi/model/responses/icloud/ChildAccount.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->INSTANCE:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.storeapi.model.responses.icloud.ChildAccount"

    .line 11
    .line 12
    const/16 v3, 0x11

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "appleId"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "password"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "firstName"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "lastName"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "birthday"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "securityQuestionSelector1"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "securityAnswerField1"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "securityQuestionSelector2"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "securityAnswerField2"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "securityQuestionSelector3"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "securityAnswerField3"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "tosVersion"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "iTunesTosVersion"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "parentalConsentTermsVersion"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "securityToken"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    const-string v0, "isShareMyLocationEnabledDefault"

    .line 94
    .line 95
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const-string v0, "askToBuy"

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    sput-object v1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->descriptor:Ldk/e;

    .line 104
    .line 105
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 40
    .line 41
    .line 42
    move-result-object v10

    .line 43
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    sget-object v13, Lfk/S;->a:Lfk/S;

    .line 52
    .line 53
    invoke-static {v13}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v14

    .line 57
    invoke-static {v13}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/16 v15, 0x11

    .line 66
    .line 67
    new-array v15, v15, [Lbk/c;

    .line 68
    .line 69
    const/16 v16, 0x0

    .line 70
    .line 71
    aput-object v1, v15, v16

    .line 72
    .line 73
    const/4 v1, 0x1

    .line 74
    aput-object v2, v15, v1

    .line 75
    .line 76
    const/4 v1, 0x2

    .line 77
    aput-object v3, v15, v1

    .line 78
    .line 79
    const/4 v1, 0x3

    .line 80
    aput-object v4, v15, v1

    .line 81
    .line 82
    const/4 v1, 0x4

    .line 83
    aput-object v5, v15, v1

    .line 84
    .line 85
    const/4 v1, 0x5

    .line 86
    aput-object v6, v15, v1

    .line 87
    .line 88
    const/4 v1, 0x6

    .line 89
    aput-object v7, v15, v1

    .line 90
    .line 91
    const/4 v1, 0x7

    .line 92
    aput-object v8, v15, v1

    .line 93
    .line 94
    const/16 v1, 0x8

    .line 95
    .line 96
    aput-object v9, v15, v1

    .line 97
    .line 98
    const/16 v1, 0x9

    .line 99
    .line 100
    aput-object v10, v15, v1

    .line 101
    .line 102
    const/16 v1, 0xa

    .line 103
    .line 104
    aput-object v11, v15, v1

    .line 105
    .line 106
    const/16 v1, 0xb

    .line 107
    .line 108
    aput-object v12, v15, v1

    .line 109
    .line 110
    const/16 v1, 0xc

    .line 111
    .line 112
    aput-object v14, v15, v1

    .line 113
    .line 114
    const/16 v1, 0xd

    .line 115
    .line 116
    aput-object v13, v15, v1

    .line 117
    .line 118
    const/16 v1, 0xe

    .line 119
    .line 120
    aput-object v0, v15, v1

    .line 121
    .line 122
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 123
    .line 124
    const/16 v1, 0xf

    .line 125
    .line 126
    aput-object v0, v15, v1

    .line 127
    .line 128
    const/16 v1, 0x10

    .line 129
    .line 130
    aput-object v0, v15, v1

    .line 131
    .line 132
    return-object v15
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;
    .locals 25

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    const/4 v4, 0x0

    move-object v2, v4

    move-object v3, v2

    move-object v5, v3

    move-object v6, v5

    move-object v7, v6

    move-object v9, v7

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v16, v15

    move-object/from16 v18, v16

    const/4 v8, 0x0

    const/16 v17, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x0

    :goto_0
    if-eqz v17, :cond_0

    move-object/from16 v19, v9

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v9

    packed-switch v9, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v9}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v9, 0x10

    invoke-interface {v0, v1, v9}, Lek/a;->K(Ldk/e;I)Z

    move-result v23

    const/high16 v9, 0x10000

    :goto_1
    or-int/2addr v8, v9

    move-object/from16 v9, v19

    goto :goto_0

    :pswitch_1
    const/16 v9, 0xf

    invoke-interface {v0, v1, v9}, Lek/a;->K(Ldk/e;I)Z

    move-result v22

    const v9, 0x8000

    goto :goto_1

    :pswitch_2
    sget-object v9, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v20, v10

    const/16 v10, 0xe

    invoke-interface {v0, v1, v10, v9, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    or-int/lit16 v8, v8, 0x4000

    :goto_2
    move-object/from16 v9, v19

    move-object/from16 v10, v20

    goto :goto_0

    :pswitch_3
    move-object/from16 v20, v10

    sget-object v9, Lfk/S;->a:Lfk/S;

    const/16 v10, 0xd

    invoke-interface {v0, v1, v10, v9, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    or-int/lit16 v8, v8, 0x2000

    goto :goto_2

    :pswitch_4
    move-object/from16 v20, v10

    sget-object v9, Lfk/S;->a:Lfk/S;

    const/16 v10, 0xc

    invoke-interface {v0, v1, v10, v9, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    or-int/lit16 v8, v8, 0x1000

    goto :goto_2

    :pswitch_5
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/16 v10, 0xb

    invoke-interface {v0, v1, v10, v9, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    or-int/lit16 v8, v8, 0x800

    goto :goto_2

    :pswitch_6
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/16 v10, 0xa

    invoke-interface {v0, v1, v10, v9, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    or-int/lit16 v8, v8, 0x400

    goto :goto_2

    :pswitch_7
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/16 v10, 0x9

    invoke-interface {v0, v1, v10, v9, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    or-int/lit16 v8, v8, 0x200

    goto :goto_2

    :pswitch_8
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/16 v10, 0x8

    invoke-interface {v0, v1, v10, v9, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v15, v9

    check-cast v15, Ljava/lang/String;

    or-int/lit16 v8, v8, 0x100

    goto :goto_2

    :pswitch_9
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x7

    invoke-interface {v0, v1, v10, v9, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, Ljava/lang/String;

    or-int/lit16 v8, v8, 0x80

    goto :goto_2

    :pswitch_a
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x6

    invoke-interface {v0, v1, v10, v9, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v13, v9

    check-cast v13, Ljava/lang/String;

    or-int/lit8 v8, v8, 0x40

    goto :goto_2

    :pswitch_b
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x5

    invoke-interface {v0, v1, v10, v9, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v12, v9

    check-cast v12, Ljava/lang/String;

    or-int/lit8 v8, v8, 0x20

    goto/16 :goto_2

    :pswitch_c
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x4

    invoke-interface {v0, v1, v10, v9, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v11, v9

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v8, v8, 0x10

    goto/16 :goto_2

    :pswitch_d
    move-object/from16 v20, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x3

    move-object/from16 v21, v2

    move-object/from16 v2, v20

    invoke-interface {v0, v1, v10, v9, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v8, v8, 0x8

    move-object/from16 v9, v19

    :goto_3
    move-object/from16 v2, v21

    goto/16 :goto_0

    :pswitch_e
    move-object/from16 v21, v2

    move-object v2, v10

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x2

    move-object/from16 v20, v2

    move-object/from16 v2, v19

    invoke-interface {v0, v1, v10, v9, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    or-int/lit8 v8, v8, 0x4

    :goto_4
    move-object/from16 v10, v20

    goto :goto_3

    :pswitch_f
    move-object/from16 v21, v2

    move-object/from16 v20, v10

    move-object/from16 v2, v19

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v10, v18

    move-object/from16 v18, v6

    move v6, v8

    move-object v8, v10

    const/4 v10, 0x1

    invoke-interface {v0, v1, v10, v9, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x2

    move-object v9, v8

    move v8, v6

    move-object/from16 v6, v18

    move-object/from16 v18, v9

    move-object v9, v2

    goto :goto_4

    :pswitch_10
    move-object/from16 v20, v18

    move-object/from16 v18, v6

    move v6, v8

    move-object/from16 v8, v20

    move-object/from16 v21, v2

    move-object/from16 v20, v10

    move-object/from16 v2, v19

    const/4 v10, 0x1

    sget-object v9, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v10, v21

    move-object/from16 v21, v7

    move-object/from16 v7, v16

    move-object/from16 v16, v20

    move-object/from16 v20, v10

    const/4 v10, 0x0

    invoke-interface {v0, v1, v10, v9, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x1

    move-object v9, v8

    move v8, v6

    move-object/from16 v6, v18

    move-object/from16 v18, v9

    move-object v9, v2

    :goto_5
    move-object/from16 v10, v16

    move-object/from16 v2, v20

    move-object/from16 v16, v7

    move-object/from16 v7, v21

    goto/16 :goto_0

    :pswitch_11
    move-object/from16 v20, v18

    move-object/from16 v18, v6

    move v6, v8

    move-object/from16 v8, v20

    move-object/from16 v20, v2

    move-object/from16 v21, v7

    move-object/from16 v7, v16

    move-object/from16 v2, v19

    move-object/from16 v16, v10

    const/4 v10, 0x0

    move-object v9, v8

    move v8, v6

    move-object/from16 v6, v18

    move-object/from16 v18, v9

    move-object v9, v2

    move/from16 v17, v10

    goto :goto_5

    :cond_0
    move-object/from16 v20, v18

    move-object/from16 v18, v6

    move v6, v8

    move-object/from16 v8, v20

    move-object/from16 v20, v2

    move-object/from16 v21, v7

    move-object v2, v9

    move-object/from16 v7, v16

    move-object/from16 v16, v10

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v5

    new-instance v5, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    const/16 v24, 0x0

    move-object/from16 v19, v3

    move-object/from16 v16, v4

    invoke-direct/range {v5 .. v24}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZLfk/k0;)V

    return-object v5

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->write$Self$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;->serialize(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V

    return-void
.end method

.method public bridge synthetic typeParametersSerializers()[Lbk/c;
    .locals 0

    .line 1
    sget-object p0, Lfk/c0;->a:[Lbk/c;

    .line 2
    .line 3
    return-object p0
.end method
