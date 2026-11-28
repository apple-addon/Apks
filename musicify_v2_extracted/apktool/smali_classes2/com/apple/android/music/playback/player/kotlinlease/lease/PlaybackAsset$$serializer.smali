.class public final synthetic Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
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
.field public static final INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset"

    .line 11
    .line 12
    const/4 v3, 0x7

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "URL"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "artworkURL"

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "downloadKey"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "file-size"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "flavor"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "md5"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "sinfs"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0;

    .line 54
    .line 55
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v0}, Lfk/b0;->l(Ljava/lang/annotation/Annotation;)V

    .line 59
    .line 60
    .line 61
    sput-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->descriptor:Ldk/e;

    .line 62
    .line 63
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
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->access$get$childSerializers$cp()[Lbk/c;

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
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v4, Lfk/S;->a:Lfk/S;

    .line 20
    .line 21
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v6, 0x6

    .line 34
    aget-object p0, p0, v6

    .line 35
    .line 36
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/4 v7, 0x7

    .line 41
    new-array v7, v7, [Lbk/c;

    .line 42
    .line 43
    const/4 v8, 0x0

    .line 44
    aput-object v1, v7, v8

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    aput-object v2, v7, v1

    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    aput-object v3, v7, v1

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    aput-object v4, v7, v1

    .line 54
    .line 55
    const/4 v1, 0x4

    .line 56
    aput-object v5, v7, v1

    .line 57
    .line 58
    const/4 v1, 0x5

    .line 59
    aput-object v0, v7, v1

    .line 60
    .line 61
    aput-object p0, v7, v6

    .line 62
    .line 63
    return-object v7
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;
    .locals 14

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object p1

    invoke-static {}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v2

    move-object v6, v3

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move v3, v1

    :goto_0
    if-eqz v3, :cond_0

    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    move-result v4

    packed-switch v4, :pswitch_data_0

    new-instance p0, Lbk/k;

    invoke-direct {p0, v4}, Lbk/k;-><init>(I)V

    throw p0

    :pswitch_0
    const/4 v4, 0x6

    aget-object v13, v0, v4

    invoke-interface {p1, p0, v4, v13, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, Ljava/util/List;

    or-int/lit8 v5, v5, 0x40

    goto :goto_0

    :pswitch_1
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v13, 0x5

    invoke-interface {p1, p0, v13, v4, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x20

    goto :goto_0

    :pswitch_2
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v13, 0x4

    invoke-interface {p1, p0, v13, v4, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x10

    goto :goto_0

    :pswitch_3
    sget-object v4, Lfk/S;->a:Lfk/S;

    const/4 v13, 0x3

    invoke-interface {p1, p0, v13, v4, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, Ljava/lang/Long;

    or-int/lit8 v5, v5, 0x8

    goto :goto_0

    :pswitch_4
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v13, 0x2

    invoke-interface {p1, p0, v13, v4, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x4

    goto :goto_0

    :pswitch_5
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    invoke-interface {p1, p0, v1, v4, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x2

    goto :goto_0

    :pswitch_6
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    invoke-interface {p1, p0, v2, v4, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x1

    goto :goto_0

    :pswitch_7
    move v3, v2

    goto :goto_0

    :cond_0
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    new-instance v4, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    const/4 v13, 0x0

    invoke-direct/range {v4 .. v13}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V

    return-object v4

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->write$Self$SV_MediaPlayback_fuseRelease(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$$serializer;->serialize(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)V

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
