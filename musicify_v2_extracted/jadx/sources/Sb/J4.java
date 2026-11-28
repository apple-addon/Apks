package Sb;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p024b0.InterfaceC3024m1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J4 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19593b;

    public /* synthetic */ J4(Object obj, int i10) {
        this.f19592a = i10;
        this.f19593b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19592a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 2);
                p447w1.H.p((String) this.f19593b, semantics);
                return Unit.f62964a;
            case 1:
                Y2.c cVar = (Y2.c) obj;
                if (Build.VERSION.SDK_INT >= 31) {
                    return cVar;
                }
                Y2.f fVar = new Y2.f(p042bi.H.B(cVar.a()));
                Y2.c.a<Boolean> aVar = p005a3.t.f28750a;
                ((p005a3.f) this.f19593b).getClass();
                Boolean bool = Boolean.TRUE;
                LinkedHashMap linkedHashMap = fVar.f26606a;
                linkedHashMap.get(aVar);
                linkedHashMap.put(aVar, bool);
                return fVar;
            case 2:
                ((InterfaceC3024m1) this.f19593b).c(((U0.c) obj).f21743a, p0.E.a.f67503a);
                return Unit.f62964a;
            case 3:
                ((RecyclerView) this.f19593b).S();
                return Unit.f62964a;
            case 4:
                P1 state = (P1) obj;
                kotlin.jvm.internal.l.g(state, "state");
                ((InterfaceC7000t0) this.f19593b).setValue(Boolean.valueOf(state == P1.Start));
                return Unit.f62964a;
            default:
                ((PlaylistEditViewModel) this.f19593b).setTypingSpeed(((Integer) obj).intValue());
                return Unit.f62964a;
        }
    }
}
