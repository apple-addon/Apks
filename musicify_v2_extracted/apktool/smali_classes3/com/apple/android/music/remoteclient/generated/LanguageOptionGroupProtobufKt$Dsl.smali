.class public final Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$LanguageOptionsProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u001a\u0008\u0007\u0018\u0000 82\u00020\u0001:\u000289B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\n\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u001aH\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u001aH\u0087\n\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u001f\u0010\'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007\u00a2\u0006\u0004\u0008%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010(R$\u0010,\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u000e\"\u0004\u0008*\u0010+R$\u00101\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R\u0017\u00104\u001a\u0004\u0018\u00010\u0012*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u00082\u00103R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118F\u00a2\u0006\u0006\u001a\u0004\u00085\u00106\u00a8\u0006:"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
        "",
        "clearAllowEmptySelection",
        "()V",
        "",
        "hasAllowEmptySelection",
        "()Z",
        "clearDefaultLanguageOption",
        "hasDefaultLanguageOption",
        "Ldh/a;",
        "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
        "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$LanguageOptionsProxy;",
        "value",
        "addLanguageOptions",
        "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V",
        "add",
        "plusAssignLanguageOptions",
        "plusAssign",
        "",
        "values",
        "addAllLanguageOptions",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllLanguageOptions",
        "",
        "index",
        "setLanguageOptions",
        "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V",
        "set",
        "clearLanguageOptions",
        "(Ldh/a;)V",
        "clear",
        "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;",
        "getAllowEmptySelection",
        "setAllowEmptySelection",
        "(Z)V",
        "allowEmptySelection",
        "getDefaultLanguageOption",
        "()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
        "setDefaultLanguageOption",
        "(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V",
        "defaultLanguageOption",
        "getDefaultLanguageOptionOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
        "defaultLanguageOptionOrNull",
        "getLanguageOptions",
        "()Ldh/a;",
        "languageOptions",
        "Companion",
        "LanguageOptionsProxy",
        "SV_RemoteClient_release"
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
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;)V

    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "build(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic addAllLanguageOptions(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->addAllLanguageOptions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addLanguageOptions(Ldh/a;Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->addLanguageOptions(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearAllowEmptySelection()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->clearAllowEmptySelection()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearDefaultLanguageOption()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->clearDefaultLanguageOption()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearLanguageOptions(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->clearLanguageOptions()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final getAllowEmptySelection()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->getAllowEmptySelection()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getDefaultLanguageOption()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->getDefaultLanguageOption()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDefaultLanguageOption(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getDefaultLanguageOptionOrNull(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKtKt;->getDefaultLanguageOptionOrNull(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final synthetic getLanguageOptions()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->getLanguageOptionsList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getLanguageOptionsList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final hasAllowEmptySelection()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->hasAllowEmptySelection()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasDefaultLanguageOption()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->hasDefaultLanguageOption()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllLanguageOptions(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$LanguageOptionsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->addAllLanguageOptions(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignLanguageOptions(Ldh/a;Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl$LanguageOptionsProxy;",
            ">;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->addLanguageOptions(Ldh/a;Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setAllowEmptySelection(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->setAllowEmptySelection(Z)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setDefaultLanguageOption(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->setDefaultLanguageOption(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setLanguageOptions(Ldh/a;ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->setLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method
