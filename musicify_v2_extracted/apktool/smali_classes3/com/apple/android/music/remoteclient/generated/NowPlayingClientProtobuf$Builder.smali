.class public final Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private bundleIdentifier_:Ljava/lang/Object;

.field private displayName_:Ljava/lang/Object;

.field private extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

.field private iconURL_:Ljava/lang/Object;

.field private isEmptyDeprecated_:Z

.field private nowPlayingVisibility_:I

.field private parentApplicationBundleIdentifier_:Ljava/lang/Object;

.field private processIdentifier_:I

.field private processUserIdentifier_:I

.field private tintColorBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ColorProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 8
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 11
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 12
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 16
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processIdentifier_:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processUserIdentifier_:I

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;I)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;I)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_6

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 64
    .line 65
    if-nez v2, :cond_5

    .line 66
    .line 67
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 75
    .line 76
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x20

    .line 80
    .line 81
    :cond_6
    and-int/lit8 v2, v0, 0x40

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x40

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->isEmptyDeprecated_:Z

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Z)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x80

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v0, v0, 0x200

    .line 104
    .line 105
    if-eqz v0, :cond_9

    .line 106
    .line 107
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x100

    .line 113
    .line 114
    :cond_9
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    or-int/2addr p0, v1

    .line 119
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;I)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    and-int/lit16 v0, v0, -0x81

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;Lcom/google/protobuf/Q;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private ensureExtendedBundleIdentifierHierarchyIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/google/protobuf/P;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x80

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingClientProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getTintColorFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ColorProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getTintColor()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getTintColorFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllExtendedBundleIdentifierHierarchy(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->ensureExtendedBundleIdentifierHierarchyIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addExtendedBundleIdentifierHierarchy(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->ensureExtendedBundleIdentifierHierarchyIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addExtendedBundleIdentifierHierarchyBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->ensureExtendedBundleIdentifierHierarchyIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 4

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processIdentifier_:I

    .line 8
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processUserIdentifier_:I

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    const/4 v2, 0x0

    .line 12
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 13
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_0

    .line 14
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 16
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 17
    sget-object v2, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->isEmptyDeprecated_:Z

    .line 20
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearBundleIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getBundleIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearDisplayName()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDisplayName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x41

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearExtendedBundleIdentifierHierarchy()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, -0x81

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearIconURL()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getIconURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearIsEmptyDeprecated()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->isEmptyDeprecated_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearNowPlayingVisibility()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearParentApplicationBundleIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getParentApplicationBundleIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearProcessIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processIdentifier_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearProcessUserIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processUserIdentifier_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearTintColor()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getBundleIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getBundleIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingClientProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getDisplayNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getExtendedBundleIdentifierHierarchy(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getExtendedBundleIdentifierHierarchyBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getExtendedBundleIdentifierHierarchyCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getExtendedBundleIdentifierHierarchyList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getExtendedBundleIdentifierHierarchyList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getExtendedBundleIdentifierHierarchyList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getIconURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getIconURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getIsEmptyDeprecated()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->isEmptyDeprecated_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingVisibility()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;->Undefined:Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getParentApplicationBundleIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getParentApplicationBundleIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getProcessIdentifier()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processIdentifier_:I

    .line 2
    .line 3
    return p0
.end method

.method public getProcessUserIdentifier()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processUserIdentifier_:I

    .line 2
    .line 3
    return p0
.end method

.method public getTintColor()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getTintColorBuilder()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x20

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getTintColorFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getTintColorOrBuilder()Lcom/apple/android/music/remoteclient/generated/ColorProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ColorProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public hasBundleIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasDisplayName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIconURL()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsEmptyDeprecated()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasNowPlayingVisibility()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasParentApplicationBundleIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasProcessIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasProcessUserIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasTintColor()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingClientProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasProcessIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getProcessIdentifier()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setProcessIdentifier(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasBundleIdentifier()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasParentApplicationBundleIdentifier()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 18
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasProcessUserIdentifier()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getProcessUserIdentifier()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setProcessUserIdentifier(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasNowPlayingVisibility()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getNowPlayingVisibility()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setNowPlayingVisibility(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 25
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasTintColor()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getTintColor()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeTintColor(Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 27
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasDisplayName()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 28
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 29
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 30
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 31
    :cond_7
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    .line 32
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 33
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 34
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 35
    :cond_8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->ensureExtendedBundleIdentifierHierarchyIsMutable()V

    .line 36
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 38
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasIsEmptyDeprecated()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getIsEmptyDeprecated()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setIsEmptyDeprecated(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 40
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->hasIconURL()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 41
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 42
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 43
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 44
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 45
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_2

    .line 47
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 48
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :sswitch_0
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 49
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 50
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 51
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->isEmptyDeprecated_:Z

    .line 52
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 53
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 54
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->ensureExtendedBundleIdentifierHierarchyIsMutable()V

    .line 55
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 56
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 57
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 58
    :sswitch_5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getTintColorFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 59
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 60
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 61
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 62
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;

    move-result-object v2

    if-nez v2, :cond_1

    const/4 v2, 0x5

    .line 63
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 64
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 65
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 66
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processUserIdentifier_:I

    .line 67
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 68
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 69
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 70
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 71
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 72
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processIdentifier_:I

    .line 73
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 74
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 76
    throw p1

    .line 77
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_a
        0x12 -> :sswitch_9
        0x1a -> :sswitch_8
        0x20 -> :sswitch_7
        0x28 -> :sswitch_6
        0x32 -> :sswitch_5
        0x3a -> :sswitch_4
        0x42 -> :sswitch_3
        0x48 -> :sswitch_2
        0x52 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeTintColor(Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x20

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->getTintColorBuilder()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x20

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setBundleIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setBundleIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bundleIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDisplayName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDisplayNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setExtendedBundleIdentifierHierarchy(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->ensureExtendedBundleIdentifierHierarchyIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->extendedBundleIdentifierHierarchy_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setIconURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIconURLBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIsEmptyDeprecated(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->isEmptyDeprecated_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setNowPlayingVisibility(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x10

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->nowPlayingVisibility_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setParentApplicationBundleIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setParentApplicationBundleIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->parentApplicationBundleIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setProcessIdentifier(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processIdentifier_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setProcessUserIdentifier(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->processUserIdentifier_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setTintColor(Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ColorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setTintColor(Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColorBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->tintColor_:Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
