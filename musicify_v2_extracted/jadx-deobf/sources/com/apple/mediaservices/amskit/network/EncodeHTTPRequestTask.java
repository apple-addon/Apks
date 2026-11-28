package com.apple.mediaservices.amskit.network;

import ai.C8537n;
import ai.C8538o;
import ai.C8541r;
import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask;
import com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings;
import com.apple.mediaservices.amskit.bindings.EncodeHttpRequestResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p128Fj.InterfaceC1460i;
import p150H.C1787a;
import p170I.C2112g1;
import p170I.C2115h1;
import p279N5.C3874b0;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FPDIInfo", "MescalType", "AnisetteType", "IHTTPMethod", "Encoding", "OptionsBuilder", "Options", "Result", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EncodeHTTPRequestTask {
    public static final EncodeHTTPRequestTask INSTANCE = new EncodeHTTPRequestTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "V1", "V1_5", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum AnisetteType {
        None((byte) 0),
        V1((byte) 1),
        V1_5((byte) 2);

        private final byte value;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final AnisetteType fromByte$AMSKit_fullRelease(byte value) {
                for (AnisetteType anisetteType : AnisetteType.getEntries()) {
                    if (anisetteType.getValue() == value) {
                        return anisetteType;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        AnisetteType(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<AnisetteType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "", "internal", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "<init>", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "StringEncoding", "MapEncoding", "Utf8String", "Raw", "Json", "Plist", "Percent", "NativeEnum", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static abstract class Encoding {
        private final NativeEnum internal;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Json extends MapEncoding {
            public static final Json INSTANCE = new Json();

            private Json() {
                super(NativeEnum.Json, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Json);
            }

            public int hashCode() {
                return 916364697;
            }

            public String toString() {
                return "Json";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "e", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "<init>", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V", "getE$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static abstract class MapEncoding extends Encoding {
            private final NativeEnum e;

            public /* synthetic */ MapEncoding(NativeEnum nativeEnum, C19976g c19976g) {
                this(nativeEnum);
            }

            /* JADX INFO: renamed from: getE$AMSKit_fullRelease, reason: from getter */
            public final NativeEnum getE() {
                return this.e;
            }

            private MapEncoding(NativeEnum nativeEnum) {
                super(nativeEnum, null);
                this.e = nativeEnum;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "Json", "Plist", "Raw", "Utf8String", "Percent", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public enum NativeEnum {
            Json((byte) 1),
            Plist((byte) 3),
            Raw((byte) 0),
            Utf8String((byte) 4),
            Percent((byte) 2);

            private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
            private final byte value;

            NativeEnum(byte b10) {
                this.value = b10;
            }

            public static InterfaceC18961a<NativeEnum> getEntries() {
                return $ENTRIES;
            }

            public final byte getValue() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Percent extends MapEncoding {
            public static final Percent INSTANCE = new Percent();

            private Percent() {
                super(NativeEnum.Percent, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Percent);
            }

            public int hashCode() {
                return 1240345076;
            }

            public String toString() {
                return "Percent";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Plist extends MapEncoding {
            public static final Plist INSTANCE = new Plist();

            private Plist() {
                super(NativeEnum.Plist, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Plist);
            }

            public int hashCode() {
                return -1652138371;
            }

            public String toString() {
                return "Plist";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "contentType", "", "<init>", "(Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Raw extends StringEncoding {
            private final String contentType;

            public Raw(String str) {
                super(NativeEnum.Raw, null);
                this.contentType = str;
            }

            public static /* synthetic */ Raw copy$default(Raw raw, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = raw.contentType;
                }
                return raw.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getContentType() {
                return this.contentType;
            }

            public final Raw copy(String contentType) {
                return new Raw(contentType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Raw) && C19981l.m26521c(this.contentType, ((Raw) other).contentType);
            }

            public final String getContentType() {
                return this.contentType;
            }

            public int hashCode() {
                String str = this.contentType;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return C1787a.m3020f(new StringBuilder("Raw(contentType="), this.contentType, ')');
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "e", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "<init>", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V", "getE$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Utf8String;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static abstract class StringEncoding extends Encoding {
            private final NativeEnum e;

            public /* synthetic */ StringEncoding(NativeEnum nativeEnum, C19976g c19976g) {
                this(nativeEnum);
            }

            /* JADX INFO: renamed from: getE$AMSKit_fullRelease, reason: from getter */
            public final NativeEnum getE() {
                return this.e;
            }

            private StringEncoding(NativeEnum nativeEnum) {
                super(nativeEnum, null);
                this.e = nativeEnum;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Utf8String;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Utf8String extends StringEncoding {
            public static final Utf8String INSTANCE = new Utf8String();

            private Utf8String() {
                super(NativeEnum.Utf8String, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Utf8String);
            }

            public int hashCode() {
                return -264647981;
            }

            public String toString() {
                return "Utf8String";
            }
        }

        public /* synthetic */ Encoding(NativeEnum nativeEnum, C19976g c19976g) {
            this(nativeEnum);
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final NativeEnum getInternal() {
            return this.internal;
        }

        private Encoding(NativeEnum nativeEnum) {
            this.internal = nativeEnum;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;", "", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getBuyParams", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class FPDIInfo {
        private final AMSAnyMap buyParams;

        /* JADX WARN: Multi-variable type inference failed */
        public FPDIInfo() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ FPDIInfo copy$default(FPDIInfo fPDIInfo, AMSAnyMap aMSAnyMap, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aMSAnyMap = fPDIInfo.buyParams;
            }
            return fPDIInfo.copy(aMSAnyMap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AMSAnyMap getBuyParams() {
            return this.buyParams;
        }

        public final FPDIInfo copy(AMSAnyMap buyParams) {
            return new FPDIInfo(buyParams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FPDIInfo) && C19981l.m26521c(this.buyParams, ((FPDIInfo) other).buyParams);
        }

        public final AMSAnyMap getBuyParams() {
            return this.buyParams;
        }

        public int hashCode() {
            AMSAnyMap aMSAnyMap = this.buyParams;
            if (aMSAnyMap == null) {
                return 0;
            }
            return aMSAnyMap.hashCode();
        }

        public String toString() {
            return "FPDIInfo(buyParams=" + this.buyParams + ')';
        }

        public FPDIInfo(AMSAnyMap aMSAnyMap) {
            this.buyParams = aMSAnyMap;
        }

        public /* synthetic */ FPDIInfo(AMSAnyMap aMSAnyMap, int i10, C19976g c19976g) {
            this((i10 & 1) != 0 ? null : aMSAnyMap);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue$AMSKit_fullRelease", "()I", "Connect", "Delete", "Get", "Head", "Options", "Patch", "Post", "Put", "Trace", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum IHTTPMethod {
        Connect(0),
        Delete(1),
        Get(2),
        Head(3),
        Options(4),
        Patch(5),
        Post(6),
        Put(7),
        Trace(8);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        IHTTPMethod(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<IHTTPMethod> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "Normal", "Prime", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum MescalType {
        None((byte) 0),
        Normal((byte) 1),
        Prime((byte) 2);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final byte value;

        MescalType(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<MescalType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final EncodeHttpRequestBindings.Options native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0087H¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;", "", "cb", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "build", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            private final Object build$$forInline(URL url, BagService bagService, InterfaceC21233l<? super OptionsBuilder, Unit> interfaceC21233l, Continuation<? super Expected<Options>> continuation) {
                Expected expected = (Expected) OptionsBuilder.INSTANCE.make(url, bagService, continuation);
                if (expected instanceof Expected.Success) {
                    OptionsBuilder optionsBuilder = (OptionsBuilder) ((Expected.Success) expected).getValue();
                    interfaceC21233l.invoke(optionsBuilder);
                    return Expected.INSTANCE.success(optionsBuilder.build());
                }
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
            }

            public static Object build$default(Companion companion, URL url, BagService bagService, InterfaceC21233l interfaceC21233l, Continuation continuation, int i10, Object obj) {
                if ((i10 & 4) != 0) {
                    interfaceC21233l = new InterfaceC21233l<OptionsBuilder, Unit>() { // from class: com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(EncodeHTTPRequestTask.OptionsBuilder optionsBuilder) {
                            C19981l.m26525g(optionsBuilder, "<this>");
                        }

                        @Override // p803oi.InterfaceC21233l
                        public /* bridge */ /* synthetic */ Unit invoke(EncodeHTTPRequestTask.OptionsBuilder optionsBuilder) {
                            invoke2(optionsBuilder);
                            return Unit.f64582a;
                        }
                    };
                }
                Expected expected = (Expected) OptionsBuilder.INSTANCE.make(url, bagService, continuation);
                if (expected instanceof Expected.Success) {
                    OptionsBuilder optionsBuilder = (OptionsBuilder) ((Expected.Success) expected).getValue();
                    interfaceC21233l.invoke(optionsBuilder);
                    return Expected.INSTANCE.success(optionsBuilder.build());
                }
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object build(URL url, BagService bagService, InterfaceC21233l<? super OptionsBuilder, Unit> interfaceC21233l, Continuation<? super Expected<Options>> continuation) {
                EncodeHTTPRequestTask$Options$Companion$build$1 encodeHTTPRequestTask$Options$Companion$build$1;
                if (continuation instanceof EncodeHTTPRequestTask$Options$Companion$build$1) {
                    encodeHTTPRequestTask$Options$Companion$build$1 = (EncodeHTTPRequestTask$Options$Companion$build$1) continuation;
                    int i10 = encodeHTTPRequestTask$Options$Companion$build$1.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        encodeHTTPRequestTask$Options$Companion$build$1.label = i10 - Integer.MIN_VALUE;
                    } else {
                        encodeHTTPRequestTask$Options$Companion$build$1 = new EncodeHTTPRequestTask$Options$Companion$build$1(this, continuation);
                    }
                } else {
                    encodeHTTPRequestTask$Options$Companion$build$1 = new EncodeHTTPRequestTask$Options$Companion$build$1(this, continuation);
                }
                Object objMake = encodeHTTPRequestTask$Options$Companion$build$1.result;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = encodeHTTPRequestTask$Options$Companion$build$1.label;
                if (i11 == 0) {
                    C8541r.m11034b(objMake);
                    OptionsBuilder.Companion companion = OptionsBuilder.INSTANCE;
                    encodeHTTPRequestTask$Options$Companion$build$1.L$0 = interfaceC21233l;
                    encodeHTTPRequestTask$Options$Companion$build$1.label = 1;
                    objMake = companion.make(url, bagService, encodeHTTPRequestTask$Options$Companion$build$1);
                    if (objMake == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC21233l = (InterfaceC21233l) encodeHTTPRequestTask$Options$Companion$build$1.L$0;
                    C8541r.m11034b(objMake);
                }
                Expected expected = (Expected) objMake;
                if (expected instanceof Expected.Success) {
                    OptionsBuilder optionsBuilder = (OptionsBuilder) ((Expected.Success) expected).getValue();
                    interfaceC21233l.invoke(optionsBuilder);
                    return Expected.INSTANCE.success(optionsBuilder.build());
                }
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
            }

            private Companion() {
            }

            public static /* synthetic */ Options build$default(Companion companion, URL url, Bag bag, AndroidBundleInfo bundleInfo, InterfaceC21233l cb2, int i10, Object obj) {
                if ((i10 & 8) != 0) {
                    cb2 = new InterfaceC21233l<OptionsBuilder, Unit>() { // from class: com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$3
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(EncodeHTTPRequestTask.OptionsBuilder optionsBuilder) {
                            C19981l.m26525g(optionsBuilder, "<this>");
                        }

                        @Override // p803oi.InterfaceC21233l
                        public /* bridge */ /* synthetic */ Unit invoke(EncodeHTTPRequestTask.OptionsBuilder optionsBuilder) {
                            invoke2(optionsBuilder);
                            return Unit.f64582a;
                        }
                    };
                }
                C19981l.m26525g(url, "url");
                C19981l.m26525g(bag, "bag");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                C19981l.m26525g(cb2, "cb");
                OptionsBuilder optionsBuilder = new OptionsBuilder(url, bag, bundleInfo);
                cb2.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            public final Options build(URL url, Bag bag, AndroidBundleInfo bundleInfo, InterfaceC21233l<? super OptionsBuilder, Unit> cb2) {
                C19981l.m26525g(url, "url");
                C19981l.m26525g(bag, "bag");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                C19981l.m26525g(cb2, "cb");
                OptionsBuilder optionsBuilder = new OptionsBuilder(url, bag, bundleInfo);
                cb2.invoke(optionsBuilder);
                return optionsBuilder.build();
            }
        }

        public Options(EncodeHttpRequestBindings.Options options) {
            C19981l.m26525g(options, "native");
            this.native = options;
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final EncodeHttpRequestBindings.Options getNative() {
            return this.native;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020KJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020L2\u0006\u0010J\u001a\u00020KJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020M2\u0006\u0010J\u001a\u00020NJ\u0018\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020%2\b\u0010\u000f\u001a\u0004\u0018\u00010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00108G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u001f8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000f\u001a\u0004\u0018\u00010%8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR$\u0010/\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00105\u001a\u0004\u0018\u0001042\b\u0010\u000f\u001a\u0004\u0018\u0001048G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001a\u00020:2\u0006\u0010\u000f\u001a\u00020:8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010D\u001a\u0004\u0018\u00010%2\b\u0010\u000f\u001a\u0004\u0018\u00010%8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*¨\u0006R"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;", "", "nativeOptionsBuilder", "Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V", "url", "Ljava/net/URL;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "build", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "value", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "", "alwaysAddCacheBuster", "getAlwaysAddCacheBuster", "()Z", "setAlwaysAddCacheBuster", "(Z)V", "alwaysSendDeviceGUID", "getAlwaysSendDeviceGUID", "setAlwaysSendDeviceGUID", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "anisetteType", "getAnisetteType", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "setAnisetteType", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)V", "", "cachePolicyHeader", "getCachePolicyHeader", "()Ljava/lang/String;", "setCachePolicyHeader", "(Ljava/lang/String;)V", "ignoreFairPlay", "getIgnoreFairPlay", "setIgnoreFairPlay", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;", "mescalType", "getMescalType", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;", "setMescalType", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;)V", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;", "fpdi", "getFpdi", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;", "setFpdi", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;)V", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "getMethod", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "setMethod", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V", "getUrl", "()Ljava/net/URL;", "setUrl", "(Ljava/net/URL;)V", "userAgentSuffix", "getUserAgentSuffix", "setUserAgentSuffix", "withBody", "", TtmlNode.TAG_BODY, "encoding", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "withHeader", "key", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final EncodeHTTPRequestTaskOptionsBuilder nativeOptionsBuilder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;", "url", "Ljava/net/URL;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final OptionsBuilder make$lambda$0(EncodeHTTPRequestTaskOptionsBuilder encodeHTTPRequestTaskOptionsBuilder) {
                C19981l.m26522d(encodeHTTPRequestTaskOptionsBuilder);
                return new OptionsBuilder(encodeHTTPRequestTaskOptionsBuilder, null);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object make(URL url, BagService bagService, Continuation<? super Expected<OptionsBuilder>> continuation) {
                EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1 encodeHTTPRequestTask$OptionsBuilder$Companion$make$1;
                if (continuation instanceof EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1) {
                    encodeHTTPRequestTask$OptionsBuilder$Companion$make$1 = (EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1) continuation;
                    int i10 = encodeHTTPRequestTask$OptionsBuilder$Companion$make$1.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        encodeHTTPRequestTask$OptionsBuilder$Companion$make$1.label = i10 - Integer.MIN_VALUE;
                    } else {
                        encodeHTTPRequestTask$OptionsBuilder$Companion$make$1 = new EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1(this, continuation);
                    }
                } else {
                    encodeHTTPRequestTask$OptionsBuilder$Companion$make$1 = new EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1(this, continuation);
                }
                Object objAwait = encodeHTTPRequestTask$OptionsBuilder$Companion$make$1.result;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = encodeHTTPRequestTask$OptionsBuilder$Companion$make$1.label;
                if (i11 == 0) {
                    C8541r.m11034b(objAwait);
                    AMSURL.Companion companion = AMSURL.INSTANCE;
                    String string = url.toString();
                    C19981l.m26524f(string, "toString(...)");
                    AMSURL orThrow = companion.parse(string).toExpected().getOrThrow();
                    C19981l.m26523e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
                    EncodeHTTPRequestTaskOptionsBuilderTask encodeHTTPRequestTaskOptionsBuilderTaskMake = EncodeHTTPRequestTaskOptionsBuilder.make(orThrow, ((BagServiceImpl) bagService).getBag());
                    encodeHTTPRequestTask$OptionsBuilder$Companion$make$1.label = 1;
                    objAwait = encodeHTTPRequestTaskOptionsBuilderTaskMake.await(null, encodeHTTPRequestTask$OptionsBuilder$Companion$make$1);
                    if (objAwait == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objAwait);
                }
                return ExpectedKt.map((Expected) objAwait, new C2115h1(4));
            }

            private Companion() {
            }
        }

        public /* synthetic */ OptionsBuilder(EncodeHTTPRequestTaskOptionsBuilder encodeHTTPRequestTaskOptionsBuilder, C19976g c19976g) {
            this(encodeHTTPRequestTaskOptionsBuilder);
        }

        public final Options build() {
            EncodeHttpRequestBindings.Options optionsBuild = this.nativeOptionsBuilder.build();
            C19981l.m26524f(optionsBuild, "build(...)");
            return new Options(optionsBuild);
        }

        @InterfaceC8527d
        public final MediaAccount getAccount() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getAlwaysAddCacheBuster() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getAlwaysSendDeviceGUID() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AnisetteType getAnisetteType() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getCachePolicyHeader() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final FPDIInfo getFpdi() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getIgnoreFairPlay() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final MescalType getMescalType() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final IHTTPMethod getMethod() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final URL getUrl() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getUserAgentSuffix() {
            throw new C8538o();
        }

        public final void setAccount(MediaAccount mediaAccount) {
            if (mediaAccount != null) {
                this.nativeOptionsBuilder.withAccount(mediaAccount.getInternal());
            } else {
                EncodeHttpRequestBindings.setAccountToNull(this.nativeOptionsBuilder);
            }
        }

        public final void setAlwaysAddCacheBuster(boolean z10) {
            this.nativeOptionsBuilder.withAlwaysAddCacheBuster(z10);
        }

        public final void setAlwaysSendDeviceGUID(boolean z10) {
            this.nativeOptionsBuilder.withAlwaysSendDeviceGUID(z10);
        }

        public final void setAnisetteType(AnisetteType value) {
            C19981l.m26525g(value, "value");
            this.nativeOptionsBuilder.withAnisetteType(value.getValue());
        }

        public final void setCachePolicyHeader(String str) {
            this.nativeOptionsBuilder.withCachePolicyHeader(str);
        }

        public final void setFpdi(FPDIInfo fPDIInfo) {
            if (fPDIInfo == null) {
                this.nativeOptionsBuilder.withFairPlayProviderIdentity(new AMSAnyMapImpl.Optional());
                return;
            }
            fPDIInfo.getBuyParams();
            this.nativeOptionsBuilder.withFairPlayProviderIdentity(new AMSAnyMapImpl());
        }

        public final void setIgnoreFairPlay(boolean z10) {
            this.nativeOptionsBuilder.withIgnoreFairPlay(z10);
        }

        public final void setMescalType(MescalType value) {
            C19981l.m26525g(value, "value");
            this.nativeOptionsBuilder.withMescalType(value.getValue());
        }

        public final void setMethod(IHTTPMethod value) {
            C19981l.m26525g(value, "value");
            this.nativeOptionsBuilder.withMethod(value.getValue());
        }

        public final void setUrl(URL value) {
            C19981l.m26525g(value, "value");
            AMSURL.Companion companion = AMSURL.INSTANCE;
            String string = value.toString();
            C19981l.m26524f(string, "toString(...)");
            this.nativeOptionsBuilder.withURL(companion.parse(string).toExpected().getOrThrow());
        }

        public final void setUserAgentSuffix(String str) {
            this.nativeOptionsBuilder.withUserAgentSuffix(str);
        }

        public final void withBody(String body, Encoding.StringEncoding encoding) {
            C19981l.m26525g(body, "body");
            C19981l.m26525g(encoding, "encoding");
            this.nativeOptionsBuilder.withBody(AMSAnyImpl.INSTANCE.fromString(body), encoding.getInternal().getValue());
            if (encoding instanceof Encoding.Raw) {
                this.nativeOptionsBuilder.withHeader("Content-Type", ((Encoding.Raw) encoding).getContentType());
            }
        }

        public final void withHeader(String key, String value) {
            C19981l.m26525g(key, "key");
            this.nativeOptionsBuilder.withHeader(key, value);
        }

        private OptionsBuilder(EncodeHTTPRequestTaskOptionsBuilder encodeHTTPRequestTaskOptionsBuilder) {
            this.nativeOptionsBuilder = encodeHTTPRequestTaskOptionsBuilder;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OptionsBuilder(URL url, Bag bag, AndroidBundleInfo bundleInfo) {
            C19981l.m26525g(url, "url");
            C19981l.m26525g(bag, "bag");
            C19981l.m26525g(bundleInfo, "bundleInfo");
            AMSURL.Companion companion = AMSURL.INSTANCE;
            String string = url.toString();
            C19981l.m26524f(string, "toString(...)");
            this(new EncodeHTTPRequestTaskOptionsBuilder(companion.parse(string).toExpected().getOrThrow(), ((BagImpl) bag).getBag(), BundleInfoWrapper.INSTANCE.invoke(bundleInfo)));
        }

        public final void withBody(byte[] body, Encoding.StringEncoding encoding) {
            C19981l.m26525g(body, "body");
            C19981l.m26525g(encoding, "encoding");
            this.nativeOptionsBuilder.withBody(AMSAnyImpl.INSTANCE.fromDataBuffer(body, body.length), encoding.getInternal().getValue());
            if (encoding instanceof Encoding.Raw) {
                this.nativeOptionsBuilder.withHeader("Content-Type", ((Encoding.Raw) encoding).getContentType());
            }
        }

        public final void withBody(AMSAnyMap body, Encoding.MapEncoding encoding) {
            C19981l.m26525g(body, "body");
            C19981l.m26525g(encoding, "encoding");
            this.nativeOptionsBuilder.withBody(new AMSAny(body).getInternal(), encoding.getInternal().getValue());
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask", m24904f = "EncodeHTTPRequestTask.kt", m24905l = {330}, m24906m = "perform")
    public static final class C158761 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158761(Continuation<? super C158761> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EncodeHTTPRequestTask.this.perform(null, null, this);
        }
    }

    private EncodeHTTPRequestTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result perform$lambda$0(EncodeHttpRequestBindings.Result result) {
        C19981l.m26522d(result);
        return new Result(result);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<Result>> continuation) {
        C158761 c158761;
        if (continuation instanceof C158761) {
            c158761 = (C158761) continuation;
            int i10 = c158761.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158761.label = i10 - Integer.MIN_VALUE;
            } else {
                c158761 = new C158761(continuation);
            }
        } else {
            c158761 = new C158761(continuation);
        }
        Object objAwait = c158761.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158761.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            EncodeHttpRequestResultTask encodeHttpRequestResultTaskPerform = EncodeHttpRequestBindings.INSTANCE.perform(aMSKit.getSessionOrThrow(), options.getNative());
            c158761.label = 1;
            objAwait = encodeHttpRequestResultTaskPerform.await(null, c158761);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C2112g1(7));
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;", "", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)V", "", "key", "LFj/i;", "getHeader", "(Ljava/lang/String;)LFj/i;", "Lkotlin/Pair;", "getAllHeaders", "()LFj/i;", "", "array", "", "offset", "length", "", "getBody", "([BII)V", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "", "bodySize", "J", "getBodySize", "()J", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "getMethod", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "()[B", TtmlNode.TAG_BODY, "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "url", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Result {
        private final long bodySize;
        private final IHTTPMethod method;
        private final EncodeHttpRequestBindings.Result native;

        public Result(EncodeHttpRequestBindings.Result result) {
            C19981l.m26525g(result, "native");
            this.native = result;
            this.bodySize = result.getBodySize();
            int method = result.getMethod();
            IHTTPMethod iHTTPMethod = IHTTPMethod.Connect;
            if (method != iHTTPMethod.getValue()) {
                iHTTPMethod = IHTTPMethod.Delete;
                if (method != iHTTPMethod.getValue()) {
                    iHTTPMethod = IHTTPMethod.Get;
                    if (method != iHTTPMethod.getValue()) {
                        iHTTPMethod = IHTTPMethod.Head;
                        if (method != iHTTPMethod.getValue()) {
                            iHTTPMethod = IHTTPMethod.Options;
                            if (method != iHTTPMethod.getValue()) {
                                iHTTPMethod = IHTTPMethod.Patch;
                                if (method != iHTTPMethod.getValue()) {
                                    iHTTPMethod = IHTTPMethod.Post;
                                    if (method != iHTTPMethod.getValue()) {
                                        iHTTPMethod = IHTTPMethod.Put;
                                        if (method != iHTTPMethod.getValue()) {
                                            iHTTPMethod = IHTTPMethod.Trace;
                                            if (method != iHTTPMethod.getValue()) {
                                                throw new IllegalStateException(("Invalid method should never occur " + method).toString());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.method = iHTTPMethod;
        }

        public final InterfaceC1460i<Pair<String, String>> getAllHeaders() {
            return this.native.getHeaders().asSequence();
        }

        public final byte[] getBody() throws Exception {
            byte[] bArr = new byte[this.native.getBodySize()];
            BytePointer body = this.native.getBody();
            try {
                body.get(bArr);
                body.close();
                return bArr;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(body, th2);
                    throw th3;
                }
            }
        }

        public final long getBodySize() {
            return this.bodySize;
        }

        public final InterfaceC1460i<String> getHeader(String key) {
            C19981l.m26525g(key, "key");
            return this.native.getHeaders().asSequence(key);
        }

        public final IHTTPMethod getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final EncodeHttpRequestBindings.Result getNative() {
            return this.native;
        }

        public final URL getUrl() {
            return new URL(this.native.getURL());
        }

        public final void getBody(byte[] array, int offset, int length) throws Exception {
            C19981l.m26525g(array, "array");
            BytePointer body = this.native.getBody();
            try {
                body.get(array, offset, length);
                body.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(body, th2);
                    throw th3;
                }
            }
        }
    }
}
