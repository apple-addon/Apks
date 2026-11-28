package Ck;

import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import androidx.lifecycle.C2916n;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.library3.Q0;
import java.lang.reflect.Method;
import kotlin.Unit;
import p202ja.C5107c;
import p202ja.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2428a;

    public /* synthetic */ v0(int i10) {
        this.f2428a = i10;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        Class<?> returnType;
        switch (this.f2428a) {
            case 0:
                u0.b bVar = u0.b.f2418e;
                return Float.valueOf(0.0f);
            case 1:
                return E.a.h();
            case 2:
                Rb.n.a("LocalAppleColors");
                throw null;
            case 3:
                return Unit.f62964a;
            case 4:
                return Unit.f62964a;
            case 5:
                return Boolean.TRUE;
            case 6:
                int i10 = IcloudMemberInviteOptionsFragment.f43438f;
                return C4.f.h(IcloudMemberInviteOptionsFragment.a.SEND_EMAIL);
            case 7:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                return C2916n.b((Qj.x0) C5107c.f60728X.getValue(), null, 3);
            case 8:
                return C4.f.h(null);
            case 9:
                L0 l10 = L0.f60507a;
                return Q0.E(L0.a().c(L0.f60509c, Boolean.TRUE), L0.f60508b, Qj.u0.a.f16218a, Boolean.FALSE);
            default:
                try {
                    Method method = (Method) p335q5.d.f69373d.getValue();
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
