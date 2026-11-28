package com.apple.android.music.foothill.javanative;

import kotlin.Metadata;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.annotation.ByPtrPtr;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"ADIInterfacePublic.h"}, link = {"storeapi"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/foothill/javanative/ADIInterface;", "", "<init>", "()V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ADIInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f43113a = new Companion(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f43114b = 302;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f43115c = 310;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f43116d = 308;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f43117e = 309;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f43118f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f43119g = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f43120h = 303;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f43121i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f43122j = -45061;

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {"ADIInterfacePublic.h"}, link = {"storeapi"})
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086 ¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\f\u001a\u00020\u00062\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\u000b\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000f\u001a\u00020\u00062\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0086 ¢\u0006\u0004\b\u000f\u0010\bJT\u0010\u0019\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\u0013\u001a\u00020\u00062\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0087 ¢\u0006\u0004\b\u0019\u0010\u001aJF\u0010\u001f\u001a\u00020\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u00062\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\u001c\u001a\u00020\u00062\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\u001e\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0010H\u0086 ¢\u0006\u0004\b!\u0010\"JJ\u0010'\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u00142\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u00162\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\u00142\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u0016H\u0086 ¢\u0006\u0004\b'\u0010(J\u001c\u0010*\u001a\u00020\u00062\n\b\u0001\u0010)\u001a\u0004\u0018\u00010\u0014H\u0086 ¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\u00020\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0010H\u0086 ¢\u0006\u0004\b.\u0010\"J`\u00101\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\u0013\u001a\u00020\u00062\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u00142\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u00162\n\b\u0001\u0010/\u001a\u0004\u0018\u00010\u00142\n\b\u0001\u00100\u001a\u0004\u0018\u00010\u0016H\u0086 ¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;", "", "<init>", "()V", "", "basedir", "", "ADILoadLibraryWithPath", "(Ljava/lang/String;)I", "", "android_id_data", "android_id_size", "ADISetAndroidID", "([BI)I", "data_path", "ADISetProvisioningPath", "", "ds_id", "spim_data", "spim_size", "Lorg/bytedeco/javacpp/BytePointer;", "cpim_data", "Lorg/bytedeco/javacpp/IntPointer;", "cpim_size", "prov_id", "ADIProvisioningStart", "(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "ptm_data", "ptm_size", "tk_data", "tk_size", "ADIProvisioningEnd", "(I[BI[BI)I", "ADIIsMachineProvisioned", "(J)I", "mid_data", "mid_size", "otp_data", "otp_size", "ADIOTPRequest", "(JLorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "p", "ADIStorageDispose", "(Lorg/bytedeco/javacpp/BytePointer;)I", "ADIProvisioningSessionDestroy", "(I)I", "ADIProvisioningErase", "srm_data", "srm_size", "ADISynchronize", "(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i10) {
            this();
        }

        public final native int ADIIsMachineProvisioned(@Cast({"UInt64"}) long ds_id);

        public final native int ADILoadLibraryWithPath(@Cast({"char*"}) String basedir);

        public final native int ADIOTPRequest(@Cast({"UInt64"}) long ds_id, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer mid_data, @Cast({"UInt32*"}) IntPointer mid_size, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer otp_data, @Cast({"UInt32*"}) IntPointer otp_size);

        public final native int ADIProvisioningEnd(@ByVal int prov_id, @Cast({"const unsigned char*"}) byte[] ptm_data, @Cast({"uint32_t"}) int ptm_size, @Cast({"const unsigned char*"}) byte[] tk_data, @Cast({"uint32_t"}) int tk_size);

        public final native int ADIProvisioningErase(@Cast({"uint64_t"}) long ds_id);

        public final native int ADIProvisioningSessionDestroy(@ByVal int prov_id);

        @Name({"rsegvyrt87"})
        public final native int ADIProvisioningStart(@Cast({"UInt64"}) long ds_id, @Cast({"const unsigned char*"}) byte[] spim_data, @Cast({"UInt32"}) int spim_size, @Cast({"unsigned char **"}) @ByPtrPtr BytePointer cpim_data, @Cast({"UInt32*"}) IntPointer cpim_size, @Cast({"UInt32*"}) IntPointer prov_id);

        public final native int ADISetAndroidID(@Cast({"const unsigned char*"}) byte[] android_id_data, @Cast({"UInt32"}) int android_id_size);

        public final native int ADISetProvisioningPath(@Cast({"char*"}) String data_path);

        public final native int ADIStorageDispose(@Cast({"void*"}) BytePointer p8);

        public final native int ADISynchronize(@Cast({"uint64_t"}) long ds_id, @Cast({"const unsigned char*"}) byte[] spim_data, @Cast({"UInt32"}) int spim_size, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer mid_data, @Cast({"UInt32*"}) IntPointer mid_size, @Cast({"unsigned char**"}) @ByPtrPtr BytePointer srm_data, @Cast({"UInt32*"}) IntPointer srm_size);

        private Companion() {
        }
    }
}
