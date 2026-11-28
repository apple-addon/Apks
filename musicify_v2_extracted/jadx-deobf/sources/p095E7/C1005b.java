package p095E7;

import com.apple.android.music.model.notifications.PUPayload;
import com.apple.android.music.model.notifications.Payload;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p480X2.InterfaceC7616s;
import p520Z2.C8065I;
import p520Z2.C8121h;
import p651g3.C18640E;
import p651g3.C18658r;
import p660gk.C18812g;
import p689i7.EnumC19125j;
import p700ik.C19248b;
import p700ik.C19251e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: E7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1005b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3208a;

    public /* synthetic */ C1005b(int i10) {
        this.f3208a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f3208a) {
            case 0:
                String str = (String) obj;
                if (str != null) {
                    return EnumC19125j.INSTANCE.m25363q(str);
                }
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                InterfaceC7616s.b bVar = (InterfaceC7616s.b) obj;
                return Boolean.valueOf((bVar instanceof C18640E) || (bVar instanceof C18658r) || (bVar instanceof C8065I) || (bVar instanceof C8121h));
            case 3:
                return String.valueOf(((Integer) obj).intValue());
            default:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60471b = false;
                Json.f60473d = true;
                Json.f60474e = false;
                Json.f60476g = true;
                Json.f60470a = true;
                C19251e c19251e = new C19251e();
                C19966H c19966h = C19965G.f64588a;
                C19248b c19248b = new C19248b(c19966h.mo26494b(Payload.class));
                c19248b.m25606c(c19966h.mo26494b(Payload.class), Payload.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(PUPayload.class), PUPayload.INSTANCE.serializer());
                c19248b.m25604a(c19251e);
                Json.f60480k = c19251e.m25608a();
                return Unit.f64582a;
        }
    }
}
