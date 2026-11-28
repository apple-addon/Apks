package p033b9;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3103q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f35552b;

    public /* synthetic */ C3103q(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f35551a = i10;
        this.f35552b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC7000t0 interfaceC7000t0 = this.f35552b;
        switch (this.f35551a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i10 = ChildAccountCreationPasswordFragment.f43342f;
                interfaceC7000t0.setValue(it);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC7000t0.setValue(bool);
                break;
        }
        return Unit.f62964a;
    }
}
