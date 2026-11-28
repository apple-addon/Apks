package p203jb;

import Nj.C1722s;
import Nj.r;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import com.apple.android.music.storeapi.stores.BagInMemoryStore;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import p108ei.e;
import p150gi.c;
import p243lb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f61054c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61052a = j.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BagInMemoryStore f61053b = new BagInMemoryStore();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f61055d = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: V1, reason: collision with root package name */
        public static final a f61056V1;

        /* JADX INFO: renamed from: V2, reason: collision with root package name */
        public static final a f61057V2;

        static {
            a aVar = new a("V1", 0);
            f61056V1 = aVar;
            a aVar2 = new a("V2", 1);
            f61057V2 = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public j() {
        i iVar = i.f61050a;
        A3.a aVar = new A3.a(this, 5);
        iVar.getClass();
        i.f61051b.add(aVar);
    }

    public final Object a(b.a aVar, a aVar2, c cVar) throws Throwable {
        Throwable th2;
        Bag bagC;
        Bag bagC2;
        BagKey bagKeyFromCurrent = BagKey.INSTANCE.fromCurrent();
        synchronized (this) {
            try {
                r<Bag> rVarBagForKey = this.f61053b.bagForKey(bagKeyFromCurrent);
                boolean z10 = true;
                if (rVarBagForKey != null) {
                    try {
                        if (rVarBagForKey.z() && (bagC = rVarBagForKey.c()) != null && bagC.expired() && aVar != b.a.AllowsExpiredBag) {
                            rVarBagForKey = null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                if (rVarBagForKey != null && rVarBagForKey.z() && (bagC2 = rVarBagForKey.c()) != null && bagC2.expired()) {
                    b.a aVar3 = b.a.None;
                }
                r<Bag> c1722s = aVar != b.a.IgnoresCache ? rVarBagForKey : null;
                if (c1722s == null) {
                    Objects.toString(bagKeyFromCurrent);
                    this.f61054c = cVar.getContext();
                    c1722s = new C1722s<>();
                    this.f61053b.cacheBag(c1722s, bagKeyFromCurrent);
                } else {
                    z10 = false;
                }
                boolean z11 = z10;
                r<Bag> rVar = c1722s;
                Unit unit = Unit.f62964a;
                return z11 ? c(rVar, bagKeyFromCurrent, aVar, aVar2, cVar) : b(rVar, cVar);
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(r rVar, c cVar) {
        l lVar;
        j jVar;
        boolean z10;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f61066e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f61066e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object obj = lVar.f61064c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f61066e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            boolean z11 = rVar.z();
            lVar.f61062a = this;
            lVar.f61063b = z11;
            lVar.f61066e = 1;
            Object objL = rVar.l(lVar);
            if (objL == aVar) {
                return aVar;
            }
            jVar = this;
            z10 = z11;
            obj = objL;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = lVar.f61063b;
            jVar = lVar.f61062a;
            p020ai.r.b(obj);
        }
        Bag bag = (Bag) obj;
        bag.setSource(z10 ? Bag.Source.Cache : Bag.Source.NetworkInFlight);
        String str = jVar.f61052a;
        bag.toString();
        if (z10) {
        }
        return bag;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r10 == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(Nj.r r6, com.apple.android.music.storeapi.modelprivate.BagKey r7, lb.b.a r8, jb.j.a r9, p150gi.c r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p203jb.j.c(Nj.r, com.apple.android.music.storeapi.modelprivate.BagKey, lb.b$a, jb.j$a, gi.c):java.lang.Object");
    }
}
