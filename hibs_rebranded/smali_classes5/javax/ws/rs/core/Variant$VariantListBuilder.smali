.class public abstract Ljavax/ws/rs/core/Variant$VariantListBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljavax/ws/rs/core/Variant;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "VariantListBuilder"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static newInstance()Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljavax/ws/rs/ext/RuntimeDelegate;->createVariantListBuilder()Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract add()Ljavax/ws/rs/core/Variant$VariantListBuilder;
.end method

.method public abstract build()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/Variant;",
            ">;"
        }
    .end annotation
.end method

.method public varargs abstract encodings([Ljava/lang/String;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
.end method

.method public varargs abstract languages([Ljava/util/Locale;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
.end method

.method public varargs abstract mediaTypes([Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
.end method
