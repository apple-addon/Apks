package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

import dk.InterfaceC18177e;
import fk.C18511B;
import fk.C18554i0;
import fk.C18558k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "", "value", "Lfk/k0;", "serializationConstructorMarker", "(I[Ljava/lang/Float;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lek/b;Ldk/e;)V", "write$Self", "[Ljava/lang/Float;", "getValue", "()[Ljava/lang/Float;", "setValue", "([Ljava/lang/Float;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class LoudnessCurve implements Serializable {
    private Float[] value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {new C18554i0(C19965G.f64588a.mo26494b(Float.class), C18511B.f59810a)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<LoudnessCurve> serializer() {
            return LoudnessCurve$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public LoudnessCurve() {
        this.value = new Float[0];
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(LoudnessCurve self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (!output.mo24452u0(serialDesc) && C19981l.m26521c(self.value, new Float[0])) {
            return;
        }
        output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.value);
    }

    public final Float[] getValue() {
        return this.value;
    }

    public final void setValue(Float[] fArr) {
        this.value = fArr;
    }

    public /* synthetic */ LoudnessCurve(int i10, Float[] fArr, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.value = new Float[0];
        } else {
            this.value = fArr;
        }
    }
}
