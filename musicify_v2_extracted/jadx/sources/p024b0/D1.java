package p024b0;

import U0.c;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import java.util.Date;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34191b;

    public /* synthetic */ D1(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f34190a = i10;
        this.f34191b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC7000t0 interfaceC7000t0 = this.f34191b;
        switch (this.f34190a) {
            case 0:
                ((l) interfaceC7000t0.getValue()).invoke((c) obj);
                break;
            default:
                Date picked = (Date) obj;
                int i10 = ChildAccountCreationBirthdayFragment.f43318e;
                kotlin.jvm.internal.l.g(picked, "picked");
                interfaceC7000t0.setValue(Long.valueOf(picked.getTime()));
                break;
        }
        return Unit.f62964a;
    }
}
