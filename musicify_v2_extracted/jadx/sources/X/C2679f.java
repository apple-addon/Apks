package X;

import I3.C1304z;
import Nj.C1699g;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import java.util.Date;
import kotlin.Unit;
import p024b0.D1;
import p446w0.C6461n4;
import p446w0.EnumC6468o4;
import p446w0.J2;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: X.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2679f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25300d;

    public /* synthetic */ C2679f(Object obj, Object obj2, Object obj3, int i10) {
        this.f25297a = i10;
        this.f25298b = obj;
        this.f25299c = obj2;
        this.f25300d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f25299c;
        Object obj2 = this.f25300d;
        Object obj3 = this.f25298b;
        switch (this.f25297a) {
            case 0:
                return new C((p308oi.r) ((InterfaceC7000t0) obj3).getValue(), (p308oi.l) ((InterfaceC7000t0) obj).getValue(), ((Number) ((p308oi.a) obj2).invoke()).intValue());
            case 1:
                int i10 = ChildAccountCreationBirthdayFragment.f43318e;
                ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment = (ChildAccountCreationBirthdayFragment) obj3;
                childAccountCreationBirthdayFragment.getClass();
                com.apple.android.music.common.fragment.c cVar = new com.apple.android.music.common.fragment.c();
                Date date = (Date) obj;
                if (date != null) {
                    cVar.f41541b = date;
                }
                cVar.f41540a = new C1304z((D1) obj2);
                cVar.show(childAccountCreationBirthdayFragment.getChildFragmentManager(), com.apple.android.music.common.fragment.c.class.getSimpleName());
                return Unit.f62964a;
            default:
                if (((C6461n4) obj3).f79432d.f82712d.invoke(EnumC6468o4.Expanded).booleanValue()) {
                    C1699g.c((Nj.G) obj, null, null, new J2((C6461n4) obj2, null), 3);
                }
                return Boolean.TRUE;
        }
    }
}
