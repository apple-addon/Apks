package hk;

import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p168Hi.C1987K;
import p363R6.C5033b;
import p569bk.InterfaceC10091c;
import p660gk.AbstractC18808c;
import p660gk.C18823r;
import p660gk.InterfaceC18821p;

/* JADX INFO: renamed from: hk.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18974G {
    /* JADX INFO: renamed from: a */
    public static final Object m25174a(C18823r json, InterfaceC10091c deserializer, C1987K c1987k) {
        C19981l.m26525g(json, "json");
        C19981l.m26525g(deserializer, "deserializer");
        C18986T c18986tM7327c = C5033b.m7327c(json, c1987k, C19006l.f60919c.m25232b(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK));
        try {
            Object objMo24453a0 = new C18987U(json, EnumC18994a0.OBJ, c18986tM7327c, deserializer.getDescriptor(), null).mo24453a0(deserializer);
            c18986tM7327c.m25219p();
            return objMo24453a0;
        } finally {
            c18986tM7327c.m25190F();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m25175b(AbstractC18808c json, C18975H c18975h, InterfaceC10091c serializer, Object obj) {
        C19981l.m26525g(json, "json");
        C19981l.m26525g(serializer, "serializer");
        EnumC18994a0 mode = EnumC18994a0.OBJ;
        InterfaceC18821p[] interfaceC18821pArr = new InterfaceC18821p[EnumC18994a0.m25224a().size()];
        C19981l.m26525g(mode, "mode");
        new C18988V(json.f60460a.f60484d ? new C19012r(c18975h, json) : new C19009o(c18975h), json, mode, interfaceC18821pArr).mo24454P(serializer, obj);
    }
}
