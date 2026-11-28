package I;

import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import java.util.Collection;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6766a;

    public /* synthetic */ g1(int i10) {
        this.f6766a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6766a) {
            case 0:
                U0.d dVar = (U0.d) obj;
                return new r(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d);
            case 1:
                synchronized (M0.n.f11908c) {
                    ?? r10 = M0.n.f11914i;
                    int size = ((Collection) r10).size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((p308oi.l) r10.get(i10)).invoke(obj);
                    }
                }
                return Unit.f62964a;
            case 2:
                return AccountSettingsViewModel.getPreferenceItems$lambda$13(((Boolean) obj).booleanValue());
            case 3:
                return SettingsViewModel.getSignedOutAccountPreference$lambda$27$lambda$26((Throwable) obj);
            case 4:
                S0.f drawWithCache = (S0.f) obj;
                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                return drawWithCache.b(new Dc.a(4));
            case 5:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                try {
                    cVarJ0.H0();
                    return Integer.valueOf(D0.n.g(_connection));
                } finally {
                    cVarJ0.close();
                }
            case 6:
                return Unit.f62964a;
            case 7:
                return EncodeHTTPRequestTask.perform$lambda$0((EncodeHttpRequestBindings.Result) obj);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Float");
                return new K1.a(((Float) obj).floatValue());
        }
    }
}
