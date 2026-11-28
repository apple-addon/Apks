package p011a9;

import H0.h;
import I.F0;
import S0.f;
import U.E;
import V0.f0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment;
import com.apple.android.music.social.fragments.onboarding.w;
import kotlin.Unit;
import p308oi.l;
import p446w0.B5;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28868c;

    public /* synthetic */ c(Object obj, int i10, Object obj2) {
        this.f28866a = i10;
        this.f28867b = obj;
        this.f28868c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f28866a) {
            case 0:
                E LazyColumn = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                E.f(LazyColumn, null, new h(-1925626290, new g((String) this.f28867b, (h) this.f28868c), true), 3);
                return Unit.f62964a;
            case 1:
                SharePlaylistStepFragment sharePlaylistStepFragment = (SharePlaylistStepFragment) this.f28867b;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f28868c;
                T0 t9 = (T0) obj;
                U0 u9 = t9.f40702a;
                int i10 = u9 == null ? -1 : w.a.f50264a[u9.ordinal()];
                if (i10 == 1) {
                    SharePlaylistStepFragment.g1(interfaceC7000t0, true);
                } else if (i10 != 2) {
                    SharePlaylistStepFragment.g1(interfaceC7000t0, false);
                    SharePlaylistStepFragment.h1(sharePlaylistStepFragment, null);
                } else {
                    SharePlaylistStepFragment.g1(interfaceC7000t0, false);
                    synchronized (p202ja.T0.f60558a) {
                        Unit unit = Unit.f62964a;
                    }
                    p202ja.T0.e().h(p202ja.T0.f60568k, null);
                    p202ja.T0.e().h(p202ja.T0.f60565h, null);
                    SharePlaylistStepFragment.h1(sharePlaylistStepFragment, (String) t9.f40704c);
                }
                return Unit.f62964a;
            default:
                f fVar = (f) obj;
                return fVar.b(new F0(((f0) this.f28867b).a(fVar.f18920a.c(), fVar.f18920a.getLayoutDirection(), fVar), 6, (B5.a) this.f28868c));
        }
    }
}
