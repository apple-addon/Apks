.class public final synthetic Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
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
.field public static final INSTANCE:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->INSTANCE:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember"

    .line 11
    .line 12
    const/16 v3, 0xf

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "ageClassification"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "appleId"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "appleIdForPurchases"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "dsid"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "dsidForPurchases"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "familyId"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "firstName"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "lastName"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "originalInvitationEmail"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "hasParentalPrivileges"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "hasAskToBuyEnabled"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "hasShareMyLocationEnabled"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "hasSharePurchasesEnabled"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "age"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "shareMyLocationEnabledFamilyMembers"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    sput-object v1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->descriptor:Ldk/e;

    .line 94
    .line 95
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
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object v1, p0, v0

    .line 7
    .line 8
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/16 v9, 0xe

    .line 43
    .line 44
    aget-object p0, p0, v9

    .line 45
    .line 46
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const/16 v10, 0xf

    .line 51
    .line 52
    new-array v10, v10, [Lbk/c;

    .line 53
    .line 54
    aput-object v1, v10, v0

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    aput-object v3, v10, v0

    .line 58
    .line 59
    const/4 v0, 0x2

    .line 60
    aput-object v4, v10, v0

    .line 61
    .line 62
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 63
    .line 64
    const/4 v1, 0x3

    .line 65
    aput-object v0, v10, v1

    .line 66
    .line 67
    const/4 v0, 0x4

    .line 68
    aput-object v5, v10, v0

    .line 69
    .line 70
    const/4 v0, 0x5

    .line 71
    aput-object v6, v10, v0

    .line 72
    .line 73
    const/4 v0, 0x6

    .line 74
    aput-object v7, v10, v0

    .line 75
    .line 76
    const/4 v0, 0x7

    .line 77
    aput-object v8, v10, v0

    .line 78
    .line 79
    const/16 v0, 0x8

    .line 80
    .line 81
    aput-object v2, v10, v0

    .line 82
    .line 83
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 84
    .line 85
    const/16 v1, 0x9

    .line 86
    .line 87
    aput-object v0, v10, v1

    .line 88
    .line 89
    const/16 v1, 0xa

    .line 90
    .line 91
    aput-object v0, v10, v1

    .line 92
    .line 93
    const/16 v1, 0xb

    .line 94
    .line 95
    aput-object v0, v10, v1

    .line 96
    .line 97
    const/16 v1, 0xc

    .line 98
    .line 99
    aput-object v0, v10, v1

    .line 100
    .line 101
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 102
    .line 103
    const/16 v1, 0xd

    .line 104
    .line 105
    aput-object v0, v10, v1

    .line 106
    .line 107
    aput-object p0, v10, v9

    .line 108
    .line 109
    return-object v10
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;
    .locals 27

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    move-object v8, v5

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v15, v12

    move-wide v13, v6

    const/16 p0, 0x0

    const/4 v4, 0x0

    const/16 v16, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object v6, v15

    move-object v7, v6

    :goto_0
    if-eqz v16, :cond_0

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v3

    packed-switch v3, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v3}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v3, 0xe

    move-object/from16 v17, v2

    aget-object v2, v17, v3

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/util/List;

    or-int/lit16 v4, v4, 0x4000

    :goto_1
    move-object/from16 v2, v17

    goto :goto_0

    :pswitch_1
    move-object/from16 v17, v2

    const/16 v2, 0xd

    invoke-interface {v0, v1, v2}, Lek/a;->C(Ldk/e;I)I

    move-result v24

    or-int/lit16 v4, v4, 0x2000

    goto :goto_1

    :pswitch_2
    move-object/from16 v17, v2

    const/16 v2, 0xc

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v23

    or-int/lit16 v4, v4, 0x1000

    goto :goto_1

    :pswitch_3
    move-object/from16 v17, v2

    const/16 v2, 0xb

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v22

    or-int/lit16 v4, v4, 0x800

    goto :goto_1

    :pswitch_4
    move-object/from16 v17, v2

    const/16 v2, 0xa

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v21

    or-int/lit16 v4, v4, 0x400

    goto :goto_1

    :pswitch_5
    move-object/from16 v17, v2

    const/16 v2, 0x9

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v20

    or-int/lit16 v4, v4, 0x200

    goto :goto_1

    :pswitch_6
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x8

    invoke-interface {v0, v1, v3, v2, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x100

    goto :goto_1

    :pswitch_7
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x7

    invoke-interface {v0, v1, v3, v2, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x80

    goto :goto_1

    :pswitch_8
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x6

    invoke-interface {v0, v1, v3, v2, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x40

    goto :goto_1

    :pswitch_9
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x5

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x20

    goto :goto_1

    :pswitch_a
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x4

    invoke-interface {v0, v1, v3, v2, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x10

    goto/16 :goto_1

    :pswitch_b
    move-object/from16 v17, v2

    const/4 v2, 0x3

    invoke-interface {v0, v1, v2}, Lek/a;->C0(Ldk/e;I)J

    move-result-wide v13

    or-int/lit8 v4, v4, 0x8

    goto/16 :goto_1

    :pswitch_c
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x2

    invoke-interface {v0, v1, v3, v2, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x4

    goto/16 :goto_1

    :pswitch_d
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x2

    goto/16 :goto_1

    :pswitch_e
    move-object/from16 v17, v2

    const/4 v3, 0x1

    aget-object v2, v17, p0

    move/from16 v3, p0

    invoke-interface {v0, v1, v3, v2, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    or-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :pswitch_f
    move/from16 v3, p0

    move/from16 v16, p0

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v19, v8

    new-instance v8, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    const/16 v26, 0x0

    move-object/from16 v16, v5

    move-object/from16 v17, v6

    move-object/from16 v18, v7

    move-object/from16 v25, v9

    move v9, v4

    invoke-direct/range {v8 .. v26}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;-><init>(ILcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;Lfk/k0;)V

    return-object v8

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->write$Self$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;->serialize(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V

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
