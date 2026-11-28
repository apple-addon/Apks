.class public final Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/foothill/javanative/ADIInterface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001d\u0008\u0087\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\u00062\n\u0008\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086 \u00a2\u0006\u0004\u0008\u0007\u0010\u0008J&\u0010\u000c\u001a\u00020\u00062\n\u0008\u0001\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0006H\u0086 \u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001c\u0010\u000f\u001a\u00020\u00062\n\u0008\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0086 \u00a2\u0006\u0004\u0008\u000f\u0010\u0008JT\u0010\u0019\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00102\n\u0008\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0001\u0010\u0013\u001a\u00020\u00062\n\u0008\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\u0008\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0008\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0087 \u00a2\u0006\u0004\u0008\u0019\u0010\u001aJF\u0010\u001f\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0018\u001a\u00020\u00062\n\u0008\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0001\u0010\u001c\u001a\u00020\u00062\n\u0008\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0001\u0010\u001e\u001a\u00020\u0006H\u0086 \u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010!\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0010H\u0086 \u00a2\u0006\u0004\u0008!\u0010\"JJ\u0010\'\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00102\n\u0008\u0001\u0010#\u001a\u0004\u0018\u00010\u00142\n\u0008\u0001\u0010$\u001a\u0004\u0018\u00010\u00162\n\u0008\u0001\u0010%\u001a\u0004\u0018\u00010\u00142\n\u0008\u0001\u0010&\u001a\u0004\u0018\u00010\u0016H\u0086 \u00a2\u0006\u0004\u0008\'\u0010(J\u001c\u0010*\u001a\u00020\u00062\n\u0008\u0001\u0010)\u001a\u0004\u0018\u00010\u0014H\u0086 \u00a2\u0006\u0004\u0008*\u0010+J\u001a\u0010,\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0018\u001a\u00020\u0006H\u0086 \u00a2\u0006\u0004\u0008,\u0010-J\u001a\u0010.\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0010H\u0086 \u00a2\u0006\u0004\u0008.\u0010\"J`\u00101\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00102\n\u0008\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0001\u0010\u0013\u001a\u00020\u00062\n\u0008\u0001\u0010#\u001a\u0004\u0018\u00010\u00142\n\u0008\u0001\u0010$\u001a\u0004\u0018\u00010\u00162\n\u0008\u0001\u0010/\u001a\u0004\u0018\u00010\u00142\n\u0008\u0001\u00100\u001a\u0004\u0018\u00010\u0016H\u0086 \u00a2\u0006\u0004\u00081\u00102\u00a8\u00063"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "basedir",
        "",
        "ADILoadLibraryWithPath",
        "(Ljava/lang/String;)I",
        "",
        "android_id_data",
        "android_id_size",
        "ADISetAndroidID",
        "([BI)I",
        "data_path",
        "ADISetProvisioningPath",
        "",
        "ds_id",
        "spim_data",
        "spim_size",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "cpim_data",
        "Lorg/bytedeco/javacpp/IntPointer;",
        "cpim_size",
        "prov_id",
        "ADIProvisioningStart",
        "(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I",
        "ptm_data",
        "ptm_size",
        "tk_data",
        "tk_size",
        "ADIProvisioningEnd",
        "(I[BI[BI)I",
        "ADIIsMachineProvisioned",
        "(J)I",
        "mid_data",
        "mid_size",
        "otp_data",
        "otp_size",
        "ADIOTPRequest",
        "(JLorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I",
        "p",
        "ADIStorageDispose",
        "(Lorg/bytedeco/javacpp/BytePointer;)I",
        "ADIProvisioningSessionDestroy",
        "(I)I",
        "ADIProvisioningErase",
        "srm_data",
        "srm_size",
        "ADISynchronize",
        "(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "ADIInterfacePublic.h"
    }
    link = {
        "storeapi"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final native ADIIsMachineProvisioned(J)I
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt64"
            }
        .end annotation
    .end param
.end method

.method public final native ADILoadLibraryWithPath(Ljava/lang/String;)I
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
.end method

.method public final native ADIOTPRequest(JLorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt64"
            }
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtrPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "unsigned char**"
            }
        .end annotation
    .end param
    .param p4    # Lorg/bytedeco/javacpp/IntPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32*"
            }
        .end annotation
    .end param
    .param p5    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtrPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "unsigned char**"
            }
        .end annotation
    .end param
    .param p6    # Lorg/bytedeco/javacpp/IntPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32*"
            }
        .end annotation
    .end param
.end method

.method public final native ADIProvisioningEnd(I[BI[BI)I
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const unsigned char*"
            }
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation
    .end param
    .param p4    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const unsigned char*"
            }
        .end annotation
    .end param
    .param p5    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation
    .end param
.end method

.method public final native ADIProvisioningErase(J)I
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint64_t"
            }
        .end annotation
    .end param
.end method

.method public final native ADIProvisioningSessionDestroy(I)I
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final native ADIProvisioningStart(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt64"
            }
        .end annotation
    .end param
    .param p3    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const unsigned char*"
            }
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32"
            }
        .end annotation
    .end param
    .param p5    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtrPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "unsigned char **"
            }
        .end annotation
    .end param
    .param p6    # Lorg/bytedeco/javacpp/IntPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32*"
            }
        .end annotation
    .end param
    .param p7    # Lorg/bytedeco/javacpp/IntPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "rsegvyrt87"
        }
    .end annotation
.end method

.method public final native ADISetAndroidID([BI)I
    .param p1    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const unsigned char*"
            }
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32"
            }
        .end annotation
    .end param
.end method

.method public final native ADISetProvisioningPath(Ljava/lang/String;)I
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "char*"
            }
        .end annotation
    .end param
.end method

.method public final native ADIStorageDispose(Lorg/bytedeco/javacpp/BytePointer;)I
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "void*"
            }
        .end annotation
    .end param
.end method

.method public final native ADISynchronize(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint64_t"
            }
        .end annotation
    .end param
    .param p3    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const unsigned char*"
            }
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32"
            }
        .end annotation
    .end param
    .param p5    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtrPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "unsigned char**"
            }
        .end annotation
    .end param
    .param p6    # Lorg/bytedeco/javacpp/IntPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32*"
            }
        .end annotation
    .end param
    .param p7    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtrPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "unsigned char**"
            }
        .end annotation
    .end param
    .param p8    # Lorg/bytedeco/javacpp/IntPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt32*"
            }
        .end annotation
    .end param
.end method
