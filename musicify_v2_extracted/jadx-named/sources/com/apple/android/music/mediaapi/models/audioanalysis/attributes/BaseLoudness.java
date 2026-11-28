package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18575t;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "Ljava/io/Serializable;", "", "value", "peak", "range", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lek/b;Ldk/e;)V", "Ljava/lang/Double;", "getValue", "()Ljava/lang/Double;", "setValue", "(Ljava/lang/Double;)V", "getPeak", "setPeak", "getRange", "setRange", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class BaseLoudness implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Double peak;
    private Double range;
    private Double value;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<BaseLoudness> serializer() {
            return BaseLoudness$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public BaseLoudness() {
        this((Double) null, (Double) null, (Double) null, 7, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self(BaseLoudness self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.value != null) {
            output.mo3434Z(serialDesc, 0, C18575t.f59904a, self.value);
        }
        if (output.mo24452u0(serialDesc) || self.peak != null) {
            output.mo3434Z(serialDesc, 1, C18575t.f59904a, self.peak);
        }
        if (!output.mo24452u0(serialDesc) && self.range == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, C18575t.f59904a, self.range);
    }

    public final Double getPeak() {
        return this.peak;
    }

    public final Double getRange() {
        return this.range;
    }

    public final Double getValue() {
        return this.value;
    }

    public final void setPeak(Double d10) {
        this.peak = d10;
    }

    public final void setRange(Double d10) {
        this.range = d10;
    }

    public final void setValue(Double d10) {
        this.value = d10;
    }

    public /* synthetic */ BaseLoudness(int i10, Double d10, Double d11, Double d12, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.value = null;
        } else {
            this.value = d10;
        }
        if ((i10 & 2) == 0) {
            this.peak = null;
        } else {
            this.peak = d11;
        }
        if ((i10 & 4) == 0) {
            this.range = null;
        } else {
            this.range = d12;
        }
    }

    public BaseLoudness(Double d10, Double d11, Double d12) {
        this.value = d10;
        this.peak = d11;
        this.range = d12;
    }

    public /* synthetic */ BaseLoudness(Double d10, Double d11, Double d12, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : d12);
    }
}
