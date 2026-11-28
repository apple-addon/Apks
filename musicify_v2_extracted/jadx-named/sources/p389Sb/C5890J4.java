package p389Sb;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10056H;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p419U0.C6543c;
import p500Y2.AbstractC7898c;
import p500Y2.C7901f;
import p542a3.C8393f;
import p542a3.C8407t;
import p558b0.InterfaceC9700m1;
import p803oi.InterfaceC21233l;
import p807p0.InterfaceC21301E;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.J4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5890J4 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19846a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19847b;

    public /* synthetic */ C5890J4(Object obj, int i10) {
        this.f19846a = i10;
        this.f19847b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19846a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 2);
                C24249H.m30476p((String) this.f19847b, semantics);
                return Unit.f64582a;
            case 1:
                AbstractC7898c abstractC7898c = (AbstractC7898c) obj;
                if (Build.VERSION.SDK_INT >= 31) {
                    return abstractC7898c;
                }
                C7901f c7901f = new C7901f(C10056H.m14321B(abstractC7898c.mo10367a()));
                AbstractC7898c.a<Boolean> aVar = C8407t.f29158a;
                ((C8393f) this.f19847b).getClass();
                Boolean bool = Boolean.TRUE;
                LinkedHashMap linkedHashMap = c7901f.f26964a;
                linkedHashMap.get(aVar);
                linkedHashMap.put(aVar, bool);
                return c7901f;
            case 2:
                ((InterfaceC9700m1) this.f19847b).mo14032c(((C6543c) obj).f22019a, InterfaceC21301E.a.f69183a);
                return Unit.f64582a;
            case 3:
                ((RecyclerView) this.f19847b).m13457S();
                return Unit.f64582a;
            case 4:
                EnumC5929P1 state = (EnumC5929P1) obj;
                C19981l.m26525g(state, "state");
                ((InterfaceC25623t0) this.f19847b).setValue(Boolean.valueOf(state == EnumC5929P1.Start));
                return Unit.f64582a;
            default:
                ((PlaylistEditViewModel) this.f19847b).setTypingSpeed(((Integer) obj).intValue());
                return Unit.f64582a;
        }
    }
}
