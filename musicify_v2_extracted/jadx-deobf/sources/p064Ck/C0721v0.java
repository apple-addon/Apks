package p064Ck;

import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import androidx.lifecycle.C9180n;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.library3.C12947Q0;
import java.lang.reflect.Method;
import kotlin.Unit;
import p048C4.C0558f;
import p087E.C0911a;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5068n;
import p712ja.C19388L0;
import p712ja.C19422c;
import p803oi.InterfaceC21222a;
import p826q5.C21850d;

/* JADX INFO: renamed from: Ck.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0721v0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2427a;

    public /* synthetic */ C0721v0(int i10) {
        this.f2427a = i10;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Class<?> returnType;
        switch (this.f2427a) {
            case 0:
                C0719u0.b bVar = C0719u0.b.f2417e;
                return Float.valueOf(0.0f);
            case 1:
                return C0911a.m1576h();
            case 2:
                C5068n.m7361a("LocalAppleColors");
                throw null;
            case 3:
                return Unit.f64582a;
            case 4:
                return Unit.f64582a;
            case 5:
                return Boolean.TRUE;
            case 6:
                int i10 = IcloudMemberInviteOptionsFragment.f44656f;
                return C0558f.m1093h(IcloudMemberInviteOptionsFragment.EnumC12513a.SEND_EMAIL);
            case 7:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                return C9180n.m12819b((InterfaceC4899x0) C19422c.f62308X.getValue(), null, 3);
            case 8:
                return C0558f.m1093h(null);
            case 9:
                C19388L0 c19388l0 = C19388L0.f62081a;
                return C12947Q0.m16667E(C19388L0.m25696a().m25678c(C19388L0.f62083c, Boolean.TRUE), C19388L0.f62082b, InterfaceC4893u0.a.f16418a, Boolean.FALSE);
            default:
                try {
                    Method method = (Method) C21850d.f71078d.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused) {
                    return null;
                }
        }
    }
}
