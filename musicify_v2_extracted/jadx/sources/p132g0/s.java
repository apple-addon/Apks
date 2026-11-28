package p132g0;

import R.d;
import com.apple.android.music.R;
import kotlin.Unit;
import p020ai.h;
import p252m1.A;
import p308oi.a;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f58443b;

    public /* synthetic */ s(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f58442a = i10;
        this.f58443b = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f58442a) {
            case 0:
                A a10 = (A) this.f58443b.getValue();
                if (a10 != null) {
                    return a10;
                }
                d.d("Required value was null.");
                throw new h();
            case 1:
                return (A) this.f58443b.getValue();
            default:
                ((l) this.f58443b.getValue()).invoke(Integer.valueOf(R.id.share));
                return Unit.f62964a;
        }
    }
}
