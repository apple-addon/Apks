package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18558k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "Ljava/io/Serializable;", "", "startInMilliseconds", "endInMilliseconds", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;Lek/b;Ldk/e;)V", "Ljava/lang/Integer;", "getStartInMilliseconds", "()Ljava/lang/Integer;", "setStartInMilliseconds", "(Ljava/lang/Integer;)V", "getEndInMilliseconds", "setEndInMilliseconds", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Fade implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Integer endInMilliseconds;
    private Integer startInMilliseconds;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Fade> serializer() {
            return Fade$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Fade() {
        this((Integer) null, (Integer) (0 == true ? 1 : 0), 3, (C19976g) (0 == true ? 1 : 0));
    }

    public static final /* synthetic */ void write$Self(Fade self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.startInMilliseconds != null) {
            output.mo3434Z(serialDesc, 0, C18521J.f59822a, self.startInMilliseconds);
        }
        if (!output.mo24452u0(serialDesc) && self.endInMilliseconds == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, C18521J.f59822a, self.endInMilliseconds);
    }

    public final Integer getEndInMilliseconds() {
        return this.endInMilliseconds;
    }

    public final Integer getStartInMilliseconds() {
        return this.startInMilliseconds;
    }

    public final void setEndInMilliseconds(Integer num) {
        this.endInMilliseconds = num;
    }

    public final void setStartInMilliseconds(Integer num) {
        this.startInMilliseconds = num;
    }

    public /* synthetic */ Fade(int i10, Integer num, Integer num2, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.startInMilliseconds = null;
        } else {
            this.startInMilliseconds = num;
        }
        if ((i10 & 2) == 0) {
            this.endInMilliseconds = null;
        } else {
            this.endInMilliseconds = num2;
        }
    }

    public Fade(Integer num, Integer num2) {
        this.startInMilliseconds = num;
        this.endInMilliseconds = num2;
    }

    public /* synthetic */ Fade(Integer num, Integer num2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2);
    }
}
