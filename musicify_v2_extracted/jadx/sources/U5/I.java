package U5;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22095b;

    public /* synthetic */ I(String str, int i10) {
        this.f22094a = i10;
        this.f22095b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String str = this.f22095b;
        switch (this.f22094a) {
            case 0:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Integer.valueOf(D0.n.g(_connection));
                } finally {
                    cVarJ0.close();
                }
            case 1:
                p447w1.L semantics = (p447w1.L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h(str, semantics);
                return Unit.f62964a;
            default:
                p447w1.L semantics2 = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics2, "$this$semantics");
                p447w1.H.h(str, semantics2);
                return Unit.f62964a;
        }
    }
}
