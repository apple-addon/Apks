package com.apple.android.music.mediaapi.models.internals;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18545e;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 02\u00020\u0001:\u000201Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010By\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010!R+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Display;", "Ljava/io/Serializable;", "", "kind", TtmlNode.TAG_STYLE, "layoutDirection", "", "", "variants", "", "decorations", "Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;", "serviceTypeData", "Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;", "templateParameters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Display;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getKind", "()Ljava/lang/String;", "getStyle", "getLayoutDirection", "Ljava/util/Map;", "getVariants", "()Ljava/util/Map;", "[Ljava/lang/String;", "getDecorations", "()[Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;", "getServiceTypeData", "()Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;", "Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;", "getTemplateParameters", "()Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Display implements Serializable {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DECORATION_GRADIENT = "gradient";
    private final String[] decorations;
    private final String kind;
    private final String layoutDirection;
    private final ServiceTypeData serviceTypeData;
    private final String style;
    private final TemplateParameters templateParameters;
    private final Map<String, List<String>> variants;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Display$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "serializer", "()Lbk/c;", "", "DECORATION_GRADIENT", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Display> serializer() {
            return Display$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, null, null, new C18523L(c18566o0, new C18545e(c18566o0)), new C18554i0(C19965G.f64588a.mo26494b(String.class), c18566o0), null, null};
    }

    public Display() {
        this((String) null, (String) null, (String) null, (Map) null, (String[]) null, (ServiceTypeData) null, (TemplateParameters) null, 127, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Display self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.kind != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.kind);
        }
        if (output.mo24452u0(serialDesc) || self.style != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.style);
        }
        if (output.mo24452u0(serialDesc) || self.layoutDirection != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.layoutDirection);
        }
        if (output.mo24452u0(serialDesc) || self.variants != null) {
            output.mo3434Z(serialDesc, 3, interfaceC10091cArr[3], self.variants);
        }
        if (output.mo24452u0(serialDesc) || self.decorations != null) {
            output.mo3434Z(serialDesc, 4, interfaceC10091cArr[4], self.decorations);
        }
        if (output.mo24452u0(serialDesc) || self.serviceTypeData != null) {
            output.mo3434Z(serialDesc, 5, ServiceTypeData$$serializer.INSTANCE, self.serviceTypeData);
        }
        if (!output.mo24452u0(serialDesc) && self.templateParameters == null) {
            return;
        }
        output.mo3434Z(serialDesc, 6, TemplateParameters$$serializer.INSTANCE, self.templateParameters);
    }

    public final String[] getDecorations() {
        return this.decorations;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLayoutDirection() {
        return this.layoutDirection;
    }

    public final ServiceTypeData getServiceTypeData() {
        return this.serviceTypeData;
    }

    public final String getStyle() {
        return this.style;
    }

    public final TemplateParameters getTemplateParameters() {
        return this.templateParameters;
    }

    public final Map<String, List<String>> getVariants() {
        return this.variants;
    }

    public /* synthetic */ Display(int i10, String str, String str2, String str3, Map map, String[] strArr, ServiceTypeData serviceTypeData, TemplateParameters templateParameters, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.kind = null;
        } else {
            this.kind = str;
        }
        if ((i10 & 2) == 0) {
            this.style = null;
        } else {
            this.style = str2;
        }
        if ((i10 & 4) == 0) {
            this.layoutDirection = null;
        } else {
            this.layoutDirection = str3;
        }
        if ((i10 & 8) == 0) {
            this.variants = null;
        } else {
            this.variants = map;
        }
        if ((i10 & 16) == 0) {
            this.decorations = null;
        } else {
            this.decorations = strArr;
        }
        if ((i10 & 32) == 0) {
            this.serviceTypeData = null;
        } else {
            this.serviceTypeData = serviceTypeData;
        }
        if ((i10 & 64) == 0) {
            this.templateParameters = null;
        } else {
            this.templateParameters = templateParameters;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Display(String str, String str2, String str3, Map<String, ? extends List<String>> map, String[] strArr, ServiceTypeData serviceTypeData, TemplateParameters templateParameters) {
        this.kind = str;
        this.style = str2;
        this.layoutDirection = str3;
        this.variants = map;
        this.decorations = strArr;
        this.serviceTypeData = serviceTypeData;
        this.templateParameters = templateParameters;
    }

    public /* synthetic */ Display(String str, String str2, String str3, Map map, String[] strArr, ServiceTypeData serviceTypeData, TemplateParameters templateParameters, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : map, (i10 & 16) != 0 ? null : strArr, (i10 & 32) != 0 ? null : serviceTypeData, (i10 & 64) != 0 ? null : templateParameters);
    }
}
