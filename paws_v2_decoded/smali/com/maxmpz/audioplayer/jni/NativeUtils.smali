.class public Lcom/maxmpz/audioplayer/jni/NativeUtils;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SdCardPath"
    }
.end annotation


# direct methods
.method public static native native_AudioEffect_getParameter(Landroid/media/audiofx/AudioEffect;I[S)I
.end method

.method public static native native_android_index_to_millib(III)F
.end method

.method public static native native_close_fd(I)I
.end method

.method public static native native_fd_lseek(IJI)J
.end method

.method public static native native_fd_st_mode(I)I
.end method

.method public static native native_file_exists(Ljava/lang/String;)Z
.end method

.method public static native native_file_rename_ar([CII[CII)Z
.end method

.method private static native native_file_size_ar([CII)J
.end method

.method public static native native_file_writeable(Ljava/lang/String;)Z
.end method

.method public static native native_get_system_property(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public static native native_mkdirs_for_file(Ljava/lang/String;)Z
.end method

.method public static native native_mkdirs_for_file_ar([CII)Z
.end method

.method public static native native_open_fd([CIIIIZ)I
.end method

.method public static native native_open_fd_str(Ljava/lang/String;IIZ)I
.end method

.method public static native native_scan_mnt(Ljava/util/ArrayList;Ljava/lang/String;)V
.end method

.method public static native native_set_fd(Ljava/io/FileDescriptor;I)Z
.end method

.method public static native pread_byte(IJ[B)Z
.end method

.method public static native pwrite_byte(IJB)Z
.end method

.method public static В(Landroid/database/CharArrayBuffer;)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroid/database/CharArrayBuffer;->data:[C

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget p0, p0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 5
    .line 6
    invoke-static {v0, v1, p0}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_file_size_ar([CII)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method
