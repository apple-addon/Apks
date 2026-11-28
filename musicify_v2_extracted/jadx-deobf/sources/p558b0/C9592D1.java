package p558b0;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p419U0.C6543c;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9592D1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f34713b;

    public /* synthetic */ C9592D1(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f34712a = i10;
        this.f34713b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25623t0 interfaceC25623t0 = this.f34713b;
        switch (this.f34712a) {
            case 0:
                ((InterfaceC21233l) interfaceC25623t0.getValue()).invoke((C6543c) obj);
                break;
            default:
                Date picked = (Date) obj;
                int i10 = ChildAccountCreationBirthdayFragment.f44536e;
                C19981l.m26525g(picked, "picked");
                interfaceC25623t0.setValue(Long.valueOf(picked.getTime()));
                break;
        }
        return Unit.f64582a;
    }
}
