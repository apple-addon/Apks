package p024b0;

import H0.h;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.e;
import p308oi.p;
import p308oi.q;
import p311p0.p0;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: renamed from: b0.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3026n0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34613b;

    public /* synthetic */ C3026n0(int i10, int i11, Object obj) {
        this.f34612a = i11;
        this.f34613b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f34612a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(1);
                B0.d((p0) this.f34613b, (InterfaceC6988n) obj, iM);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM2 = o.m(1);
                e.a((h) this.f34613b, (InterfaceC6988n) obj, iM2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM3 = o.m(1);
                AccountSettingsSubscriptionFragmentKt.e((C7015c) this.f34613b, (InterfaceC6988n) obj, iM3);
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                l.g(entitiesInShelf, "entitiesInShelf");
                ((q) this.f34613b).invoke(num, entitiesInShelf, null);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3026n0(q qVar) {
        this.f34612a = 3;
        this.f34613b = qVar;
    }
}
