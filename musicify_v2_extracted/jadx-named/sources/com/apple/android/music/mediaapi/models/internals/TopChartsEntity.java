package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.mediaapi.models.MediaEntity;
import dk.InterfaceC18177e;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 02\u00020\u0001:\u000210B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bg\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 ¨\u00062"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;", "", "<init>", "()V", "", "seen0", "", "chart", "name", "orderId", "shortName", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "data", "next", "href", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getChart", "()Ljava/lang/String;", "setChart", "(Ljava/lang/String;)V", "getName", "setName", "getOrderId", "setOrderId", "getShortName", "setShortName", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setData", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getNext", "setNext", "getHref", "setHref", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class TopChartsEntity {
    private String chart;
    private MediaEntity[] data;
    private String href;
    private String name;
    private String next;
    private String orderId;
    private String shortName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, new C18554i0(C19965G.f64588a.mo26494b(MediaEntity.class), MediaEntity.INSTANCE.serializer()), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<TopChartsEntity> serializer() {
            return TopChartsEntity$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public TopChartsEntity() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(TopChartsEntity self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.chart != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.chart);
        }
        if (output.mo24452u0(serialDesc) || self.name != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.name);
        }
        if (output.mo24452u0(serialDesc) || self.orderId != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.orderId);
        }
        if (output.mo24452u0(serialDesc) || self.shortName != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.shortName);
        }
        if (output.mo24452u0(serialDesc) || self.data != null) {
            output.mo3434Z(serialDesc, 4, interfaceC10091cArr[4], self.data);
        }
        if (output.mo24452u0(serialDesc) || self.next != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.next);
        }
        if (!output.mo24452u0(serialDesc) && self.href == null) {
            return;
        }
        output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.href);
    }

    public final String getChart() {
        return this.chart;
    }

    public final MediaEntity[] getData() {
        return this.data;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNext() {
        return this.next;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public final void setChart(String str) {
        this.chart = str;
    }

    public final void setData(MediaEntity[] mediaEntityArr) {
        this.data = mediaEntityArr;
    }

    public final void setHref(String str) {
        this.href = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNext(String str) {
        this.next = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setShortName(String str) {
        this.shortName = str;
    }

    public /* synthetic */ TopChartsEntity(int i10, String str, String str2, String str3, String str4, MediaEntity[] mediaEntityArr, String str5, String str6, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.chart = null;
        } else {
            this.chart = str;
        }
        if ((i10 & 2) == 0) {
            this.name = null;
        } else {
            this.name = str2;
        }
        if ((i10 & 4) == 0) {
            this.orderId = null;
        } else {
            this.orderId = str3;
        }
        if ((i10 & 8) == 0) {
            this.shortName = null;
        } else {
            this.shortName = str4;
        }
        if ((i10 & 16) == 0) {
            this.data = null;
        } else {
            this.data = mediaEntityArr;
        }
        if ((i10 & 32) == 0) {
            this.next = null;
        } else {
            this.next = str5;
        }
        if ((i10 & 64) == 0) {
            this.href = null;
        } else {
            this.href = str6;
        }
    }
}
