package S9;

import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fk.C;
import fk.C4958b0;
import fk.J;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.h;
import p044bk.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"LS9/d;", "", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f19196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f19197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<e> f19198c;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19199a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f19199a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.play.model.SDKAppAuthorizations", aVar, 3);
            c4958b0.j(EmojiClass.COLUMN_EMOJI_STATUS, true);
            c4958b0.j("data", true);
            c4958b0.j("appList", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            return new p044bk.c[]{p066ck.a.b(J.f58272a), p066ck.a.b(c.a.f19195a), p066ck.a.b(S9.a.f19186a)};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            Integer num = null;
            boolean z10 = true;
            int i10 = 0;
            c cVar = null;
            List list = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    num = (Integer) aVarE.z0(eVar, 0, J.f58272a, num);
                    i10 |= 1;
                } else if (iV0 == 1) {
                    cVar = (c) aVarE.z0(eVar, 1, c.a.f19195a, cVar);
                    i10 |= 2;
                } else {
                    if (iV0 != 2) {
                        throw new k(iV0);
                    }
                    list = (List) aVarE.z0(eVar, 2, S9.a.f19186a, list);
                    i10 |= 4;
                }
            }
            aVarE.c(eVar);
            return new d(i10, num, cVar, list);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            b bVar;
            d value = (d) obj;
            l.g(encoder, "encoder");
            l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            Companion companion = d.INSTANCE;
            boolean zU0 = bVarMo562e.u0(eVar);
            Integer num = value.f19196a;
            if (zU0 || num != null) {
                bVarMo562e.Z(eVar, 0, J.f58272a, num);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            c cVar = value.f19197b;
            if (zU1 || cVar != null) {
                bVarMo562e.Z(eVar, 1, c.a.f19195a, cVar);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            List<e> list = value.f19198c;
            if (zU2) {
                bVarMo562e.Z(eVar, 2, S9.a.f19186a, list);
            } else {
                if (!l.c(list, (cVar == null || (bVar = cVar.f19193c) == null) ? null : bVar.f19188a)) {
                    bVarMo562e.Z(eVar, 2, S9.a.f19186a, list);
                }
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: S9.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public final p044bk.c<d> serializer() {
            return a.f19199a;
        }
    }

    public d() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.c(this.f19196a, dVar.f19196a) && l.c(this.f19197b, dVar.f19197b) && l.c(this.f19198c, dVar.f19198c);
    }

    public final int hashCode() {
        Integer num = this.f19196a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        c cVar = this.f19197b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        List<e> list = this.f19198c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "SDKAppAuthorizations(status=" + this.f19196a + ", data=" + this.f19197b + ", appList=" + this.f19198c + ")";
    }

    public d(int i10, Integer num, c cVar, List list) {
        b bVar;
        List<e> list2 = null;
        if ((i10 & 1) == 0) {
            this.f19196a = null;
        } else {
            this.f19196a = num;
        }
        if ((i10 & 2) == 0) {
            this.f19197b = null;
        } else {
            this.f19197b = cVar;
        }
        if ((i10 & 4) != 0) {
            this.f19198c = list;
            return;
        }
        c cVar2 = this.f19197b;
        if (cVar2 != null && (bVar = cVar2.f19193c) != null) {
            list2 = bVar.f19188a;
        }
        this.f19198c = list2;
    }

    public d(Object obj) {
        this.f19196a = null;
        this.f19197b = null;
        this.f19198c = null;
    }
}
