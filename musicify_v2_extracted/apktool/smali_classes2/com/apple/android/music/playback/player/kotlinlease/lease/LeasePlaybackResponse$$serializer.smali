.class public final synthetic Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_MediaPlayback_fuseRelease"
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
.field public static final INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse"

    .line 11
    .line 12
    const/16 v3, 0xa

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "keybag"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "subKeyBag"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "leaseDurationInSeconds"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "ckc"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "offlineSlotAvailable"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "songList"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "status"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "failureType"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "error"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "httpStatusCode"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0;

    .line 69
    .line 70
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Lfk/b0;->l(Ljava/lang/annotation/Annotation;)V

    .line 74
    .line 75
    .line 76
    sput-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->descriptor:Ldk/e;

    .line 77
    .line 78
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
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 6
    .line 7
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Lfk/t;->a:Lfk/t;

    .line 16
    .line 17
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v4, Lfk/h;->a:Lfk/h;

    .line 22
    .line 23
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const/4 v5, 0x5

    .line 28
    aget-object v6, p0, v5

    .line 29
    .line 30
    invoke-static {v6}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    sget-object v8, Lfk/J;->a:Lfk/J;

    .line 39
    .line 40
    invoke-static {v8}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    const/16 v10, 0x8

    .line 45
    .line 46
    aget-object p0, p0, v10

    .line 47
    .line 48
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {v8}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    const/16 v11, 0xa

    .line 57
    .line 58
    new-array v11, v11, [Lbk/c;

    .line 59
    .line 60
    const/4 v12, 0x0

    .line 61
    aput-object v1, v11, v12

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    aput-object v2, v11, v1

    .line 65
    .line 66
    const/4 v1, 0x2

    .line 67
    aput-object v3, v11, v1

    .line 68
    .line 69
    const/4 v1, 0x3

    .line 70
    aput-object v0, v11, v1

    .line 71
    .line 72
    const/4 v0, 0x4

    .line 73
    aput-object v4, v11, v0

    .line 74
    .line 75
    aput-object v6, v11, v5

    .line 76
    .line 77
    const/4 v0, 0x6

    .line 78
    aput-object v7, v11, v0

    .line 79
    .line 80
    const/4 v0, 0x7

    .line 81
    aput-object v9, v11, v0

    .line 82
    .line 83
    aput-object p0, v11, v10

    .line 84
    .line 85
    const/16 p0, 0x9

    .line 86
    .line 87
    aput-object v8, v11, p0

    .line 88
    .line 89
    return-object v11
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
    .locals 22

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    move-object v8, v5

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v14, v11

    move-object v15, v14

    move-wide v12, v6

    const/4 v4, 0x0

    const/16 v16, 0x1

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
    sget-object v3, Lfk/J;->a:Lfk/J;

    move-object/from16 v17, v2

    const/16 v2, 0x9

    invoke-interface {v0, v1, v2, v3, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/Integer;

    or-int/lit16 v4, v4, 0x200

    :goto_1
    move-object/from16 v2, v17

    goto :goto_0

    :pswitch_1
    move-object/from16 v17, v2

    const/16 v2, 0x8

    aget-object v3, v17, v2

    invoke-interface {v0, v1, v2, v3, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    or-int/lit16 v4, v4, 0x100

    goto :goto_1

    :pswitch_2
    move-object/from16 v17, v2

    sget-object v2, Lfk/J;->a:Lfk/J;

    const/4 v3, 0x7

    invoke-interface {v0, v1, v3, v2, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/Integer;

    or-int/lit16 v4, v4, 0x80

    goto :goto_1

    :pswitch_3
    move-object/from16 v17, v2

    sget-object v2, Lfk/t;->a:Lfk/t;

    const/4 v3, 0x6

    invoke-interface {v0, v1, v3, v2, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Ljava/lang/Double;

    or-int/lit8 v4, v4, 0x40

    goto :goto_1

    :pswitch_4
    move-object/from16 v17, v2

    const/4 v2, 0x5

    aget-object v3, v17, v2

    invoke-interface {v0, v1, v2, v3, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/util/List;

    or-int/lit8 v4, v4, 0x20

    goto :goto_1

    :pswitch_5
    move-object/from16 v17, v2

    sget-object v2, Lfk/h;->a:Lfk/h;

    const/4 v3, 0x4

    invoke-interface {v0, v1, v3, v2, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Ljava/lang/Boolean;

    or-int/lit8 v4, v4, 0x10

    goto :goto_1

    :pswitch_6
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x3

    invoke-interface {v0, v1, v3, v2, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x8

    goto :goto_1

    :pswitch_7
    move-object/from16 v17, v2

    const/4 v2, 0x2

    invoke-interface {v0, v1, v2}, Lek/a;->Q(Ldk/e;I)D

    move-result-wide v12

    or-int/lit8 v4, v4, 0x4

    goto :goto_1

    :pswitch_8
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x2

    goto :goto_1

    :pswitch_9
    move-object/from16 v17, v2

    const/4 v3, 0x1

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3, v2, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :pswitch_a
    const/4 v3, 0x0

    move/from16 v16, v3

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v19, v8

    new-instance v8, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    const/16 v21, 0x0

    move-object/from16 v16, v5

    move-object/from16 v17, v6

    move-object/from16 v18, v7

    move-object/from16 v20, v9

    move v9, v4

    invoke-direct/range {v8 .. v21}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;Lfk/k0;)V

    return-object v8

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->write$Self$SV_MediaPlayback_fuseRelease(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$$serializer;->serialize(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V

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
