.class public final Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LibrarySectionsSerializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/library/model/LibrarySections;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/library/model/LibrarySections;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "app_fuseRelease"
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;->INSTANCE:Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;

    .line 7
    .line 8
    const-string v0, "LibrarySections"

    .line 9
    .line 10
    sget-object v1, Ldk/d$i;->a:Ldk/d$i;

    .line 11
    .line 12
    invoke-static {v0, v1}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;->descriptor:Ldk/e;

    .line 17
    .line 18
    const/16 v0, 0x8

    .line 19
    .line 20
    sput v0, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;->$stable:I

    .line 21
    .line 22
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
.method public deserialize(Lek/c;)Lcom/apple/android/music/library/model/LibrarySections;
    .locals 0

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1}, Lek/c;->p0()Ljava/lang/String;

    move-result-object p0

    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibrarySections;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;->deserialize(Lek/c;)Lcom/apple/android/music/library/model/LibrarySections;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/library/model/LibrarySections;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0}, Lek/d;->D0(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/library/model/LibrarySections;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;->serialize(Lek/d;Lcom/apple/android/music/library/model/LibrarySections;)V

    return-void
.end method
