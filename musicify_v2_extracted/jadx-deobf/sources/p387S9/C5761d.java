package p387S9;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.InterfaceC18513C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: S9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, m26487d2 = {"LS9/d;", "", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class C5761d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a */
    public final Integer f19443a;

    /* JADX INFO: renamed from: b */
    public final C5760c f19444b;

    /* JADX INFO: renamed from: c */
    public final List<C5762e> f19445c;

    /* JADX INFO: renamed from: S9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C5761d> {

        /* JADX INFO: renamed from: a */
        public static final a f19446a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f19446a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.play.model.SDKAppAuthorizations", aVar, 3);
            c18540b0.m24721j(EmojiClass.COLUMN_EMOJI_STATUS, true);
            c18540b0.m24721j("data", true);
            c18540b0.m24721j("appList", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            return new InterfaceC10091c[]{C10375a.m14870b(C18521J.f59822a), C10375a.m14870b(C5760c.a.f19442a), C10375a.m14870b(C5758a.f19433a)};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            Integer num = null;
            boolean z10 = true;
            int i10 = 0;
            C5760c c5760c = null;
            List list = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else if (iMo24451v0 == 0) {
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18521J.f59822a, num);
                    i10 |= 1;
                } else if (iMo24451v0 == 1) {
                    c5760c = (C5760c) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C5760c.a.f19442a, c5760c);
                    i10 |= 2;
                } else {
                    if (iMo24451v0 != 2) {
                        throw new C10099k(iMo24451v0);
                    }
                    list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C5758a.f19433a, list);
                    i10 |= 4;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new C5761d(i10, num, c5760c, list);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C5759b c5759b;
            C5761d value = (C5761d) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            Companion companion = C5761d.INSTANCE;
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            Integer num = value.f19443a;
            if (zMo24452u0 || num != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18521J.f59822a, num);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            C5760c c5760c = value.f19444b;
            if (zMo24452u1 || c5760c != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C5760c.a.f19442a, c5760c);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            List<C5762e> list = value.f19445c;
            if (zMo24452u2) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C5758a.f19433a, list);
            } else {
                if (!C19981l.m26521c(list, (c5760c == null || (c5759b = c5760c.f19440c) == null) ? null : c5759b.f19435a)) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C5758a.f19433a, list);
                }
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: S9.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public final InterfaceC10091c<C5761d> serializer() {
            return a.f19446a;
        }
    }

    public C5761d() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5761d)) {
            return false;
        }
        C5761d c5761d = (C5761d) obj;
        return C19981l.m26521c(this.f19443a, c5761d.f19443a) && C19981l.m26521c(this.f19444b, c5761d.f19444b) && C19981l.m26521c(this.f19445c, c5761d.f19445c);
    }

    public final int hashCode() {
        Integer num = this.f19443a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C5760c c5760c = this.f19444b;
        int iHashCode2 = (iHashCode + (c5760c == null ? 0 : c5760c.hashCode())) * 31;
        List<C5762e> list = this.f19445c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "SDKAppAuthorizations(status=" + this.f19443a + ", data=" + this.f19444b + ", appList=" + this.f19445c + ")";
    }

    public C5761d(int i10, Integer num, C5760c c5760c, List list) {
        C5759b c5759b;
        List<C5762e> list2 = null;
        if ((i10 & 1) == 0) {
            this.f19443a = null;
        } else {
            this.f19443a = num;
        }
        if ((i10 & 2) == 0) {
            this.f19444b = null;
        } else {
            this.f19444b = c5760c;
        }
        if ((i10 & 4) != 0) {
            this.f19445c = list;
            return;
        }
        C5760c c5760c2 = this.f19444b;
        if (c5760c2 != null && (c5759b = c5760c2.f19440c) != null) {
            list2 = c5759b.f19435a;
        }
        this.f19445c = list2;
    }

    public C5761d(Object obj) {
        this.f19443a = null;
        this.f19444b = null;
        this.f19445c = null;
    }
}
