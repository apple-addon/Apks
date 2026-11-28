package E7;

import Z2.C2756h;
import Z2.I;
import com.apple.android.music.model.notifications.PUPayload;
import com.apple.android.music.model.notifications.Payload;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p135g3.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3203a;

    public /* synthetic */ b(int i10) {
        this.f3203a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f3203a) {
            case 0:
                String str = (String) obj;
                if (str != null) {
                    return p179i7.j.INSTANCE.q(str);
                }
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                X2.s.b bVar = (X2.s.b) obj;
                return Boolean.valueOf((bVar instanceof E) || (bVar instanceof p135g3.r) || (bVar instanceof I) || (bVar instanceof C2756h));
            case 3:
                return String.valueOf(((Integer) obj).intValue());
            default:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58911b = false;
                Json.f58913d = true;
                Json.f58914e = false;
                Json.f58916g = true;
                Json.f58910a = true;
                ik.e eVar = new ik.e();
                H h3 = G.f62970a;
                ik.b bVar2 = new ik.b(h3.b(Payload.class));
                bVar2.c(h3.b(Payload.class), Payload.INSTANCE.serializer());
                bVar2.c(h3.b(PUPayload.class), PUPayload.INSTANCE.serializer());
                bVar2.a(eVar);
                Json.f58920k = eVar.a();
                return Unit.f62964a;
        }
    }
}
